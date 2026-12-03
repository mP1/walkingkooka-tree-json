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

import walkingkooka.net.AbsoluteUrl;
import walkingkooka.net.Url;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedAbsoluteUrlTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedAbsoluteUrl, AbsoluteUrl> {

    @Override
    JsonNodeMarshallerBasicTypedAbsoluteUrl marshaller() {
        return JsonNodeMarshallerBasicTypedAbsoluteUrl.instance();
    }

    @Override
    AbsoluteUrl value() {
        return Url.parseAbsolute("https://@example.com?a=1");
    }

    @Override
    JsonNode node() {
        return JsonNode.string(
            this.value()
                .text()
        );
    }

    @Override
    AbsoluteUrl jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "absolute-url";
    }

    @Override
    Class<AbsoluteUrl> marshallerType() {
        return AbsoluteUrl.class;
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedAbsoluteUrl> type() {
        return JsonNodeMarshallerBasicTypedAbsoluteUrl.class;
    }
}
