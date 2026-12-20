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
import walkingkooka.datetime.DateTimeSymbolsList;
import walkingkooka.tree.json.JsonNode;

/**
 * A {@link JsonNodeMarshallerBasic} that handles {@link DateTimeSymbolsList} that handles {@link walkingkooka.tree.json.JsonArray} with each element representing a single {@link walkingkooka.datetime.DateTimeSymbols}.
 */
final class JsonNodeMarshallerBasicTypedDateTimeSymbolsList extends JsonNodeMarshallerBasicTyped<DateTimeSymbolsList> {

    static JsonNodeMarshallerBasicTypedDateTimeSymbolsList instance() {
        return new JsonNodeMarshallerBasicTypedDateTimeSymbolsList();
    }

    private JsonNodeMarshallerBasicTypedDateTimeSymbolsList() {
        super();
    }

    @Override
    void register() {
        this.registerTypeNameAndType();
    }

    @Override
    Class<DateTimeSymbolsList> type() {
        return DateTimeSymbolsList.class;
    }

    @Override
    String typeName() {
        return JsonNodeContext.computeTypeName(DateTimeSymbolsList.class);
    }

    @Override
    DateTimeSymbolsList unmarshallNull(final JsonNodeUnmarshallContext context) {
        return null;
    }

    @Override
    DateTimeSymbolsList unmarshallNonNull(final JsonNode node,
                                          final JsonNodeUnmarshallContext context) {
        return DateTimeSymbolsList.fromDelimiterStringList(
            CsvStringList.EMPTY.setElements(
                context.unmarshallList(
                    node,
                    String.class
                )
            )
        );
    }

    @Override
    JsonNode marshallNonNull(final DateTimeSymbolsList list,
                             final JsonNodeMarshallContext context) {
        return context.marshallCollection(
            list.csvStringList()
        );
    }
}
