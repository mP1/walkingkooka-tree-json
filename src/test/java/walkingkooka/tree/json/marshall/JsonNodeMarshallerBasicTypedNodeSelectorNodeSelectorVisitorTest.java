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
import walkingkooka.naming.StringName;
import walkingkooka.reflect.PackagePrivateClassTesting;
import walkingkooka.tree.TestNode;
import walkingkooka.tree.select.parser.NodeSelectorVisitorTesting;

public final class JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitorTest implements NodeSelectorVisitorTesting<JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor<TestNode, StringName, StringName, Object>, TestNode, StringName, StringName, Object>,
    PackagePrivateClassTesting<JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor<TestNode, StringName, StringName, Object>> {

    @Override
    public void testAllConstructorsVisibility() {
    }

    @Override
    public JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor<TestNode, StringName, StringName, Object> createVisitor() {
        return new JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor<>(null);
    }

    @Override
    public String typeNamePrefix() {
        return JsonNodeMarshallerBasicTypedNodeSelector.class.getSimpleName();
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor<TestNode, StringName, StringName, Object>> type() {
        return Cast.to(JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor.class);
    }
}
