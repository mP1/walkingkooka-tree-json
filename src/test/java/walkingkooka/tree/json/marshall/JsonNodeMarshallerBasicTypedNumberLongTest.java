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
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.NumericLossJsonNodeException;

public final class JsonNodeMarshallerBasicTypedNumberLongTest extends JsonNodeMarshallerBasicTypedTestCase<JsonNodeMarshallerBasicTypedNumberLong, Long> {

    @Test
    public void testUnmarshallBooleanFails() {
        this.unmarshallFailed(JsonNode.booleanNode(true), ClassCastException.class);
    }

    @Test
    public void testUnmarshallNumber() {
        this.unmarshallAndCheck(JsonNode.number(123),
            123L);
    }

    @Test
    public void testUnmarshallNumberDecimalFails() {
        this.unmarshallFailed(JsonNode.number(123.5), NumericLossJsonNodeException.class);
    }

    @Test
    public void testUnmarshallObjectFails() {
        this.unmarshallFailed(JsonNode.object(), ClassCastException.class);
    }

    @Test
    public void testUnmarshallStringFails() {
        this.unmarshallFailed(JsonNode.string("abc123"), NumberFormatException.class);
    }

    @Test
    public void testUnmarshallArrayFails() {
        this.unmarshallFailed(JsonNode.array(), ClassCastException.class);
    }

    @Override
    public JsonNodeMarshallerBasicTypedNumberLong createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedNumberLong.instance();
    }

    @Override
    public Long createJsonNodeMarshallingValue() {
        return 123L;
    }

    @Override
    public Class<Long> jsonNodeMarshallingValueType() {
        return Long.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string(Long.toString(this.createJsonNodeMarshallingValue()));
    }

    @Override
    Long jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "long";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedNumberLong> type() {
        return JsonNodeMarshallerBasicTypedNumberLong.class;
    }
}
