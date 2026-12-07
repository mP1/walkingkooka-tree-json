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
import walkingkooka.locale.LocaleLanguageTag;
import walkingkooka.tree.json.JsonNode;

import java.util.Locale;

public final class JsonNodeMarshallerBasicTypedLocaleLanguageTagTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedLocaleLanguageTag, LocaleLanguageTag> {

    @Test
    public void testUnmarshall2() {
        final LocaleLanguageTag localeLanguageTag = LocaleLanguageTag.parse("en-NZ");

        this.unmarshallAndCheck(
            JsonNodeMarshallerBasicTypedLocaleLanguageTag.instance(),
            JsonNode.string(localeLanguageTag.value()),
            JsonNodeUnmarshallContexts.fake(),
            localeLanguageTag
        );
    }

    @Test
    public void testUnmarshallAllLocales() {
        for (final Locale locale : LOCALE_CONTEXT.availableLocales()) {
            final String languageTag = locale.toLanguageTag();

            this.unmarshallAndCheck(
                JsonNodeMarshallerBasicTypedLocaleLanguageTag.instance(),
                JsonNode.string(languageTag),
                JsonNodeUnmarshallContexts.fake(),
                LocaleLanguageTag.parse(languageTag)
            );
        }
    }

    @Override
    public JsonNodeMarshallerBasicTypedLocaleLanguageTag createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedLocaleLanguageTag.instance();
    }

    @Override
    public LocaleLanguageTag createJsonNodeMarshallingValue() {
        return LocaleLanguageTag.parse("en-AU");
    }

    @Override
    public Class<LocaleLanguageTag> jsonNodeMarshallingValueType() {
        return LocaleLanguageTag.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string(
            this.createJsonNodeMarshallingValue()
                .toString()
        );
    }

    @Override
    LocaleLanguageTag jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "locale-language-tag";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedLocaleLanguageTag> type() {
        return JsonNodeMarshallerBasicTypedLocaleLanguageTag.class;
    }
}
