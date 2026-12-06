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

import walkingkooka.collect.list.ImmutableList;
import walkingkooka.text.CharSequences;
import walkingkooka.tree.json.JsonNode;

import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.stream.Stream;

/**
 * A {@link JsonNodeMarshallerBasic} that handles non built in mappings, using two
 * {@link BiFunction} one for reading from a {@link JsonNode} and the other to do the inverse.
 */
final class JsonNodeMarshallerBasicTypedGeneric<T> extends JsonNodeMarshallerBasicTyped<T> {

    @SafeVarargs
    static <T> JsonNodeMarshallerBasicTypedGeneric<T> with(final String typeName,
                                                           final JsonNodeUnmarshaller<T, JsonNodeUnmarshallContext> unmarshaller,
                                                           final JsonNodeMarshaller<T, JsonNodeMarshallContext> marshaller,
                                                           final Class<T> type,
                                                           final Class<? extends T>... types) {
        CharSequences.failIfNullOrEmpty(typeName, "typeName");
        Objects.requireNonNull(unmarshaller, "unmarshaller");
        Objects.requireNonNull(marshaller, "marshaller");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(types, "types");

        final List<Class<?>> all = Stream.concat(
                Stream.of(type),
                Stream.of(types)
            ).peek(t -> Objects.requireNonNull(t, "null type"))
            .collect(ImmutableList.collector());

        return new JsonNodeMarshallerBasicTypedGeneric<>(
            typeName,
            unmarshaller,
            marshaller,
            type,
            all
        );
    }

    private JsonNodeMarshallerBasicTypedGeneric(final String typeName,
                                                final JsonNodeUnmarshaller<T, JsonNodeUnmarshallContext> unmarshaller,
                                                final JsonNodeMarshaller<T, JsonNodeMarshallContext> marshaller,
                                                final Class<T> type,
                                                final List<Class<?>> types) {
        super();
        this.typeName = typeName;
        this.unmarshaller = unmarshaller;
        this.marshaller = marshaller;
        this.type = type;
        this.types = types;
    }

    @Override
    void register() {
        throw new UnsupportedOperationException();
    }

    /**
     * Registers this {@link JsonNodeMarshallerBasicTypedGeneric} returning a {@link Runnable} which can be used to remove this mapping.
     */
    synchronized Runnable registerGeneric() {
        this.registerTypeNameAndType();
        this.registerTypes(this.types);

        return JsonNodeMarshallerBasicTypedGenericRunnable.with(this);
    }

    /**
     * Eventually called by {@link JsonNodeMarshallerBasicTypedGenericRunnable#run()}
     */
    void remove() {
        TYPENAME_TO_MARSHALLER.remove(this.typeName());
        TYPENAME_TO_MARSHALLER.remove(this.type().getName());

        this.types.stream()
            .map(Class::getName)
            .forEach(TYPENAME_TO_MARSHALLER::remove);
    }

    private final List<Class<?>> types;

    @Override
    Class<T> type() {
        return this.type;
    }

    private final Class<T> type;

    @Override
    String typeName() {
        return this.typeName;
    }

    private final String typeName;

    @Override
    T unmarshallNull(final JsonNodeUnmarshallContext context) {
        return null;
    }

    @Override
    T unmarshallNonNull(final JsonNode node,
                        final JsonNodeUnmarshallContext context) {
        return this.unmarshaller.unmarshall(
            node,
            context
        );
    }

    private final JsonNodeUnmarshaller<T, JsonNodeUnmarshallContext> unmarshaller;

    @Override
    JsonNode marshallNonNull(final T value,
                             final JsonNodeMarshallContext context) {
        return this.marshaller.marshall(
            value,
            context
        );
    }

    final JsonNodeMarshaller<T, JsonNodeMarshallContext> marshaller;
}
