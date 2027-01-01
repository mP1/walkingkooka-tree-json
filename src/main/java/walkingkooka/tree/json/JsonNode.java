/*
 * Copyright 2019 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.tree.json;

import walkingkooka.Binary;
import walkingkooka.CanBinary;
import walkingkooka.Cast;
import walkingkooka.collect.map.Maps;
import walkingkooka.naming.Name;
import walkingkooka.net.header.HasContentType;
import walkingkooka.net.header.MediaType;
import walkingkooka.text.CharSequences;
import walkingkooka.text.HasMultiLineText;
import walkingkooka.text.HasText;
import walkingkooka.text.Indentation;
import walkingkooka.text.LineEnding;
import walkingkooka.text.MultiLineText;
import walkingkooka.text.TextContext;
import walkingkooka.text.TextPrinting;
import walkingkooka.text.cursor.parser.Parser;
import walkingkooka.text.printer.IndentingPrinter;
import walkingkooka.text.printer.Printers;
import walkingkooka.text.printer.TreePrintable;
import walkingkooka.tree.Node;
import walkingkooka.tree.TraversableHasTextOffset;
import walkingkooka.tree.expression.ExpressionFunctionName;
import walkingkooka.tree.expression.HasExpressionNumberKind;
import walkingkooka.tree.json.parser.JsonNodeParserContext;
import walkingkooka.tree.json.parser.JsonNodeParserContexts;
import walkingkooka.tree.json.parser.JsonNodeParserToken;
import walkingkooka.tree.json.parser.JsonNodeParsers;
import walkingkooka.tree.select.NodeSelector;
import walkingkooka.tree.select.parser.ExpressionNodeSelectorParserToken;

import java.nio.charset.Charset;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Base class for all json nodes, all of which are immutable. Note that performing a seemingly mutable operation
 * actually returns a new graph of nodes as would be expected including all parents and the root.
 */
public abstract class JsonNode implements Node<JsonNode, JsonPropertyName, Name, Object>,
    CanBinary,
    HasContentType,
    HasMultiLineText,
    HasText,
    TraversableHasTextOffset<JsonNode>,
    TreePrintable {

    /**
     * Tests if the given nullable {@link Class} is a {@link JsonNode} or sub-class.
     */
    public static boolean isClass(final Class<?> type) {
        return JsonNode.class == type ||
            JsonBoolean.class == type ||
            JsonNull.class == type ||
            JsonNumber.class == type ||
            JsonString.class == type ||
            JsonArray.class == type ||
            JsonObject.class == type;
    }

    /**
     * Parsers the given json and returns its {@link JsonNode} equivalent.
     */
    public static JsonNode parse(final String text) {
        return PARSER.parseText(
                text,
                JsonNodeParserContexts.basic()
            ).cast(JsonNodeParserToken.class)
            .toJsonNode()
            .get();
    }

    /**
     * Parser that will consume json or report a parsing error.
     */
    private final static Parser<JsonNodeParserContext> PARSER = JsonNodeParsers.value()
        .cast();

    public static JsonArray array() {
        return JsonArray.EMPTY;
    }

    public static JsonBoolean booleanNode(final boolean value) {
        return JsonBoolean.with(value);
    }

    public static JsonNull nullNode() {
        return JsonNull.INSTANCE;
    }

    public static JsonNumber number(final double value) {
        return JsonNumber.with(value);
    }

    public static JsonObject object() {
        return JsonObject.EMPTY;
    }

    public static JsonString string(final String value) {
        return JsonString.with(value);
    }

    private final static Optional<JsonNode> NO_PARENT = Optional.empty();

    /**
     * Package private ctor to limit sub classing.
     */
    JsonNode(final JsonPropertyName name,
             final int index) {
        super();
        this.name = name;
        this.parent = NO_PARENT;
        this.index = index;
    }

    // Name ............................................................................................................

    @Override
    public final JsonPropertyName name() {
        return this.name;
    }

    /**
     * Returns an instance with the given name, creating a new instance if necessary.
     */
    abstract public JsonNode setName(final JsonPropertyName name);

    final JsonNode setName0(final JsonPropertyName name) {
        return this.name.equals(name) ?
            this :
            this.replaceName(name);
    }

    final JsonPropertyName name;

    /**
     * Returns a new instance with the given name.
     */
    private JsonNode replaceName(final JsonPropertyName name) {
        return this.replace(name, this.index);
    }

    @Override
    public final boolean hasUniqueNameAmongstSiblings() {
        return true;
    }

    // parent ..........................................................................................................

    @Override
    public final Optional<JsonNode> parent() {
        return this.parent;
    }

    /**
     * Sub-classes should call this and cast.
     */
    final JsonNode removeParent0() {
        return this.isRoot() ?
            this :
            this.replace(
                this.defaultName(),
                NO_INDEX
            );
    }

    /**
     * This setter is used to recreate the entire graph including parents of parents receiving new children.
     * It is only ever called by a parent node and is used to adopt new children.
     */
    final JsonNode setParent(final Optional<JsonNode> parent,
                             final JsonPropertyName name,
                             final int index) {
        final JsonNode copy = this.replace(
            name,
            index
        );
        copy.parent = parent;
        return copy;
    }

    private Optional<JsonNode> parent;

    /**
     * Replaces this {@link JsonNode} with the given {@link JsonNode} providing its different, keeping the parent and siblings.
     * Note the replaced {@link JsonNode} will gain the name of the previous.
     */
    @Override
    public final JsonNode replace(final JsonNode node) {
        Objects.requireNonNull(node, "node");

        return this.isRoot() ?
            node.removeParent() :
            this.replace0(node);
    }

    private JsonNode replace0(final JsonNode node) {
        return this.parent()
            .map(p -> p.setChild(
                this.name,
                node
            ).children()
                .get(this.index)
            ).orElse(node);
    }

//    abstract JsonNode

    /**
     * Sub-classes must create a new copy of the parent and replace the identified child using its index or similar,
     * and also sets its parent after creation, returning the equivalent child at the same index.
     */
    abstract JsonNode setChild0(final JsonNode newChild,
                                final int index);

    /**
     * Only ever called after during the completion of a setChildren, basically used to recreate the parent graph
     * containing this child.
     */
    final JsonNode replaceChild(final Optional<JsonNode> previousParent,
                                final int index) {
        return previousParent.isPresent() ?
            previousParent.get()
                .setChild0(
                    this,
                    index
                ) :
            this;
    }

    // index............................................................................................................

    @Override
    public final int index() {
        return this.index;
    }

    final int index;

    /**
     * Factory method that creates a new sub class of {@link JsonLeafNode} that is the same type as this.
     */
    abstract JsonNode replace(final JsonPropertyName name,
                              final int index);

    // attributes.......................................................................................................

    @Override
    public final Map<Name, Object> attributes() {
        return Maps.empty();
    }

    @Override
    public final JsonNode setAttributes(final Map<Name, Object> attributes) {
        Objects.requireNonNull(attributes, "attributes");
        throw new UnsupportedOperationException();
    }

    // Only JsonLeafNode implements HasValue

    abstract Object value();

    // cast.............................................................................................................

    /**
     * If a {@link JsonBoolean} returns the boolean value or fails.
     */
    public final boolean booleanOrFail() {
        if (!this.isBoolean()) {
            this.reportInvalidNode(Boolean.class);
        }

        return Cast.to(this.value());
    }

    /**
     * If a {@link JsonString} returns the character value or fails. The {@link String} must have a single character.
     */
    public final char characterOrFail() {
        return CharSequences.toCharacter(
            this.stringOrFail()
        );
    }

    /**
     * If a {@link JsonNumber} returns the number value or fails.
     */
    public final Number numberOrFail() {
        if (!this.isNumber()) {
            this.reportInvalidNode(Number.class);
        }

        return Cast.to(this.value());
    }

    /**
     * If a {@link JsonString} returns the string value or fails.
     */
    public final String stringOrFail() {
        if (!this.isString()) {
            this.reportInvalidNode(String.class);
        }

        return Cast.to(this.value());
    }

    /**
     * Type safe cast that reports a nice message about the failing array.
     */
    public abstract JsonArray arrayOrFail();

    /**
     * Type safe cast that reports a nice message about the failing object.
     */
    public abstract JsonObject objectOrFail();

    /**
     * Reports a failed attempt to extract a value or cast a node.
     */
    final <V> V reportInvalidNode(final Class<?> type) {
        return this.reportInvalidNode(
            type.getSimpleName()
        );
    }

    /**
     * Reports a failed attempt to extract a value or cast a node. The message will include the expected and the
     * target type and its toString representation.
     */
    final <V> V reportInvalidNode(final String type) {
        throw new ClassCastException("Invalid json type " + this.defaultName() + ", expected " + type + ": " + this);
    }

    // isXXX............................................................................................................

    public final boolean isArray() {
        return this instanceof JsonArray;
    }

    public final boolean isBoolean() {
        return this instanceof JsonBoolean;
    }

    public final boolean isNull() {
        return this instanceof JsonNull;
    }

    public final boolean isNumber() {
        return this instanceof JsonNumber;
    }

    public final boolean isObject() {
        return this instanceof JsonObject;
    }

    public final boolean isString() {
        return this instanceof JsonString;
    }

    /**
     * Unsafe cast to a sub class of {@link JsonNode}, if this fails a {@link ClassCastException} will be thrown.
     */
    @SuppressWarnings("unchecked")
    public final <T extends JsonNode> T cast(final Class<T> type) {
        return (T) this;
    }

    abstract void accept(final JsonNodeVisitor visitor);

    // HasName..........................................................................................................

    /**
     * Returns the default name for this type. This is used to assign a default name for a {@link Node} when it has no
     * parent.
     */
    abstract JsonPropertyName defaultName();

    // javascript.......................................................................................................

    /**
     * Returns true if this value is equivalent to the true following javascript conversion conventions.
     */
    public abstract boolean toBoolean();

    /**
     * Returns the Double equivalent for this {@link JsonNode}
     */
    public abstract double toNumber();

    /**
     * Converts this node into a {@link JsonBoolean}.
     */
    public final JsonBoolean toJsonBoolean() {
        return JsonNode.booleanNode(
            this.toBoolean()
        );
    }

    /**
     * Returns true if this json value is false according to javascript/json falseyness.
     */
    public abstract boolean isFalseLike();

    final boolean isNotFalseLike() {
        return false == this.isFalseLike();
    }

    /**
     * Recursively removes all children from objects or arrays that are false like. For {@link JsonObject}, this means
     * property values that are null/false/empty string/zero will be removed.
     */
    public abstract JsonNode removeFalseLike();

    /**
     * Removes any children that match the given {@link Predicate}
     */
    public abstract JsonNode removeIf(final Predicate<JsonNode> predicate);

    // map..............................................................................................................

    /**
     * Maps any children using the provided mapper {@link Function}, returning a {@link JsonNode} of the same type.
     */
    public abstract JsonNode map(final Function<JsonNode, JsonNode> mapper);

    // TreePrintable....................................................................................................

    @Override
    public final void printTree(final IndentingPrinter printer) {
        this.printJson(printer);
        printer.println();
    }

    // Object ..........................................................................................................

    @Override
    public abstract int hashCode();

    @Override
    public final boolean equals(final Object other) {
        return this == other ||
            null != other && this.getClass() == other.getClass() &&
                this.equals0(Cast.to(other));
    }

    private boolean equals0(final JsonNode other) {
        return this.equalsValue(other) &&
            this.equalsChildren(other);
    }

    abstract boolean equalsValue(final JsonNode other);

    abstract boolean equalsChildren(final JsonNode other);

    // Object..........................................................................................................

    final static Indentation INDENTATION = Indentation.SPACES2;

    /**
     * Pretty prints the entire json graph.
     */
    @Override
    public final String toString() {
        return this.multiLineText(TEXT_CONTEXT)
            .toString();
    }

    private final static TextContext TEXT_CONTEXT = TextPrinting.with(
        INDENTATION,
        LineEnding.SYSTEM
    );

    // HasMultiLineText.................................................................................................

    /**
     * Helper that returns this node in json, supporting indentation and using the selected line ending.
     */
    @Override
    public final MultiLineText multiLineText(final TextContext context) {
        Objects.requireNonNull(context, "context");

        final StringBuilder b = new StringBuilder();
        try (final IndentingPrinter printer = Printers.stringBuilder(b, context.lineEnding()).indenting(context.indentation())) {
            this.printJson(printer);
        }
        return MultiLineText.EMPTY.setText(
            b.toString()
        );
    }

    // printJson........................................................................................................

    /**
     * Prints this node to the printer.<br>
     * Other combinations of printers can be used to ignore printing all possible optional whitespace.
     */
    public final void printJson(final IndentingPrinter printer) {
        Objects.requireNonNull(printer, "printer");
        this.printJson0(printer);
        printer.flush();
    }

    abstract void printJson0(final IndentingPrinter printer);

    // NodeSelector.....................................................................................................

    /**
     * {@see NodeSelector#absolute}
     */
    public static NodeSelector<JsonNode, JsonPropertyName, Name, Object> absoluteNodeSelector() {
        return NodeSelector.absolute();
    }

    /**
     * {@see NodeSelector#relative}
     */
    public static NodeSelector<JsonNode, JsonPropertyName, Name, Object> relativeNodeSelector() {
        return NodeSelector.relative();
    }

    /**
     * Creates a {@link NodeSelector} for {@link JsonNode} from a {@link ExpressionNodeSelectorParserToken}.
     */
    public static NodeSelector<JsonNode, JsonPropertyName, Name, Object> nodeSelectorExpressionParserToken(final ExpressionNodeSelectorParserToken token,
                                                                                                           final Predicate<ExpressionFunctionName> functions,
                                                                                                           final HasExpressionNumberKind hasExpressionNumberKind) {
        return NodeSelector.parserToken(
            token,
            n -> JsonPropertyName.with(n.value()),
            functions,
            hasExpressionNumberKind,
            JsonNode.class
        );
    }

    // HasContentType...................................................................................................

    @Override
    public final Optional<MediaType> contentType() {
        return Optional.of(CONTENT_TYPE);
    }

    public final static MediaType CONTENT_TYPE = MediaType.APPLICATION_JSON;

    // CanBinary........................................................................................................

    @Override
    public Binary binary(final Charset charset) {
        Objects.requireNonNull(charset, "charset");

        return Binary.with(
            this.toString()
                .getBytes(charset)
        );
    }
}
