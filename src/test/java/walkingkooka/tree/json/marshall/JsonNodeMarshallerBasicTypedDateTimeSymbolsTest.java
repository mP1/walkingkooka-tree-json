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

import walkingkooka.datetime.DateTimeSymbols;
import walkingkooka.tree.json.JsonNode;

import java.text.DateFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public final class JsonNodeMarshallerBasicTypedDateTimeSymbolsTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedDateTimeSymbols, DateTimeSymbols> {

    @Override
    public JsonNodeMarshallerBasicTypedDateTimeSymbols createJsonMarshaller() {
        return JsonNodeMarshallerBasicTypedDateTimeSymbols.instance();
    }

    @Override
    public DateTimeSymbols createJsonNodeMarshallingValue() {
        return DateTimeSymbols.fromDateFormatSymbols(
            new DateFormatSymbols(
                Locale.forLanguageTag("EN-AU")
            )
        );
    }

    @Override
    public Class<DateTimeSymbols> jsonNodeMarshallingValueType() {
        return DateTimeSymbols.class;
    }

    @Override
    JsonNode node() {
        final DateTimeSymbols symbols = this.createJsonNodeMarshallingValue();

        return JsonNode.object()
            .set(JsonNodeMarshallerBasicTypedDateTimeSymbols.AMPMS_PROPERTY, jsonArray(symbols.ampms()))
            .set(JsonNodeMarshallerBasicTypedDateTimeSymbols.MONTH_NAMES_PROPERTY, jsonArray(symbols.monthNames()))
            .set(JsonNodeMarshallerBasicTypedDateTimeSymbols.MONTH_NAME_ABBREVIATIONS_PROPERTY, jsonArray(symbols.monthNameAbbreviations()))
            .set(JsonNodeMarshallerBasicTypedDateTimeSymbols.WEEKDAY_NAMES_PROPERTY, jsonArray(symbols.weekDayNames()))
            .set(JsonNodeMarshallerBasicTypedDateTimeSymbols.WEEKDAY_NAME_ABBREVIATIONS_PROPERTY, jsonArray(symbols.weekDayNameAbbreviations()));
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
    DateTimeSymbols jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "date-time-symbols";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedDateTimeSymbols> type() {
        return JsonNodeMarshallerBasicTypedDateTimeSymbols.class;
    }
}
