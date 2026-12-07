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
import walkingkooka.currency.CurrencyCode;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedCurrencyCodeTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedCurrencyCode, CurrencyCode> {

    @Test
    public void testUnmarshall2() {
        final CurrencyCode currencyCode = CurrencyCode.parse("NZD");

        this.unmarshallAndCheck(
            JsonNodeMarshallerBasicTypedCurrencyCode.instance(),
            JsonNode.string(currencyCode.value()),
            JsonNodeUnmarshallContexts.fake(),
            currencyCode
        );
    }

    @Test
    public void testUnmarshallAllCurrencies() {
        for (final CurrencyCode currencyCode : CURRENCY_CONTEXT.availableCurrencies()) {
            this.unmarshallAndCheck(
                JsonNodeMarshallerBasicTypedCurrencyCode.instance(),
                JsonNode.string(currencyCode.value()),
                JsonNodeUnmarshallContexts.fake(),
                currencyCode
            );
        }
    }

    @Override
    public JsonNodeMarshallerBasicTypedCurrencyCode createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedCurrencyCode.instance();
    }

    @Override
    public CurrencyCode createJsonNodeMarshallingValue() {
        return CurrencyCode.parse("AUD");
    }

    @Override
    public Class<CurrencyCode> jsonNodeMarshallingValueType() {
        return CurrencyCode.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string(
            this.createJsonNodeMarshallingValue()
                .toString()
        );
    }

    @Override
    CurrencyCode jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "currency-code";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedCurrencyCode> type() {
        return JsonNodeMarshallerBasicTypedCurrencyCode.class;
    }
}
