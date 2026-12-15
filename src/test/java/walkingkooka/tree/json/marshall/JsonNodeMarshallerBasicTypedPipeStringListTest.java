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

import walkingkooka.collect.list.PipeStringList;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedPipeStringListTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedPipeStringList, PipeStringList> {

    @Override
    public void testMarshallUnmarshallList() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testMarshallUnmarshallSet() {
        throw new UnsupportedOperationException();
    }

    @Override
    public JsonNodeMarshallerBasicTypedPipeStringList createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedPipeStringList.instance();
    }

    @Override
    public PipeStringList createJsonNodeMarshallingValue() {
        return PipeStringList.EMPTY.concat("abc")
            .concat("123,")
            .concat("\"Hello\r\n\"");
    }

    @Override
    public Class<PipeStringList> jsonNodeMarshallingValueType() {
        return PipeStringList.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string("abc|123,|\"\"\"Hello\r\n\"\"\"");
    }

    @Override
    PipeStringList jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "pipe-string-list";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedPipeStringList> type() {
        return JsonNodeMarshallerBasicTypedPipeStringList.class;
    }
}
