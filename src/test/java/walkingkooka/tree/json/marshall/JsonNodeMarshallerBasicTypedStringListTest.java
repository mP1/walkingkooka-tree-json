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

import walkingkooka.collect.list.StringList;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedStringListTest extends JsonNodeMarshallerBasicTypedTestCase<JsonNodeMarshallerBasicTypedStringList, StringList> {

    @Override
    public JsonNodeMarshallerBasicTypedStringList createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedStringList.instance();
    }

    @Override
    public StringList createJsonNodeMarshallingValue() {
        return StringList.EMPTY.concat("111")
            .concat("\"222\"")
            .concat(null);
    }

    @Override
    public Class<StringList> jsonNodeMarshallingValueType() {
        return StringList.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.array()
            .append("111")
            .append("\"222\"")
            .appendNull();
    }

    @Override
    StringList jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "string-list";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedStringList> type() {
        return JsonNodeMarshallerBasicTypedStringList.class;
    }
}
