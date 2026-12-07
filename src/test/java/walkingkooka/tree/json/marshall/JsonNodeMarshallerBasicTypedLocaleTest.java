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
import walkingkooka.tree.json.JsonNode;

import java.util.Locale;

public final class JsonNodeMarshallerBasicTypedLocaleTest extends JsonNodeMarshallerBasicTypedTestCase<JsonNodeMarshallerBasicTypedLocale, Locale> {

    @Test
    public void testUnmarshallBooleanFails() {
        this.unmarshallFailed(JsonNode.booleanNode(true), ClassCastException.class);
    }

    @Test
    public void testUnmarshallNumberFails() {
        this.unmarshallFailed(JsonNode.number(1.5), ClassCastException.class);
    }

    @Test
    public void testUnmarshallObjectFails() {
        this.unmarshallFailed(JsonNode.object(), ClassCastException.class);
    }

    @Test
    public void testUnmarshallArrayFails() {
        this.unmarshallFailed(JsonNode.array(), ClassCastException.class);
    }

    @Test
    public void testUnmarshallAllLocales() {
        for (final Locale locale : LOCALE_CONTEXT.availableLocales()) {
            final String languageTag = locale.toLanguageTag();

            this.unmarshallAndCheck(
                JsonNodeMarshallerBasicTypedLocale.instance(),
                JsonNode.string(languageTag),
                JSON_NODE_UNMARSHALL_CONTEXT,
                Locale.forLanguageTag(languageTag)
            );
        }
    }

    @Override
    public JsonNodeMarshallerBasicTypedLocale createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedLocale.instance();
    }

    @Override
    public Locale createJsonNodeMarshallingValue() {
        return Locale.ENGLISH;
    }

    @Override
    public Class<Locale> jsonNodeMarshallingValueType() {
        return Locale.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string(this.createJsonNodeMarshallingValue().toLanguageTag());
    }

    @Override
    Locale jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "locale";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedLocale> type() {
        return JsonNodeMarshallerBasicTypedLocale.class;
    }
}
