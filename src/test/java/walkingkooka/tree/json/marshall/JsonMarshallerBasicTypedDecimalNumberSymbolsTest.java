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

import walkingkooka.math.DecimalNumberSymbols;
import walkingkooka.tree.json.JsonNode;

import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public final class JsonMarshallerBasicTypedDecimalNumberSymbolsTest extends JsonMarshallerBasicTypedTestCase2<JsonMarshallerBasicTypedDecimalNumberSymbols, DecimalNumberSymbols> {

    @Override
    JsonMarshallerBasicTypedDecimalNumberSymbols marshaller() {
        return JsonMarshallerBasicTypedDecimalNumberSymbols.instance();
    }

    @Override
    DecimalNumberSymbols value() {
        return DecimalNumberSymbols.fromDecimalFormatSymbols(
            '+',
            new DecimalFormatSymbols(
                Locale.forLanguageTag("EN-AU")
            )
        ).setInfinitySymbol("Infinity")
            .setNanSymbol("NaN")
            .setPermillSymbol('^');
    }

    @Override
    JsonNode node() {
        final DecimalNumberSymbols symbols = this.value();

        return JsonNode.object()
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.NEGATIVE_SIGN_PROPERTY, JsonNode.string("-"))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.POSITIVE_SIGN_PROPERTY, JsonNode.string("+"))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.ZERO_DIGIT_PROPERTY, JsonNode.string("0"))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.CURRENCY_SYMBOL_PROPERTY, JsonNode.string("$"))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.DECIMAL_SEPARATOR_PROPERTY, JsonNode.string("."))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.EXPONENT_SYMBOL_PROPERTY, JsonNode.string("e"))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.GROUP_SEPARATOR_PROPERTY, JsonNode.string(","))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.INFINITY_SYMBOL_PROPERTY, JsonNode.string("Infinity"))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.MONETARY_DECIMAL_SEPARATOR_PROPERTY, JsonNode.string("."))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.NAN_SYMBOL_PROPERTY, JsonNode.string("NaN"))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.PERCENT_SYMBOL_PROPERTY, JsonNode.string("%"))
            .set(JsonMarshallerBasicTypedDecimalNumberSymbols.PERMILL_SYMBOL_PROPERTY, JsonNode.string("^"));
    }

    private static JsonNode jsonArray(final List<String> strings) {
        return JsonNode.array()
            .setChildren(
                strings.stream()
                    .map(JsonNode::string)
                    .collect(Collectors.toList())
            );
    }

    @Override
    DecimalNumberSymbols jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "decimal-number-symbols";
    }

    @Override
    Class<DecimalNumberSymbols> marshallerType() {
        return DecimalNumberSymbols.class;
    }

    @Override
    public Class<JsonMarshallerBasicTypedDecimalNumberSymbols> type() {
        return JsonMarshallerBasicTypedDecimalNumberSymbols.class;
    }
}
