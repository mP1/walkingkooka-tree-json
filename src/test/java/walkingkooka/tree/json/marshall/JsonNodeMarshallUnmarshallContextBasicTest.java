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
import walkingkooka.ToStringTesting;

import static org.junit.jupiter.api.Assertions.assertThrows;

public final class JsonNodeMarshallUnmarshallContextBasicTest implements JsonNodeMarshallUnmarshallContextTesting2<JsonNodeMarshallUnmarshallContextBasic>,
    ToStringTesting {

    @Test
    public void testWithNullJsonNodeMarshallContextFails() {
        assertThrows(
            java.lang.NullPointerException.class,
            () -> JsonNodeMarshallUnmarshallContextBasic.with(
                null,
                JSON_NODE_UNMARSHALL_CONTEXT
            )
        );
    }

    @Test
    public void testWithNullJsonNodeUnmarshallContextFails() {
        assertThrows(
            java.lang.NullPointerException.class,
            () -> JsonNodeMarshallUnmarshallContextBasic.with(
                JSON_NODE_MARSHALL_CONTEXT,
                null
            )
        );
    }

    @Override
    public JsonNodeMarshallUnmarshallContextBasic createContext() {
        return JsonNodeMarshallUnmarshallContextBasic.with(
            JSON_NODE_MARSHALL_CONTEXT,
            JSON_NODE_UNMARSHALL_CONTEXT
        );
    }

    // ToString.........................................................................................................

    @Test
    public void testToString() {
        this.toStringAndCheck(
            JsonNodeMarshallUnmarshallContextBasic.with(
                JSON_NODE_MARSHALL_CONTEXT,
                JSON_NODE_UNMARSHALL_CONTEXT
            ),
            JSON_NODE_MARSHALL_CONTEXT + " " + JSON_NODE_UNMARSHALL_CONTEXT
        );
    }

    // class............................................................................................................

    @Override
    public Class<JsonNodeMarshallUnmarshallContextBasic> type() {
        return JsonNodeMarshallUnmarshallContextBasic.class;
    }

    @Override
    public void testTypeNaming() {
        throw new UnsupportedOperationException();
    }
}
