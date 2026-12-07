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

import org.junit.jupiter.api.Test;
import walkingkooka.currency.CurrencyCodeSet;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedCurrencyCodeSetTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedCurrencyCodeSet, CurrencyCodeSet> {

    @Test
    public void testUnmarshallAllCurrencies() {
        final CurrencyCodeSet currencyCodeSet = CurrencyCodeSet.EMPTY.setElements(
            CURRENCY_CONTEXT.availableCurrencies()
        );

        this.unmarshallAndCheck(
            JsonNodeMarshallerBasicTypedCurrencyCodeSet.instance(),
            JsonNode.string(
                currencyCodeSet.text()
            ),
            JsonNodeUnmarshallContexts.fake(),
            currencyCodeSet
        );
    }

    @Override
    public JsonNodeMarshallerBasicTypedCurrencyCodeSet createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedCurrencyCodeSet.instance();
    }

    @Override
    public CurrencyCodeSet createJsonNodeMarshallingValue() {
        return CurrencyCodeSet.parse("AUD,NZD");
    }

    @Override
    public Class<CurrencyCodeSet> jsonNodeMarshallingValueType() {
        return CurrencyCodeSet.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string("AUD,NZD");
    }

    @Override
    CurrencyCodeSet jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "currency-code-set";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedCurrencyCodeSet> type() {
        return JsonNodeMarshallerBasicTypedCurrencyCodeSet.class;
    }
}
