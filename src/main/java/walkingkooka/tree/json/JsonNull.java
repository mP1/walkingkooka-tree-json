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

import walkingkooka.text.printer.IndentingPrinter;

import java.util.Objects;
import java.util.function.Function;

/**
 * Represents a json null.
 */
@SuppressWarnings("lgtm[java/inconsistent-equals-and-hashcode]")
public final class JsonNull extends JsonLeafNode<Void> {

    private final static JsonPropertyName NAME = JsonPropertyName.fromClass(JsonNull.class);

    /**
     * Singleton
     */
    final static JsonNull INSTANCE = new JsonNull(
        NAME,
        NO_INDEX,
        null
    );

    /**
     * Private ctor use singleton
     */
    private JsonNull(final JsonPropertyName name,
                     final int index,
                     final Void value) {
        super(
            name,
            index,
            value
        );
    }

    @Override
    public JsonNull setName(final JsonPropertyName name) {
        Objects.requireNonNull(name, "name");
        return this.setName0(name)
            .cast(JsonNull.class);
    }

    /**
     * Always returns this, only included for completeness.
     */
    public JsonNull setValue(final Void value) {
        return this;
    }

    /**
     * Returns the singleton which doesnt have a parent.
     */
    @Override
    public JsonNull removeParent() {
        return INSTANCE;
    }

    @Override
    JsonNull replace0(final JsonPropertyName name,
                      final int index,
                      final Void value) {
        return new JsonNull(
            name,
            index,
            value
        );
    }

    @Override
    JsonPropertyName defaultName() {
        return NAME;
    }

    // HasText..........................................................................................................

    @Override
    public String text() {
        return NULL;
    }

    private final static String NULL = "null";

    // javascript.......................................................................................................

    @Override
    public boolean toBoolean() {
        return false;
    }

    @Override
    public double toNumber() {
        return 0.0;
    }

    @Override
    public boolean isFalseLike() {
        return true;
    }

    // map..............................................................................................................

    @Override
    public JsonNull map(final Function<JsonNode, JsonNode> mapper) {
        Objects.requireNonNull(mapper, "mapper");

        return this;
    }

    // Object...........................................................................................................

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    boolean equalsValue(final JsonNode other) {
        return true;
    }

    // Visitor .........................................................................................................

    @Override
    public void accept(final JsonNodeVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    void printJson0(final IndentingPrinter printer) {
        printer.print(
            String.valueOf(this.value)
        );
    }
}
