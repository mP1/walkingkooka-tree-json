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
import walkingkooka.currency.CurrencyList;
import walkingkooka.tree.json.JsonNode;

/**
 * A {@link JsonNodeMarshallerBasic} that handles {@link CurrencyList}
 */
final class JsonNodeMarshallerBasicTypedCurrencyList extends JsonNodeMarshallerBasicTyped<CurrencyList> {

    static JsonNodeMarshallerBasicTypedCurrencyList instance() {
        return new JsonNodeMarshallerBasicTypedCurrencyList();
    }

    private JsonNodeMarshallerBasicTypedCurrencyList() {
        super();
    }

    @Override
    void register() {
        this.registerTypeNameAndType();
    }

    @Override
    Class<CurrencyList> type() {
        return CurrencyList.class;
    }

    @Override
    String typeName() {
        return JsonNodeContext.computeTypeName(CurrencyList.class);
    }

    @Override
    CurrencyList unmarshallNull(final JsonNodeUnmarshallContext context) {
        return null;
    }

    @Override
    CurrencyList unmarshallNonNull(final JsonNode node,
                                   final JsonNodeUnmarshallContext context) {
        return CurrencyList.fromStringLikeList(
            context.unmarshall(
                node,
                CsvStringList.class
            )
        );
    }

    @Override
    JsonNode marshallNonNull(final CurrencyList list,
                             final JsonNodeMarshallContext context) {
        return context.marshall(
            list.csvStringList()
        );
    }
}
