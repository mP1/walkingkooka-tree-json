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
import walkingkooka.Cast;
import walkingkooka.collect.set.Sets;
import walkingkooka.tree.json.JsonNode;

import java.util.Set;

public final class JsonNodeMarshallerBasicTypedCollectionSetTest extends JsonNodeMarshallerBasicTypedCollectionTestCase<JsonNodeMarshallerBasicTypedCollectionSet, Set<?>> {

    @Test
    public void testUnmarshallBooleanFails() {
        this.unmarshallFailed(
            JsonNode.booleanNode(true),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallNumberFails() {
        this.unmarshallFailed(
            JsonNode.number(123),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallStringFails() {
        this.unmarshallFailed(
            JsonNode.string("abc123"),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallObjectFails() {
        this.unmarshallFailed(
            JsonNode.object(),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallEmptyArray() {
        this.unmarshallAndCheck(
            JsonNode.array(),
            Sets.empty()
        );
    }

    @Test
    public void testMarshallEmptySet() {
        this.marshallWithTypeAndCheck(
            Sets.empty(),
            typeAndValue(
                JsonNode.array()
            )
        );
    }

    @Override
    public JsonNodeMarshallerBasicTypedCollectionSet createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedCollectionSet.instance();
    }

    @Override
    public Set<?> createJsonNodeMarshallingValue() {
        return Sets.of(
            null,
            true,
            123.5,
            "abc123",
            TestJsonNodeValue.with("test-TestJsonNodeValue-a1")
        );
    }

    @Override
    public Class<Set<?>> jsonNodeMarshallingValueType() {
        return Cast.to(Set.class);
    }

    @Override
    JsonNode node() {
        return JsonNode.array()
            .appendNull()
            .append(true)
            .append(123.5)
            .append("abc123")
            .appendChild(
                JSON_NODE_MARSHALL_CONTEXT
                    .marshallWithType(
                        TestJsonNodeValue.with("test-TestJsonNodeValue-a1")
                    )
            );
    }

    @Override
    Set<?> jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "set";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedCollectionSet> type() {
        return JsonNodeMarshallerBasicTypedCollectionSet.class;
    }
}
