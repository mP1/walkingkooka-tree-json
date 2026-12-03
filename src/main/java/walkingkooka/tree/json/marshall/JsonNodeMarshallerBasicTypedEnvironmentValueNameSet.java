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

import walkingkooka.environment.EnvironmentValueNameSet;
import walkingkooka.tree.json.JsonNode;

/**
 * A {@link JsonNodeMarshallerBasic} that handles {@link EnvironmentValueNameSet}.
 * Note the {@link walkingkooka.environment.EnvironmentValueName} are marshalled but not the types of each, instead they
 * will be unmarshalled with {@link Object}.
 */
final class JsonNodeMarshallerBasicTypedEnvironmentValueNameSet extends JsonNodeMarshallerBasicTyped<EnvironmentValueNameSet> {

    static JsonNodeMarshallerBasicTypedEnvironmentValueNameSet instance() {
        return new JsonNodeMarshallerBasicTypedEnvironmentValueNameSet();
    }

    private JsonNodeMarshallerBasicTypedEnvironmentValueNameSet() {
        super();
    }

    @Override
    void register() {
        this.registerTypeNameAndType();
    }

    @Override
    Class<EnvironmentValueNameSet> type() {
        return EnvironmentValueNameSet.class;
    }

    @Override
    String typeName() {
        return JsonNodeContext.computeTypeName(EnvironmentValueNameSet.class);
    }

    @Override
    EnvironmentValueNameSet unmarshallNull(final JsonNodeUnmarshallContext context) {
        return null;
    }

    @Override
    EnvironmentValueNameSet unmarshallNonNull(final JsonNode node,
                                              final JsonNodeUnmarshallContext context) {
        return EnvironmentValueNameSet.parse(
            node.stringOrFail()
        );
    }

    @Override
    JsonNode marshallNonNull(final EnvironmentValueNameSet set,
                             final JsonNodeMarshallContext context) {
        return JsonNode.string(
            set.text()
        );
    }
}
