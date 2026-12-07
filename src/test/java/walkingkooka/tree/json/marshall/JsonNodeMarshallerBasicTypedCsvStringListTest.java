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

import walkingkooka.collect.list.CsvStringList;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedCsvStringListTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedCsvStringList, CsvStringList> {

    @Override
    public void testMarshallUnmarshallList() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testMarshallUnmarshallSet() {
        throw new UnsupportedOperationException();
    }

    @Override
    public JsonNodeMarshallerBasicTypedCsvStringList createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedCsvStringList.instance();
    }

    @Override
    public CsvStringList createJsonNodeMarshallingValue() {
        return CsvStringList.EMPTY.concat("abc")
            .concat("123,")
            .concat("\"Hello\r\n\"");
    }

    @Override
    public Class<CsvStringList> jsonNodeMarshallingValueType() {
        return CsvStringList.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string("abc,\"123,\",\"\"\"Hello\r\n\"\"\"");
    }

    @Override
    CsvStringList jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "csv-string-list";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedCsvStringList> type() {
        return JsonNodeMarshallerBasicTypedCsvStringList.class;
    }
}
