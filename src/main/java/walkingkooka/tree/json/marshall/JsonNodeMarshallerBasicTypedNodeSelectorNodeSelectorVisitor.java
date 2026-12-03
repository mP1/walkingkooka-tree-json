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

import walkingkooka.collect.list.Lists;
import walkingkooka.naming.Name;
import walkingkooka.text.CharSequences;
import walkingkooka.tree.Node;
import walkingkooka.tree.expression.Expression;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonObject;
import walkingkooka.tree.json.JsonString;
import walkingkooka.tree.select.NodeSelector;
import walkingkooka.tree.select.NodeSelectorVisitor;
import walkingkooka.visit.Visiting;

import java.util.List;
import java.util.function.Predicate;

/**
 * A {@link NodeSelectorVisitor} that creates the json representation for any {@link NodeSelector}.
 */
final class JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor<N extends Node<N, NAME, ANAME, AVALUE>,
    NAME extends Name,
    ANAME extends Name,
    AVALUE> extends NodeSelectorVisitor<N, NAME, ANAME, AVALUE> {

    /**
     * Accepts a selector and returns its JSON representation.
     */
    static <N extends Node<N, NAME, ANAME, AVALUE>,
        NAME extends Name,
        ANAME extends Name,
        AVALUE> JsonNode marshall(final NodeSelector<N, NAME, ANAME, AVALUE> selector,
                                  final JsonNodeMarshallContext context) {
        final JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor<N, NAME, ANAME, AVALUE> visitor = new JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor<>(context);
        visitor.accept(selector);
        return visitor.marshall();
    }

    // VisibleForTesting
    JsonNodeMarshallerBasicTypedNodeSelectorNodeSelectorVisitor(final JsonNodeMarshallContext context) {
        super();
        this.context = context;
    }

    @Override
    protected Visiting startVisitCustom(final NodeSelector<N, NAME, ANAME, AVALUE> selector,
                                        final String custom) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.CUSTOM + JsonNodeMarshallerBasicTypedNodeSelector.SEPARATOR + custom);
    }

    @Override
    protected Visiting startVisitAbsolute(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.ABSOLUTE);
    }

    @Override
    protected Visiting startVisitAncestor(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.ANCESTOR);
    }

    @Override
    protected Visiting startVisitAncestorOrSelf(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.ANCESTOR_OR_SELF);
    }

    @Override
    protected Visiting startVisitChildren(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.CHILD);
    }

    @Override
    protected Visiting startVisitDescendant(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.DESCENDANT);
    }

    @Override
    protected Visiting startVisitDescendantOrSelf(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.DESCENDANT_OR_SELF);
    }

    @Override
    protected Visiting startVisitExpression(final NodeSelector<N, NAME, ANAME, AVALUE> selector, final Expression expression) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.EXPRESSION + JsonNodeMarshallerBasicTypedNodeSelector.SEPARATOR + expression);
    }

    @Override
    protected Visiting startVisitFirstChild(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.FIRST_CHILD);
    }

    @Override
    protected Visiting startVisitFollowing(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.FOLLOWING);
    }

    @Override
    protected Visiting startVisitFollowingSibling(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.FOLLOWING_SIBLING);
    }

    @Override
    protected Visiting startVisitLastChild(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.LAST_CHILD);
    }

    @Override
    protected Visiting startVisitNamed(final NodeSelector<N, NAME, ANAME, AVALUE> selector, final NAME name) {
        if (null == this.nameType) {
            final Class<?> type = name.getClass();
            this.nameType = this.context.typeName(type)
                .orElseThrow(() -> new IllegalArgumentException("Name type not registered: " + CharSequences.quote(type.getName())));
        }
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.NAMED + JsonNodeMarshallerBasicTypedNodeSelector.SEPARATOR + name.value());
    }

    private final JsonNodeMarshallContext context;

    @Override
    protected Visiting startVisitParent(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.PARENT);
    }

    @Override
    protected Visiting startVisitPreceding(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.PRECEDING);
    }

    @Override
    protected Visiting startVisitPrecedingSibling(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.PRECEDING_SIBLING);
    }

    @Override
    protected Visiting startVisitPredicate(final NodeSelector<N, NAME, ANAME, AVALUE> selector, Predicate<N> predicate) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.PREDICATE + JsonNodeMarshallerBasicTypedNodeSelector.SEPARATOR + predicate);
    }

    @Override
    protected Visiting startVisitSelf(final NodeSelector<N, NAME, ANAME, AVALUE> selector) {
        return this.addComponent(JsonNodeMarshallerBasicTypedNodeSelector.SELF);
    }

    private JsonNode marshall() {
        final JsonObject object = JsonNode.object()
            .set(JsonNodeMarshallerBasicTypedNodeSelector.COMPONENTS_PROPERTY,
                JsonNode.array()
                    .setChildren(this.components));
        final JsonString nameType = this.nameType;
        return null != nameType ?
            object.set(JsonNodeMarshallerBasicTypedNodeSelector.NAME_TYPE_PROPERTY, nameType) :
            object;
    }

    /**
     * Initially null and upon the first name selector is set.
     */
    private JsonString nameType;

    private Visiting addComponent(final String component) {
        this.components.add(JsonNode.string(component));
        return Visiting.CONTINUE;
    }

    /**
     * Components
     */
    private final List<JsonNode> components = Lists.array();

    @Override
    public String toString() {
        return this.marshall().toString();
    }
}
