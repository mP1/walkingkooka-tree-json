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

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import walkingkooka.Cast;
import walkingkooka.collect.list.Lists;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonPropertyName;

import java.math.BigDecimal;
import java.util.Optional;

public final class JsonNodeMarshallerBasicTypedOptionalTest extends JsonNodeMarshallerBasicTypedTestCase<JsonNodeMarshallerBasicTypedOptional, Optional<?>> {

    @BeforeAll
    public static void beforeAll() {
        TestJsonNodeValue.register();
    }

    @AfterAll
    public static void afterAll() {
        TestJsonNodeValue.unregister();
    }

    @Test
    public void testUnmarshallBooleanFails() {
        this.unmarshallFailed(JsonNode.booleanNode(true), ClassCastException.class);
    }

    @Test
    public void testUnmarshallNumberFails() {
        this.unmarshallFailed(JsonNode.number(123), ClassCastException.class);
    }

    @Test
    public void testUnmarshallStringFails() {
        this.unmarshallFailed(JsonNode.string("a1"), ClassCastException.class);
    }

    @Test
    public void testUnmarshallObjectFails() {
        this.unmarshallFailed(JsonNode.object(), ClassCastException.class);
    }

    @Test
    public void testUnmarshallArrayTwoElementsFails() {
        this.unmarshallFailed(
            JsonNode.array()
                .append(1)
                .append(2),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallEmptyArray() {
        this.unmarshallAndCheck(JsonNode.array(), Optional.empty());
    }

    @Test
    public void testUnmarshallArrayWithBooleanTrue() {
        this.unmarshallAndCheck(
            JsonNode.array()
                .append(true),
            Optional.of(true)
        );
    }

    @Test
    public void testUnmarshallArrayWithBooleanFalse() {
        this.unmarshallAndCheck(
            JsonNode.array()
                .append(false),
            Optional.of(false)
        );
    }

    @Test
    public void testUnmarshallArrayWithNumber() {
        this.unmarshallAndCheck(
            JsonNode.array()
                .append(1.5),
            Optional.of(1.5)
        );
    }

    @Test
    public void testUnmarshallArrayWithString() {
        this.unmarshallAndCheck(
            JsonNode.array()
                .append("abc123"),
            Optional.of("abc123")
        );
    }

    @Test
    public void testMarshallEmptyOptional() {
        this.marshallAndCheck(Optional.empty(), JsonNode.array());
    }

    @Test
    public void testMarshallBooleanTrue() {
        this.marshallAndCheck2(true, JsonNode.booleanNode(true));
    }

    @Test
    public void testMarshallBooleanFalse() {
        this.marshallAndCheck2(false, JsonNode.booleanNode(false));
    }

    @Test
    public void testMarshallDouble() {
        this.marshallAndCheck2(1.5, JsonNode.number(1.5));
    }

    @Test
    public void testMarshallString() {
        this.marshallAndCheck2("abc123", JsonNode.string("abc123"));
    }

    private void marshallAndCheck2(final Object value, final JsonNode arrayElement) {
        this.marshallAndCheck(Optional.of(value),
            JsonNode.array().appendChild(arrayElement));
    }

    @Test
    public void testMarshallUnmarshallEmpty() {
        this.roundtripAndCheck(Optional.empty());
    }

    @Test
    public void testMarshallUnmarshallBooleanTrue() {
        this.roundtripAndCheck(Optional.of(true));
    }

    @Test
    public void testMarshallUnmarshallBooleanFalse() {
        this.roundtripAndCheck(Optional.of(false));
    }

    @Test
    public void testMarshallUnmarshallNumber() {
        this.roundtripAndCheck(Optional.of(2.5));
    }

    @Test
    public void testMarshallUnmarshallString() {
        this.roundtripAndCheck(Optional.of("a1"));
    }

    @Test
    public void testMarshallUnmarshallBigDecimal() {
        this.roundtripAndCheck(Optional.of(BigDecimal.valueOf(123)));
    }

    @Test
    public void testMarshallUnmarshallJsonObjectWithProperties() {
        this.roundtripAndCheck(Optional.of(JsonNode.object()
            .set(JsonPropertyName.with("country"), JsonNode.string("australia"))
            .set(JsonPropertyName.with("year"), JsonNode.number(2019))
        ));
    }

    @Test
    public void testMarshallUnmarshallListBooleanNumberStringBigDecimal() {
        this.roundtripAndCheck(Optional.of(Lists.of(true, 1.0, "a1", BigDecimal.valueOf(123))));
    }

    @Test
    public void testMarshallUnmarshallTestJsonNodeMap() {
        this.roundtripAndCheck(Optional.of(TestJsonNodeValue.with("Test123")));
    }

    private void roundtripAndCheck(final Optional<?> value) {
        final JsonNodeMarshallerBasicTypedOptional marshaller = this.createJsonNodeMarshaller();
        final JsonNode json = marshaller.marshall(value, JSON_NODE_MARSHALL_CONTEXT);
        final Optional<?> from = marshaller.unmarshall(json, JSON_NODE_UNMARSHALL_CONTEXT);

        this.checkEquals(value, from, () -> "json\n" + json);

        final JsonNode jsonWithType = JSON_NODE_MARSHALL_CONTEXT
            .marshallWithType(value);
        final Optional<?> from2 = JSON_NODE_UNMARSHALL_CONTEXT
            .unmarshallWithType(jsonWithType);

        this.checkEquals(value, from2, () -> "jsonWithType\n" + jsonWithType);
    }

    @Override
    public JsonNodeMarshallerBasicTypedOptional createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedOptional.instance();
    }

    @Override
    public Optional<?> createJsonNodeMarshallingValue() {
        return Optional.of(JAVA_VALUE);
    }


    @Override
    public Class<Optional<?>> jsonNodeMarshallingValueType() {
        return Cast.to(Optional.class);
    }

    @Override
    JsonNode node() {
        return JsonNode.array().
            append(JAVA_VALUE);
    }

    private final static String JAVA_VALUE = "abc123";

    @SuppressWarnings("OptionalAssignedToNull")
    @Override
    Optional<?> jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "optional";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedOptional> type() {
        return JsonNodeMarshallerBasicTypedOptional.class;
    }
}
