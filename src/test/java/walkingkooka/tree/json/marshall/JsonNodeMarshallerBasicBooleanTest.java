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

public final class JsonNodeMarshallerBasicBooleanTest extends JsonNodeMarshallerBasicTestCase2<JsonNodeMarshallerBasicBoolean, Boolean> {

    @Test
    public void testUnmarshallTrue() {
        this.unmarshallAndCheck(JsonNode.booleanNode(true), true);
    }

    @Test
    public void testUnmarshallFalse() {
        this.unmarshallAndCheck(JsonNode.booleanNode(false), false);
    }

    @Test
    public void testMarshallTrue() {
        this.marshallWithTypeAndCheck(true, JsonNode.booleanNode(true));
    }

    @Test
    public void testMarshallFalse() {
        this.marshallWithTypeAndCheck(false, JsonNode.booleanNode(false));
    }

    @Override
    public JsonNodeMarshallerBasicBoolean createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicBoolean.instance();
    }

    @Override
    public Boolean createJsonNodeMarshallingValue() {
        return true;
    }

    @Override
    public Class<Boolean> jsonNodeMarshallingValueType() {
        return Boolean.class;
    }

    @Override
    boolean requiresTypeName() {
        return false;
    }

    @Override
    JsonNode node() {
        return JsonNode.booleanNode(this.createJsonNodeMarshallingValue());
    }

    @Override
    Boolean jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "boolean";
    }

    @Override
    public Class<JsonNodeMarshallerBasicBoolean> type() {
        return JsonNodeMarshallerBasicBoolean.class;
    }
}
