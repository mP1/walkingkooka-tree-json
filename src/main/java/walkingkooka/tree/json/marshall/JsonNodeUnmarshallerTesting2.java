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
import walkingkooka.tree.json.JsonNodeException;

import static org.junit.jupiter.api.Assertions.assertThrows;

public interface JsonNodeUnmarshallerTesting2<M extends JsonNodeUnmarshaller<V, C>, V, C extends JsonNodeUnmarshallContext> extends JsonNodeUnmarshallerTesting {

    @Test
    default void testUnmarshallWithNullJsonNodeFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createJsonNodeUnmarshaller()
                .unmarshall(
                    null,
                    this.createContext()
                )
        );
    }

    @Test
    default void testUnmarshallWithNullContextFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createJsonNodeUnmarshaller()
                .unmarshall(
                    JsonNode.nullNode(),
                    null
                )
        );
    }

    default V unmarshall(final JsonNode jsonNode) {
        return this.unmarshall(
                jsonNode,
                this.createContext()
            );
    }

    default V unmarshall(final JsonNode node,
                         final C context) {
        return this.createJsonNodeUnmarshaller()
            .unmarshall(
                node,
                context
            );
    }

    default void unmarshallAndCheck(final String from,
                                    final Object value) {
        this.unmarshallAndCheck(
            JsonNode.parse(from),
            value
        );
    }

    default void unmarshallAndCheck(final JsonNode from,
                                    final Object value) {
        this.checkEquals(
            value,
            this.unmarshall(from),
            () -> "unmarshall failed " + from
        );
    }

    default void unmarshallFails(final String from) {
        this.unmarshallFails(
            JsonNode.parse(from)
        );
    }

    default void unmarshallFails(final String from,
                                 final Class<?> type) {
        this.unmarshallFails(
            from,
            type,
            this.createContext()
        );
    }

    default void unmarshallFails(final String from,
                                 final Class<?> type,
                                 final JsonNodeUnmarshallContext context) {
        this.unmarshallFails(
            JsonNode.parse(from),
            type,
            context
        );
    }

    default void unmarshallFails(final JsonNode from) {
        this.unmarshallFails(
            from,
            this.jsonNodeMarshallingValueType()
        );
    }

    default void unmarshallFails(final JsonNode from,
                                 final Class<?> type) {
        this.unmarshallFails(
            from,
            type,
            this.createContext()
        );
    }

    default void unmarshallFails(final JsonNode from,
                                 final Class<?> type,
                                 final JsonNodeUnmarshallContext context) {
        assertThrows(
            JsonNodeException.class,
            () -> context.unmarshall(
                from,
                type
            )
        );
    }

    M createJsonNodeUnmarshaller();

    V createJsonNodeMarshallingValue();

    Class<V> jsonNodeMarshallingValueType();

    C createContext();
}
