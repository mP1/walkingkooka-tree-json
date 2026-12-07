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
import walkingkooka.Cast;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedGenericTest extends JsonNodeMarshallerBasicTypedTestCase<JsonNodeMarshallerBasicTypedGeneric<TestJsonNodeValue>, TestJsonNodeValue> {

    @BeforeAll
    public static void beforeAll() {
        TestJsonNodeValue.register();
    }

    @AfterAll
    public static void afterAll() {
        TestJsonNodeValue.unregister();
    }

    @Override
    public void testStaticUnmarshallMethodsNonPublic() {
        throw new UnsupportedOperationException();
    }

    @SuppressWarnings("unchecked")
    @Override
    public JsonNodeMarshallerBasicTypedGeneric<TestJsonNodeValue> createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedGeneric.with(TestJsonNodeValue.TYPE_NAME,
            TestJsonNodeValue::unmarshall,
            TestJsonNodeValue::marshall,
            TestJsonNodeValue.class);
    }

    @Override
    public TestJsonNodeValue createJsonNodeMarshallingValue() {
        return TestJsonNodeValue.with("a1");
    }

    @Override
    public Class<TestJsonNodeValue> jsonNodeMarshallingValueType() {
        return TestJsonNodeValue.class;
    }

    @Override
    JsonNode node() {
        return JSON_NODE_MARSHALL_CONTEXT.marshall(this.createJsonNodeMarshallingValue());
    }

    @Override
    TestJsonNodeValue jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return TestJsonNodeValue.TYPE_NAME;
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedGeneric<TestJsonNodeValue>> type() {
        return Cast.to(JsonNodeMarshallerBasicTypedGeneric.class);
    }
}
