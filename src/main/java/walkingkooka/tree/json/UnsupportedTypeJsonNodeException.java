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

import java.util.Objects;

/**
 * Used to report failed attempts to convert an object to a {@link JsonNode}.
 */
public class UnsupportedTypeJsonNodeException extends JsonNodeException {

    private static final long serialVersionUID = 1L;

    protected UnsupportedTypeJsonNodeException() {
        super();
        this.name = null;
    }

    public UnsupportedTypeJsonNodeException(final String message) {
        super(message);
        this.name = null;
    }

    public UnsupportedTypeJsonNodeException(final String message, final Throwable cause) {
        super(message, cause);
        this.name = null;
    }

    public static UnsupportedTypeJsonNodeException withName(final String name,
                                                            final String message) {
        return new UnsupportedTypeJsonNodeException(name, message);
    }

    private UnsupportedTypeJsonNodeException(final String name,
                                             final String message) {
        super(message);
        this.name = Objects.requireNonNull(name, "name");
    }

    /**
     * Returns the unsupported type name, or null if only a message was supplied.
     */
    public String name() {
        return this.name;
    }

    private final String name;
}
