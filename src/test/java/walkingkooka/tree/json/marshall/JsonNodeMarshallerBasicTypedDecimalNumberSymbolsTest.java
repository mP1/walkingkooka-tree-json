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

public final class JsonNodeMarshallerBasicTypedDecimalNumberSymbolsTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedDecimalNumberSymbols, DecimalNumberSymbols> {

    @Override
    public JsonNodeMarshallerBasicTypedDecimalNumberSymbols createJsonMarshaller() {
        return JsonNodeMarshallerBasicTypedDecimalNumberSymbols.instance();
    }

    @Override
    public DecimalNumberSymbols createJsonNodeMarshallingValue() {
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
    public Class<DecimalNumberSymbols> jsonNodeMarshallingValueType() {
        return DecimalNumberSymbols.class;
    }

    @Override
    JsonNode node() {
        final DecimalNumberSymbols symbols = this.createJsonNodeMarshallingValue();

        return JsonNode.object()
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.NEGATIVE_SIGN_PROPERTY, JsonNode.string("-"))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.POSITIVE_SIGN_PROPERTY, JsonNode.string("+"))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.ZERO_DIGIT_PROPERTY, JsonNode.string("0"))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.CURRENCY_SYMBOL_PROPERTY, JsonNode.string("$"))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.DECIMAL_SEPARATOR_PROPERTY, JsonNode.string("."))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.EXPONENT_SYMBOL_PROPERTY, JsonNode.string("e"))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.GROUP_SEPARATOR_PROPERTY, JsonNode.string(","))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.INFINITY_SYMBOL_PROPERTY, JsonNode.string("Infinity"))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.MONETARY_DECIMAL_SEPARATOR_PROPERTY, JsonNode.string("."))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.NAN_SYMBOL_PROPERTY, JsonNode.string("NaN"))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.PERCENT_SYMBOL_PROPERTY, JsonNode.string("%"))
            .set(JsonNodeMarshallerBasicTypedDecimalNumberSymbols.PERMILL_SYMBOL_PROPERTY, JsonNode.string("^"));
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
    public Class<JsonNodeMarshallerBasicTypedDecimalNumberSymbols> type() {
        return JsonNodeMarshallerBasicTypedDecimalNumberSymbols.class;
    }
}
