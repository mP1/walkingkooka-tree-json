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
import walkingkooka.ToStringTesting;
import walkingkooka.collect.list.CsvStringList;
import walkingkooka.collect.list.StringList;
import walkingkooka.collect.list.TsvStringList;
import walkingkooka.currency.CurrencyCodeSet;
import walkingkooka.currency.CurrencyExchangeSet;
import walkingkooka.currency.CurrencyList;
import walkingkooka.datetime.DateTimeSymbolsList;
import walkingkooka.datetime.LocalDateList;
import walkingkooka.datetime.LocalDateTimeList;
import walkingkooka.datetime.LocalTimeList;
import walkingkooka.environment.EnvironmentValueNameSet;
import walkingkooka.locale.LocaleLanguageTagSet;
import walkingkooka.locale.LocaleList;
import walkingkooka.math.DecimalNumberSymbolsList;
import walkingkooka.math.NumberList;
import walkingkooka.net.header.ETagList;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonNodeException;
import walkingkooka.tree.json.JsonObject;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertThrows;

public abstract class JsonNodeMarshallerBasicTestCase2<M extends JsonNodeMarshallerBasic<T>, T> extends JsonNodeMarshallerBasicTestCase<M>
    implements JsonNodeMarshallerUnmarshallerTesting<T, JsonNodeMarshallUnmarshallContext>,
    JsonNodeMarshallerTesting2<M, T, JsonNodeMarshallContext>,
    JsonNodeUnmarshallerTesting2<M, T, JsonNodeUnmarshallContext>,
    JsonNodeMarshallUnmarshallContextTesting,
    ToStringTesting {

    JsonNodeMarshallerBasicTestCase2() {
        super();
    }

    @Test
    public final void testType() {
        final M marshaller = this.createJsonMarshaller();
        this.checkEquals(
            this.jsonNodeMarshallingValueType(),
            marshaller.type(),
            () -> ".type failed for " + marshaller
        );
    }

    @Test
    public final void testUnmarshallNullJsonNodeFails() {
        assertThrows(
            java.lang.NullPointerException.class,
            () -> this.createJsonMarshaller()
                .unmarshall(
                    null,
                    this.createContext()
                )
        );
    }

    // not final
    @Test
    public void testUnmarshallJsonNullNode() {
        this.unmarshallAndCheck(
            JsonNode.nullNode(),
            this.jsonNullNode()
        );
    }

    abstract T jsonNullNode();

    @Test
    public final void testUnmarshall() {
        if (false == this instanceof JsonNodeMarshallerBasicTypedCollectionCollectionTest) {
            this.unmarshallAndCheck(
                this.node(),
                this.createJsonNodeMarshallingValue()
            );
        }
    }

    @Test
    public final void testUnmarshallWithType() {
        if (false == this instanceof JsonNodeMarshallerBasicTypedCollectionCollectionTest) {
            this.unmarshallWithTypeAndCheck(
                this.nodeWithType(),
                this.createJsonNodeMarshallingValue()
            );
        }
    }

    @Test
    public final void testMarshallWithNull() {
        this.marshallAndCheck(
            null,
            JsonNode.nullNode()
        );
    }

    @Test
    public final void testMarshall() {
        this.marshallAndCheck(
            this.createJsonNodeMarshallingValue(),
            this.node()
        );
    }

    @Test
    public final void testMarshallWithTypeNull() {
        this.marshallWithTypeAndCheck(
            null,
            JsonNode.nullNode()
        );
    }

    @Test
    public final void testMarshallWithType() {
        this.marshallWithTypeAndCheck(
            this.createJsonNodeMarshallingValue(),
            this.nodeWithType()
        );
    }

    @Test
    public final void testMarshallUnmarshallMarshallWithTypeFromJsonNodeWithType() {
        if (false == this instanceof JsonNodeMarshallerBasicTypedCollectionCollectionTest) {
            final T value = this.createJsonNodeMarshallingValue();

            final JsonNode json = this.createJsonMarshaller()
                .marshallWithType(
                    value,
                    this.createContext()
                );

            this.checkEquals(value,
                this.createContext()
                    .unmarshallWithType(json),
                () -> "roundtrip starting with value failed fromValue: " + value + " -> json: " + json
            );
        }
    }

    @Test
    public final void testMarshallUnmarshallFromJsonNodeWithTypeMapperMarshallWithType() {
        if (false == this instanceof JsonNodeMarshallerBasicTypedCollectionCollectionTest) {
            final JsonNode json = this.nodeWithType();

            final T value = this.createContext().
                unmarshallWithType(json);

            this.checkEquals(json,
                this.createJsonMarshaller()
                    .marshallWithType(
                        value,
                        this.createContext()
                    ),
                () -> "roundtrip starting with node failed, json: " + json + " -> value:: " + value
            );
        }
    }

    @Test
    public final void testMarshallUnmarshallMarshallWithTypeObjectFromJsonNodeWithType() {
        if (false == this instanceof JsonNodeMarshallerBasicTypedCollectionCollectionTest) {
            final T value = this.createJsonNodeMarshallingValue();

            final JsonNode json = this.createJsonMarshaller()
                .marshallWithType(
                    value,
                    this.createContext()
                );

            this.checkEquals(value,
                this.createContext()
                    .unmarshallWithType(json),
                () -> "roundtrip starting with value failed, value: " + value + " -> json: " + json
            );
        }
    }

    @Test
    public final void testMarshallUnmarshallOptional() {
        final T value = this.createJsonNodeMarshallingValue();
        final Optional<T> optional = Optional.of(value);

        final JsonNode jsonNode = this.createContext()
            .marshallOptional(optional);

        this.checkEquals(
            optional,
            this.createContext()
                .unmarshallOptional(
                    jsonNode,
                    type(value)
                ),
            () -> "roundtrip optional: " + optional + " -> json: " + jsonNode
        );
    }

    @Test
    public final void testMarshallUnmarshallOptionalWithType() {
        final T value = this.createJsonNodeMarshallingValue();
        final Optional<T> optional = Optional.of(value);

        final JsonNode jsonNode = this.createContext()
            .marshallOptionalWithType(optional);

        this.checkEquals(
            optional,
            this.createContext()
                .unmarshallOptionalWithType(jsonNode),
            () -> "roundtrip optional: " + optional + " -> json: " + jsonNode
        );
    }

    // not final
    @Test
    public void testMarshallUnmarshallList() {
        final T value = this.createJsonNodeMarshallingValue();
        final List<T> list = List.of(value);

        final JsonNode jsonNode = this.createContext()
            .marshallCollection(list);

        this.checkEquals(
            list,
            this.createContext()
                .unmarshallList(
                    jsonNode,
                    type(value)
                ),
            () -> "roundtrip list: " + list + " -> json: " + jsonNode
        );
    }

    // not final
    @Test
    public void testMarshallUnmarshallSet() {
        final T value = this.createJsonNodeMarshallingValue();
        final Set<T> set = Set.of(value);

        final JsonNode jsonNode = this.createContext()
            .marshallCollection(set);

        this.checkEquals(
            set,
            this.createContext()
                .unmarshallSet(
                    jsonNode,
                    type(value)
                ),
            () -> "roundtrip set: " + set + " -> json: " + jsonNode
        );
    }

    @Test
    public final void testMarshallUnmarshallMapStringKey() {
        final T value = this.createJsonNodeMarshallingValue();

        final Map<String, T> map = Map.of(
            "key1",
            value
        );

        final JsonNode jsonNode = this.createContext()
            .marshallMap(map);

        this.checkEquals(
            map,
            this.createContext()
                .unmarshallMap(
                    jsonNode,
                    String.class,
                    type(value)
                ),
            () -> "roundtrip marshall: " + map + " -> json: " + jsonNode
        );
    }

    @Test
    public final void testMarshallUnmarshallMapNonStringKey() {
        final T value = this.createJsonNodeMarshallingValue();

        final Map<Integer, T> map = Map.of(123, value);

        final JsonNode jsonNode = this.createContext()
            .marshallMap(map);

        this.checkEquals(
            map,
            this.createContext()
                .unmarshallMap(
                    jsonNode,
                    Integer.class,
                    type(value)
                ),
            () -> "roundtrip marshall: " + map + " -> json: " + jsonNode
        );
    }

    private static Class<?> type(final Object value) {
        return value instanceof CurrencyCodeSet ||
            value instanceof CurrencyExchangeSet ||
            value instanceof CurrencyList ||
            value instanceof CsvStringList ||
            value instanceof DateTimeSymbolsList ||
            value instanceof DecimalNumberSymbolsList ||
            value instanceof EnvironmentValueNameSet ||
            value instanceof ETagList ||
            value instanceof LocaleLanguageTagSet ||
            value instanceof LocaleList ||
            value instanceof LocalDateList ||
            value instanceof LocalDateTimeList ||
            value instanceof LocalTimeList ||
            value instanceof NumberList ||
            value instanceof StringList ||
            value instanceof TsvStringList ?
            value.getClass() :
            value instanceof List ?
                List.class :
                value instanceof Set ?
                    Set.class : value instanceof Map ?
                    Map.class :
                    value.getClass();
    }

    @Test
    public final void testMarshallUnmarshallTypeList() {
        final List<T> list = List.of(this.createJsonNodeMarshallingValue());

        final JsonNode jsonNode = this.createContext().marshallCollectionWithType(list);

        this.checkEquals(
            list,
            this.createContext()
                .unmarshallListWithType(jsonNode),
            () -> "roundtrip list: " + list + " -> json: " + jsonNode
        );
    }

    @Test
    public final void testMarshallUnmarshallTypeSet() {
        final Set<T> set = Set.of(this.createJsonNodeMarshallingValue());

        final JsonNode jsonNode = this.createContext()
            .marshallCollectionWithType(set);

        this.checkEquals(
            set,
            this.createContext()
                .unmarshallSetWithType(jsonNode),
            () -> "roundtrip set: " + set + " -> json: " + jsonNode
        );
    }

    @Test
    public final void testMarshallUnmarshallTypeMap() {
        final Map<String, T> map = Map.of("key1", this.createJsonNodeMarshallingValue());

        final JsonNode jsonNode = this.createContext()
            .marshallMapWithType(map);

        this.checkEquals(
            map,
            this.createContext()
                .unmarshallMapWithType(jsonNode),
            () -> "roundtrip marshall: " + map + " -> json: " + jsonNode
        );
    }

    @Test
    public final void testToString() {
        this.toStringAndCheck(
            this.createJsonMarshaller(),
            this.typeName()
        );
    }

    @Override
    public final M createJsonNodeUnmarshaller() {
        return this.createJsonMarshaller();
    }

    abstract boolean requiresTypeName();

    abstract JsonNode node();

    final JsonNode nodeWithType() {
        final JsonNode node = this.node();
        return this.requiresTypeName() ?
            typeAndValue(node) :
            node;
    }

    final <T extends Throwable> void unmarshallFailed(final JsonNode node,
                                                      final Class<T> thrown) {
        Class<? extends Throwable> reallyThrown = JsonNodeUnmarshallException.class;
        if (JsonNodeException.class.isAssignableFrom(thrown) || java.lang.NullPointerException.class == thrown) {
            reallyThrown = thrown;
        }

        assertThrows(
            reallyThrown,
            () -> this.createJsonMarshaller()
                .unmarshall(
                    node,
                    this.createContext()
                )
        );
    }

    final void unmarshallAndCheck(final JsonNodeMarshallerBasic<T> marshaller,
                                  final JsonNode node,
                                  final JsonNodeUnmarshallContext context,
                                  final T value) {
        this.checkEquals(
            value,
            marshaller.unmarshall(
                node,
                context
            ),
            () -> "unmarshall failed " + node);
    }

    final void unmarshallWithTypeAndCheck(final JsonNode node,
                                          final T value) {
        this.checkEquals(
            value,
            this.createContext()
                .unmarshallWithType(node),
            () -> "unmarshall failed " + node
        );
    }

    final void marshallWithTypeAndCheck(final T value,
                                        final JsonNode node) {
        this.marshallWithTypeAndCheck(
            this.createJsonMarshaller(),
            value,
            node
        );
    }

    final void marshallWithTypeAndCheck(final JsonNodeMarshallerBasic<T> marshaller,
                                        final T value,
                                        final JsonNode node) {
        this.checkEquals(
            node,
            marshaller.marshallWithType(
                value,
                this.createContext()
            ),
            () -> "marshallWithType failed " + node
        );
    }

    abstract String typeName();

    final JsonObject typeAndValue(final JsonNode value) {
        return JsonNodeContextBasic.typeAndValue(
            this.typeName(),
            value
        );
    }

    @Override
    public final T unmarshall(final JsonNode node,
                              final JsonNodeUnmarshallContext context) {
        return context.unmarshall(
            node,
            this.jsonNodeMarshallingValueType()
        );
    }


    @Override
    public final JsonNodeMarshallUnmarshallContext createContext() {
        return JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT;
    }
}
