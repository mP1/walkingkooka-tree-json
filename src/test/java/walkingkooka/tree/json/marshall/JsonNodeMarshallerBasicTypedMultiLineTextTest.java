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

import walkingkooka.text.MultiLineText;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedMultiLineTextTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedMultiLineText, MultiLineText> {

    @Override
    public JsonNodeMarshallerBasicTypedMultiLineText createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedMultiLineText.instance();
    }

    @Override
    public MultiLineText createJsonNodeMarshallingValue() {
        return MultiLineText.EMPTY.setText("{\n  \"Hello\": \"World123\"\n}");
    }

    @Override
    public Class<MultiLineText> jsonNodeMarshallingValueType() {
        return MultiLineText.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string("{\n  \"Hello\": \"World123\"\n}");
    }

    @Override
    MultiLineText jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "multi-line-text";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedMultiLineText> type() {
        return JsonNodeMarshallerBasicTypedMultiLineText.class;
    }
}
