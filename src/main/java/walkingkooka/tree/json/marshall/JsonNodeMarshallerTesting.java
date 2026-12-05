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

import walkingkooka.tree.json.JsonNode;

public interface JsonNodeMarshallerTesting extends JsonNodeMarshallUnmarshallContextTesting {

    default <T, C extends JsonNodeMarshallContext> void marshallAndCheck(final JsonNodeMarshaller<T, C> marshaller,
                                                                         final T value,
                                                                         final C context,
                                                                         final String expected) {
        this.marshallAndCheck(
            marshaller,
            value,
            context,
            JsonNode.parse(expected)
        );
    }

    default <T, C extends JsonNodeMarshallContext> void marshallAndCheck(final JsonNodeMarshaller<T, C> marshaller,
                                                                         final T value,
                                                                         final C context,
                                                                         final JsonNode expected) {
        this.checkEquals(
            expected,
            marshaller.marshall(
                value,
                context
            ),
            () -> String.valueOf(value)
        );
    }
}
