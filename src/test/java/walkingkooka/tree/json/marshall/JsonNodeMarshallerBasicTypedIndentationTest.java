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

import walkingkooka.text.Indentation;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedIndentationTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedIndentation, Indentation> {

    @Override
    public JsonNodeMarshallerBasicTypedIndentation createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedIndentation.instance();
    }

    @Override
    public Indentation createJsonNodeMarshallingValue() {
        return Indentation.with(
            '\t',
            2
        );
    }

    @Override
    public Class<Indentation> jsonNodeMarshallingValueType() {
        return Indentation.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string("\t\t");
    }

    @Override
    Indentation jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "indentation";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedIndentation> type() {
        return JsonNodeMarshallerBasicTypedIndentation.class;
    }
}
