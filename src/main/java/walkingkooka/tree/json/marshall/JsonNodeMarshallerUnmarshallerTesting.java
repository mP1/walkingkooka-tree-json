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

package walkingkooka.tree.json.marshall;

import org.junit.jupiter.api.Test;
import walkingkooka.Cast;
import walkingkooka.collect.list.ImmutableList;
import walkingkooka.collect.list.Lists;
import walkingkooka.collect.map.Maps;
import walkingkooka.collect.set.Sets;
import walkingkooka.reflect.MethodAttributes;
import walkingkooka.text.CharSequences;
import walkingkooka.tree.Node;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonNodeException;
import walkingkooka.tree.json.JsonString;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertThrows;

public interface JsonNodeMarshallerUnmarshallerTesting<V, C extends JsonNodeMarshallUnmarshallContext> extends JsonNodeMarshallerTesting2<V, C>,
    JsonNodeUnmarshallerTesting2<V>{

    @Test
    default void testRegistered() throws Exception {
        this.createJsonNodeMarshallingValue();

        final Class<V> type = this.jsonNodeMarshallingValueType();
        final String typeName = type.getName();

        if (type.isEnum()) {
            final Object[] values = Cast.to(type.getMethod("values").invoke(null));
            this.checkEquals(Lists.empty(),
                Arrays.stream(values)
                    .filter(e -> JsonNodeMarshallerBasic.TYPENAME_TO_MARSHALLER.get(e.getClass().getName()) == null)
                    .collect(ImmutableList.collector()),
                () -> "Not all enum: " + typeName + " value types not registered -> JsonNodeContext.register()=" + JsonNodeMarshallerBasic.TYPENAME_TO_MARSHALLER
            );

        } else {
            this.checkNotEquals(
                null,
                JsonNodeMarshallerBasic.TYPENAME_TO_MARSHALLER.get(typeName),
                () -> "Type: " + typeName + " factory not registered -> JsonNodeContext.register()=" + JsonNodeMarshallerBasic.TYPENAME_TO_MARSHALLER
            );
        }
    }

    @Test
    default void testTypeNameFromClass() {
        final V value = this.createJsonNodeMarshallingValue();
        final C context = this.createContext();

        final JsonNode node = context.marshallWithType(value);
        if (node.isObject()) {
            this.checkEquals(
                node.objectOrFail()
                    .get(JsonNodeContextBasic.TYPE)
                    .map(Node::removeParent),
                context.typeName(value.getClass()),
                () -> value + " & " + node
            );
        }
    }

    @Test
    default void testTypeNameAndRegisteredType() {
        this.createJsonNodeMarshallingValue(); // ensure static initializer is run...
        final C context = this.createContext();

        final Class<V> type = this.jsonNodeMarshallingValueType();
        final Optional<JsonString> maybeTypeName = context.typeName(type);
        this.checkNotEquals(
            Optional.empty(),
            maybeTypeName,
            () -> "typeName for " + type.getName() + " failed"
        );

        final JsonString typeName = maybeTypeName.get();
        final Optional<Class<?>> maybeRegisteredType = context.registeredType(typeName);
        this.checkNotEquals(
            Optional.empty(),
            maybeRegisteredType,
            () -> "registeredType for " + type.getName() + " failed"
        );

        final Class<?> registeredType = maybeRegisteredType.get();
        this.checkEquals(
            true,
            registeredType.isAssignableFrom(type), 
            () -> "registeredType for " + registeredType.getName() + " failed " + registeredType + " " + type
        );
    }

    @Test
    default void testStaticUnmarshallMethodsNonPublic() {
        this.checkEquals(
            Lists.empty(),
            Arrays.stream(
                this.jsonNodeMarshallingValueType()
                    .getMethods()
                ).filter(MethodAttributes.STATIC::is)
                .filter(m -> m.getName().startsWith("unmarshall"))
                .collect(Collectors.toList()),
            "static unmarshall methods must not be public"
        );
    }

    default void marshallAndCheck(final Object value,
                                  final String expected) {
        this.marshallAndCheck(
            value,
            JsonNode.parse(expected)
        );
    }

    default void marshallAndCheck(final Object value,
                                  final JsonNode expected) {
        this.marshallAndCheck(
            this.createContext(),
            value,
            expected
        );
    }

    @Test
    default void testUnmarshallNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.unmarshall(null)
        );
    }

    default void unmarshallAndCheck(final String from,
                                    final Object value) {
        this.unmarshallAndCheck(
            JsonNode.parse(from),
            value
        );
    }

    default void unmarshallAndCheck(final JsonNode from,
                                    final Object value) {
        this.checkEquals(
            value,
            this.unmarshall(from),
            () -> "unmarshall failed " + from
        );
    }

    default void unmarshallFails(final String from) {
        this.unmarshallFails(
            JsonNode.parse(from)
        );
    }

    default void unmarshallFails(final String from,
                                 final Class<?> type) {
        this.unmarshallFails(
            from,
            type,
            this.createContext()
        );
    }

    default void unmarshallFails(final String from,
                                 final Class<?> type,
                                 final JsonNodeUnmarshallContext context) {
        this.unmarshallFails(
            JsonNode.parse(from),
            type,
            context
        );
    }

    default void unmarshallFails(final JsonNode from) {
        this.unmarshallFails(
            from,
            this.jsonNodeMarshallingValueType()
        );
    }

    default void unmarshallFails(final JsonNode from,
                                 final Class<?> type) {
        this.unmarshallFails(
            from,
            type,
            this.createContext()
        );
    }

    default void unmarshallFails(final JsonNode from,
                                 final Class<?> type,
                                 final JsonNodeUnmarshallContext context) {
        assertThrows(
            JsonNodeException.class,
            () -> context.unmarshall(
                from,
                type
            )
        );
    }

    @Test
    default void testMarshallUnmarshallTwice() {
        this.marshallUnmarshallTwiceAndCheck(
            this.createJsonNodeMarshallingValue()
        );
    }

    @Test
    default void testMarshalUnmarshallWithTypeTwice() {
        this.marshallWithTypeUnmarshallTwiceAndCheck(
            this.createJsonNodeMarshallingValue()
        );
    }

    @Test
    default void testMarshallUnmarshallOptional() {
        final Object value = this.createJsonNodeMarshallingValue();
        final Optional<Object> optional = Optional.ofNullable(value);
        final C context = this.createContext();

        this.checkEquals(
            optional,
            context.unmarshallOptional(
                context.marshallOptional(optional),
                    value.getClass()
            )
        );
    }

    @Test
    default void testMarshallUnmarshallList() {
        final List<Object> list = Lists.of(this.createJsonNodeMarshallingValue());
        final C context = this.createContext();

        this.checkEquals(
            list,
            context.unmarshallListWithType(
                context.marshallCollectionWithType(list)
            ),
            () -> "Unmarshall to -> from -> to failed list=" + list
        );
    }

    @Test
    default void testMarshallUnmarshallSet() {
        final Set<Object> set = Sets.of(this.createJsonNodeMarshallingValue());

        final C context = this.createContext();

        this.checkEquals(
            set,
            context.unmarshallSetWithType(
                context.marshallCollectionWithType(set)
            ),
            () -> "Unmarshall to -> from -> to failed set=" + set
        );
    }

    @Test
    default void testMarshallUnmarshallMap() {
        final Map<String, Object> map = Maps.of(
            "key123", 
            this.createJsonNodeMarshallingValue()
        );

        final C context = this.createContext();

        this.checkEquals(
            map,
            context.unmarshallMapWithType(
                context.marshallMapWithType(map)
                ),
            () -> "Unmarshall to -> from -> to failed marshall=" + map
        );
    }

    default V unmarshall(final JsonNode from) {
        return this.unmarshall(
            from,
            this.createContext()
        );
    }

    /**
     * Typically calls a static method that accepts a {@link JsonNode} and creates a {@link V object}.
     */
    V unmarshall(final JsonNode from,
                 final JsonNodeUnmarshallContext context);

    default void marshallUnmarshallTwiceAndCheck(final Object value) {
        this.marshallUnmarshallTwiceAndCheck(
            value,
            this.createContext()
        );
    }

    default void marshallUnmarshallTwiceAndCheck(final Object value,
                                                 final JsonNodeMarshallContext context) {
        final JsonNode jsonNode = context.marshall(value);

        final Object fromValue = this.unmarshall(jsonNode);
        final JsonNode jsonNode2 = context.marshall(fromValue);

        this.checkEquals(
            fromValue,
            this.unmarshall(jsonNode2),
            () -> "Unmarshall to -> from -> to failed value=" + CharSequences.quoteIfChars(value)
        );
    }

    default void marshallWithTypeUnmarshallTwiceAndCheck(final Object value) {
        this.marshallWithTypeUnmarshallTwiceAndCheck(
            value,
            this.createContext()
        );
    }

    default void marshallWithTypeUnmarshallTwiceAndCheck(final Object value,
                                                         final C context) {
        final JsonNode jsonNode = context.marshallWithType(value);

        final Object from = context.unmarshallWithType(jsonNode);
        final JsonNode jsonNode2 = context.marshallWithType(from);

        this.checkEquals(
            from,
            context.unmarshallWithType(jsonNode2),
            () -> "Unmarshall to -> from -> to failed =" + CharSequences.quoteIfChars(value)
        );

        this.checkEquals(
            from,
            context.unmarshallWithType(jsonNode2),
            () -> "Unmarshall to -> from -> to failed =" + CharSequences.quoteIfChars(value)
        );
    }

    @Override
    C createContext();
}
