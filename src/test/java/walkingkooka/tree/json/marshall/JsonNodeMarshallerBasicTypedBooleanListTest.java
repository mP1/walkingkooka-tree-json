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

import walkingkooka.collect.list.BooleanList;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedBooleanListTest extends JsonNodeMarshallerBasicTypedTestCase<JsonNodeMarshallerBasicTypedBooleanList, BooleanList> {

    @Override
    public JsonNodeMarshallerBasicTypedBooleanList createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedBooleanList.instance();
    }

    @Override
    public BooleanList createJsonNodeMarshallingValue() {
        return BooleanList.EMPTY.concat(true)
            .concat(false)
            .concat(null);
    }

    @Override
    public Class<BooleanList> jsonNodeMarshallingValueType() {
        return BooleanList.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.array()
            .append(true)
            .append(false)
            .appendNull();
    }

    @Override
    BooleanList jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "boolean-list";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedBooleanList> type() {
        return JsonNodeMarshallerBasicTypedBooleanList.class;
    }
}
