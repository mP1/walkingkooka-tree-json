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

import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonPropertyName;

public final class JsonMarshallerBasicTypedJsonNodePropertyNameTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonMarshallerBasicTypedJsonNodePropertyName, JsonPropertyName> {

    @Override
    public JsonMarshallerBasicTypedJsonNodePropertyName createJsonNodeMarshaller() {
        return JsonMarshallerBasicTypedJsonNodePropertyName.instance();
    }

    @Override
    public JsonPropertyName createJsonNodeMarshallingValue() {
        return JsonPropertyName.with("prop-1");
    }

    @Override
    public Class<JsonPropertyName> jsonNodeMarshallingValueType() {
        return JsonPropertyName.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string(this.createJsonNodeMarshallingValue().toString());
    }

    @Override
    JsonPropertyName jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "json-property-name";
    }

    @Override
    public Class<JsonMarshallerBasicTypedJsonNodePropertyName> type() {
        return JsonMarshallerBasicTypedJsonNodePropertyName.class;
    }
}
