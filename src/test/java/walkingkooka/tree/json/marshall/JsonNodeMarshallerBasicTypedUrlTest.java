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
import walkingkooka.net.Url;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedUrlTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedUrl, Url> {

    @Test
    public void testUnmarshallAbsoluteUrl() {
        final String url = "http://example.com/path?a=1";

        this.marshallAndCheck(
            Url.parseAbsolute(url),
            JsonNode.string(url)
        );
    }

    @Test
    public void testUnmarshallDateUrl() {
        final String url = "data:,Hello%2C%20World%21";

        this.marshallAndCheck(
            Url.parseData(url),
            JsonNode.string(url)
        );
    }

    @Test
    public void testUnmarshallMailTo() {
        final String url = "mailto:me@example.com";

        this.marshallAndCheck(
            Url.parseMailTo(url),
            JsonNode.string(url)
        );
    }

    @Test
    public void testUnmarshallRelativeUrl() {
        final String url = "/path?a=1";

        this.marshallAndCheck(
            Url.parseRelative(url),
            JsonNode.string(url)
        );
    }

    @Override
    public JsonNodeMarshallerBasicTypedUrl createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedUrl.instance();
    }

    @Override
    public Url createJsonNodeMarshallingValue() {
        return Url.parse("https://@example.com?a=1");
    }

    @Override
    public Class<Url> jsonNodeMarshallingValueType() {
        return Url.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string(
            this.createJsonNodeMarshallingValue()
                .text()
        );
    }

    @Override
    Url jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "url";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedUrl> type() {
        return JsonNodeMarshallerBasicTypedUrl.class;
    }
}
