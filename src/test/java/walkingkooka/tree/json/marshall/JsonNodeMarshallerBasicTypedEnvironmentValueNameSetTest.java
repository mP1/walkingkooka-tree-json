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

import walkingkooka.environment.EnvironmentValueName;
import walkingkooka.environment.EnvironmentValueNameSet;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedEnvironmentValueNameSetTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedEnvironmentValueNameSet, EnvironmentValueNameSet> {

    @Override
    public JsonNodeMarshallerBasicTypedEnvironmentValueNameSet createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedEnvironmentValueNameSet.instance();
    }

    @Override
    public EnvironmentValueNameSet createJsonNodeMarshallingValue() {
        return EnvironmentValueNameSet.EMPTY.concat(
            EnvironmentValueName.LINE_ENDING
        ).concat(
            EnvironmentValueName.LOCALE
        ).concat(
            EnvironmentValueName.USER
        );
    }

    @Override
    public Class<EnvironmentValueNameSet> jsonNodeMarshallingValueType() {
        return EnvironmentValueNameSet.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string("lineEnding,locale,user");
    }

    @Override
    EnvironmentValueNameSet jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "environment-value-name-set";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedEnvironmentValueNameSet> type() {
        return JsonNodeMarshallerBasicTypedEnvironmentValueNameSet.class;
    }
}
