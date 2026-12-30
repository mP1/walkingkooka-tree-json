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

package walkingkooka.tree.json;

import org.junit.jupiter.api.Test;
import walkingkooka.reflect.JavaVisibility;
import walkingkooka.reflect.StandardThrowableTesting;

public final class UnsupportedTypeJsonNodeExceptionTest implements StandardThrowableTesting<UnsupportedTypeJsonNodeException> {

    @Override
    public void testWithMessage() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testWithMessageAndCause() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testWithEmptyMessageAndNonNullCauseFails() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testWithMessageAndNullCauseFails() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testWithNullMessageAndCauseExceptionFails() {
        throw new UnsupportedOperationException();
    }

    @Test
    public void testGetMessage() {
        this.getMessageAndCheck(
            new UnsupportedTypeJsonNodeException("Hello123"),
            "Missing JsonNodeMarshaller for type \"Hello123\""
        );
    }

    @Override
    public UnsupportedTypeJsonNodeException createThrowable(final String message) {
        return new UnsupportedTypeJsonNodeException(message);
    }

    @Override
    public UnsupportedTypeJsonNodeException createThrowable(final String message,
                                                            final Throwable cause) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Class<UnsupportedTypeJsonNodeException> type() {
        return UnsupportedTypeJsonNodeException.class;
    }

    @Override
    public JavaVisibility typeVisibility() {
        return JavaVisibility.PUBLIC;
    }
}
