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
import walkingkooka.collect.map.Maps;
import walkingkooka.tree.json.JsonNode;

import java.util.Map;

public final class JsonNodeMarshallerBasicTypedMapTest extends JsonNodeMarshallerBasicTypedTestCase<JsonNodeMarshallerBasicTypedMap, Map<?, ?>> {

    @BeforeAll
    public static void beforeAll() {
        TestJsonNodeValue.register();
    }

    @AfterAll
    public static void afterAll() {
        TestJsonNodeValue.unregister();
    }

    @Override
    public void testTypeNameFromClass() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testMarshallUnmarshallOptional() {
        throw new UnsupportedOperationException();
    }

    @Test
    public void testUnmarshallBooleanFails() {
        this.unmarshallFailed(
            JsonNode.booleanNode(true),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallNumberFails() {
        this.unmarshallFailed(
            JsonNode.number(123),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallStringFails() {
        this.unmarshallFailed(
            JsonNode.string("abc123"),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallObjectFails() {
        this.unmarshallFailed(
            JsonNode.object(),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallEmptyArray() {
        this.unmarshallAndCheck(JsonNode.array(), Maps.empty());
    }

    @Test
    public void testMarshallEmptyMap() {
        this.marshallWithTypeAndCheck(Maps.empty(), typeAndValue(JsonNode.array()));
    }

    @Override
    public JsonNodeMarshallerBasicTypedMap createJsonMarshaller() {
        return JsonNodeMarshallerBasicTypedMap.instance();
    }

    @Override
    public Map<?, ?> createJsonNodeMarshallingValue() {
        return Maps.of(Boolean.TRUE, null,
            123.5, "abc123",
            TestJsonNodeValue.with("test-has-json-node-a1"), Boolean.FALSE);
    }

    @Override
    public Class<Map<?, ?>> jsonNodeMarshallingValueType() {
        return Cast.to(Map.class);
    }

    @Override
    JsonNode node() {
        return JsonNode.array()
            .appendChild(entry(JsonNode.booleanNode(Boolean.TRUE), JsonNode.nullNode()))
            .appendChild(entry(JsonNode.number(123.5), JsonNode.string("abc123")))
            .appendChild(entry(JSON_NODE_MARSHALL_CONTEXT.marshallWithType(TestJsonNodeValue.with("test-has-json-node-a1")), JsonNode.booleanNode(Boolean.FALSE)));
    }

    private JsonNode entry(final JsonNode key, final JsonNode value) {
        return JsonNode.object()
            .set(JsonNodeMarshallerBasicTypedMap.ENTRY_KEY, key)
            .set(JsonNodeMarshallerBasicTypedMap.ENTRY_VALUE, value);
    }

    @Override
    Map<?, ?> jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "map";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedMap> type() {
        return JsonNodeMarshallerBasicTypedMap.class;
    }
}
