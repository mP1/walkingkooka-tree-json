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

import walkingkooka.Cast;
import walkingkooka.environment.EnvironmentValueName;
import walkingkooka.tree.json.JsonNode;

import java.util.Locale;

public final class JsonNodeMarshallerBasicTypedEnvironmentValueNameTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedEnvironmentValueName, EnvironmentValueName<?>> {

    @Override
    public JsonNodeMarshallerBasicTypedEnvironmentValueName createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedEnvironmentValueName.instance();
    }

    @Override
    public EnvironmentValueName<?> createJsonNodeMarshallingValue() {
        return EnvironmentValueName.LOCALE;
    }

    @Override
    public Class<EnvironmentValueName<?>> jsonNodeMarshallingValueType() {
        return Cast.to(EnvironmentValueName.class);
    }

    @Override
    JsonNode node() {
        return JsonNode.object()
            .set(
                JsonNodeMarshallerBasicTypedEnvironmentValueName.NAME_PROPERTY,
                "locale"
            ).set(
                JsonNodeMarshallerBasicTypedEnvironmentValueName.TYPE_PROPERTY,
                Locale.class.getName()
            );
    }

    @Override
    EnvironmentValueName<?> jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "environment-value-name";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedEnvironmentValueName> type() {
        return JsonNodeMarshallerBasicTypedEnvironmentValueName.class;
    }
}
