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

import static org.junit.jupiter.api.Assertions.assertThrows;

public interface JsonNodeMarshallerTesting2<M extends JsonNodeMarshaller<V, C>, V, C extends JsonNodeMarshallContext>
    extends JsonNodeMarshallerTesting {

    @Test
    default void testMarshallWithNullContextFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createJsonNodeMarshaller()
                .marshall(
                    this.createJsonNodeMarshallingValue(),
                    null
                )
        );
    }

    default void marshallAndCheck(final V value,
                                  final String expected) {
        this.marshallAndCheck(
            value,
            JsonNode.parse(expected)
        );
    }

    default void marshallAndCheck(final V value,
                                  final JsonNode node) {
        this.marshallAndCheck(
            this.createJsonNodeMarshaller(),
            value,
            node
        );
    }

    default void marshallAndCheck(final M marshaller,
                                  final V value,
                                  final String expected) {
        this.marshallAndCheck(
            marshaller,
            value,
            JsonNode.parse(expected)
        );
    }

    default void marshallAndCheck(final M marshaller,
                                  final V value,
                                  final JsonNode node) {
        this.checkEquals(
            node,
            marshaller.marshall(
                value,
                this.createContext()
            ),
            () -> "marshall failed " + node
        );
    }

    M createJsonNodeMarshaller();

    V createJsonNodeMarshallingValue();

    Class<V> jsonNodeMarshallingValueType();

    C createContext();
}
