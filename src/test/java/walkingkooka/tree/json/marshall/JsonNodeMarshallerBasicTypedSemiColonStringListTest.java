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

import walkingkooka.collect.list.SemiColonStringList;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedSemiColonStringListTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedSemiColonStringList, SemiColonStringList> {

    @Override
    public void testMarshallUnmarshallList() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testMarshallUnmarshallSet() {
        throw new UnsupportedOperationException();
    }

    @Override
    public JsonNodeMarshallerBasicTypedSemiColonStringList createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedSemiColonStringList.instance();
    }

    @Override
    public SemiColonStringList createJsonNodeMarshallingValue() {
        return SemiColonStringList.EMPTY.concat("abc")
            .concat("123;")
            .concat("\"Hello\r\n\"");
    }

    @Override
    public Class<SemiColonStringList> jsonNodeMarshallingValueType() {
        return SemiColonStringList.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string("abc;\"123;\";\"\"\"Hello\r\n\"\"\"");
    }

    @Override
    SemiColonStringList jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "semi-colon-string-list";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedSemiColonStringList> type() {
        return JsonNodeMarshallerBasicTypedSemiColonStringList.class;
    }
}
