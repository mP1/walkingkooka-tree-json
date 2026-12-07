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

import java.util.Currency;
import java.util.Optional;

public final class JsonNodeMarshallerBasicTypedCurrencyTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedCurrency, Currency> {

    @Test
    public void testUnmarshall2() {
        final String currencyCode = "AUD";
        final Currency currency = Currency.getInstance("NZD");

        this.unmarshallAndCheck(
            JsonNodeMarshallerBasicTypedCurrency.instance(),
            JsonNode.string(currencyCode),
            new FakeJsonNodeUnmarshallContext() {
                @Override
                public Optional<Currency> currencyForCurrencyCode(final CurrencyCode cc) {
                    checkEquals(
                        currencyCode,
                        cc.value(),
                        "currencyCode"
                    );
                    return Optional.of(currency);
                }

                @Override
                public <T> T unmarshall(final JsonNode node,
                                        final Class<T> type) {
                    return type.cast(
                        JsonNodeMarshallerBasicTypedCurrencyCode.instance()
                            .unmarshall(
                                node,
                                this
                            )
                    );
                }
            },
            currency
        );
    }

    @Test
    public void testUnmarshallAllCurrencies() {
        for (final CurrencyCode currencyCode : CURRENCY_CONTEXT.availableCurrencies()) {
            this.unmarshallAndCheck(
                JsonNodeMarshallerBasicTypedCurrency.instance(),
                JsonNode.string(currencyCode.value()),
                JSON_NODE_UNMARSHALL_CONTEXT,
                Currency.getInstance(
                    currencyCode.value()
                )
            );
        }
    }

    @Override
    public JsonNodeMarshallerBasicTypedCurrency createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedCurrency.instance();
    }

    @Override
    public Currency createJsonNodeMarshallingValue() {
        return Currency.getInstance("AUD");
    }

    @Override
    public Class<Currency> jsonNodeMarshallingValueType() {
        return Currency.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string(
            this.createJsonNodeMarshallingValue()
                .toString()
        );
    }

    @Override
    Currency jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "currency";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedCurrency> type() {
        return JsonNodeMarshallerBasicTypedCurrency.class;
    }
}
