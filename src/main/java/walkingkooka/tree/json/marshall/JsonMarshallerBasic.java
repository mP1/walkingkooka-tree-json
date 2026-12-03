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
import walkingkooka.collect.list.Lists;
import walkingkooka.collect.map.Maps;
import walkingkooka.text.CharSequences;
import walkingkooka.tree.expression.AddExpression;
import walkingkooka.tree.expression.AndExpression;
import walkingkooka.tree.expression.DivideExpression;
import walkingkooka.tree.expression.EqualsExpression;
import walkingkooka.tree.expression.Expression;
import walkingkooka.tree.expression.GreaterThanEqualsExpression;
import walkingkooka.tree.expression.GreaterThanExpression;
import walkingkooka.tree.expression.LessThanEqualsExpression;
import walkingkooka.tree.expression.LessThanExpression;
import walkingkooka.tree.expression.ModuloExpression;
import walkingkooka.tree.expression.MultiplyExpression;
import walkingkooka.tree.expression.NegativeExpression;
import walkingkooka.tree.expression.NotEqualsExpression;
import walkingkooka.tree.expression.NotExpression;
import walkingkooka.tree.expression.OrExpression;
import walkingkooka.tree.expression.PowerExpression;
import walkingkooka.tree.expression.SubtractExpression;
import walkingkooka.tree.expression.XorExpression;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonNodeException;
import walkingkooka.tree.json.JsonString;
import walkingkooka.tree.json.UnsupportedTypeJsonNodeException;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiFunction;

/**
 * A marshaller that converts values to {@link JsonNode} and back.
 */
abstract class JsonMarshallerBasic<T> {

    /**
     * All factory registrations for all {@link JsonMarshallerBasic marshaller}.
     */
    // @VisibleForTesting
    final static Map<String, JsonMarshallerBasic<?>> TYPENAME_TO_MARSHALLER = Maps.sorted();

    /**
     * Returns the marshaller for the given {@link Object value}.
     */
    static <T> JsonMarshallerBasic<T> marshaller(final T value) {
        String name = classToString(value.getClass());

        // try and find by class name, then try again if list/set/map.
        JsonMarshallerBasic<?> marshaller = TYPENAME_TO_MARSHALLER.get(name);
        if (null == marshaller) {
            final String listSetMapName = value instanceof List ?
                "list" :
                value instanceof Set ?
                    "set" :
                    value instanceof Map ?
                        "map" :
                        null;
            if (null != listSetMapName) {
                marshaller = TYPENAME_TO_MARSHALLER.get(listSetMapName);
            }
        }

        if (null == marshaller) {
            throw notFound(name);
        }

        return Cast.to(marshaller);
    }

    /**
     * Returns the marshaller for the given {@link Class}.
     */
    static <T> JsonMarshallerBasic<T> marshaller(final Class<T> type) {
        final String name = classToString(type);

        final JsonMarshallerBasic<?> marshaller = TYPENAME_TO_MARSHALLER.get(name);
        if (null == marshaller) {
            throw notFound(name);
        }
        return Cast.to(marshaller);
    }

    static UnsupportedTypeJsonNodeException notFound(final String name) {
        return new UnsupportedTypeJsonNodeException(
            "Missing json unmarshaller for type " + CharSequences.quote(name)
        );
    }

    // register.........................................................................................................

    /*
     * To avoid race conditions register {@link JsonNode} here, all instance methods create the singleton
     * rather than referencing private static which would be null at this time because their super class
     * this is now running.
     */
    static {
        Lists.of(
            JsonMarshallerBasicBoolean.instance(),
            JsonMarshallerBasicDouble.instance(),
            JsonMarshallerBasicNumber.instance(),
            JsonMarshallerBasicString.instance(),
            JsonMarshallerBasicTypedAbsoluteUrl.instance(),
            JsonMarshallerBasicTypedAuditInfo.instance(),
            JsonMarshallerBasicTypedBooleanList.instance(),
            JsonMarshallerBasicTypedBigDecimal.instance(),
            JsonMarshallerBasicTypedBigInteger.instance(),
            JsonMarshallerBasicTypedBinary.instance(),
            JsonMarshallerBasicTypedCharacter.instance(),
            JsonMarshallerBasicTypedCharset.instance(),
            JsonMarshallerBasicTypedClass.instance(),
            JsonMarshallerBasicTypedCollectionCollection.instance(),
            JsonMarshallerBasicTypedCollectionList.instance(),
            JsonMarshallerBasicTypedCollectionSet.instance(),
            JsonMarshallerBasicTypedCsvStringList.instance(),
            JsonMarshallerBasicTypedCurrency.instance(),
            JsonMarshallerBasicTypedCurrencyCode.instance(),
            JsonMarshallerBasicTypedCurrencyCodeSet.instance(),
            JsonMarshallerBasicTypedCurrencyExchange.instance(),
            JsonMarshallerBasicTypedCurrencyExchangeSet.instance(),
            JsonMarshallerBasicTypedCurrencyList.instance(),
            JsonMarshallerBasicTypedCurrencyValue.instance(),
            JsonMarshallerBasicTypedDateTimeSymbols.instance(),
            JsonMarshallerBasicTypedDateTimeSymbolsList.instance(),
            JsonMarshallerBasicTypedDataUrl.instance(),
            JsonMarshallerBasicTypedDecimalNumberSymbols.instance(),
            JsonMarshallerBasicTypedDecimalNumberSymbolsList.instance(),
            JsonMarshallerBasicTypedEmailAddress.instance(),
            JsonMarshallerBasicTypedEnvironment.instance(),
            JsonMarshallerBasicTypedEnvironmentValueName.instance(),
            JsonMarshallerBasicTypedEnvironmentValueNameSet.instance(),
            JsonMarshallerBasicTypedETagList.instance(),
            JsonMarshallerBasicTypedExpression.value(),
            JsonMarshallerBasicTypedExpression.binary(Expression::add, AddExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::and, AndExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::divide, DivideExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::equalsExpression, EqualsExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::greaterThan, GreaterThanExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::greaterThanEquals, GreaterThanEqualsExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::lessThan, LessThanExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::lessThanEquals, LessThanEqualsExpression.class),
            JsonMarshallerBasicTypedExpression.list(),
            JsonMarshallerBasicTypedExpression.binary(Expression::modulo, ModuloExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::multiply, MultiplyExpression.class),
            JsonMarshallerBasicTypedExpression.unary(Expression::negative, NegativeExpression.class),
            JsonMarshallerBasicTypedExpression.unary(Expression::not, NotExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::notEquals, NotEqualsExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::or, OrExpression.class),
            JsonMarshallerBasicTypedExpression.binary(Expression::power, PowerExpression.class),
            JsonMarshallerBasicTypedExpression.reference(),
            JsonMarshallerBasicTypedExpression.binary(Expression::subtract, SubtractExpression.class),
//                JsonMarshallerBasicTypedExpression.value(),
            JsonMarshallerBasicTypedExpression.binary(Expression::xor, XorExpression.class),
            JsonMarshallerBasicTypedExpression.lambdaFunction(),
            JsonMarshallerBasicTypedExpression.namedFunction(),
            JsonMarshallerBasicTypedExpression.call(), // must be after namedFunction
            JsonMarshallerBasicTypedExpressionNumber.instance(),
            JsonMarshallerBasicTypedExpressionNumberKind.instance(),
            JsonMarshallerBasicTypedExpressionFunctionName.instance(), // ExpressionFunctionName
            JsonMarshallerBasicTypedExpressionFunctionParameter.instance(), // ExpressionFunctionParameter
            JsonMarshallerBasicTypedExpressionFunctionParameterName.instance(), // ExpressionFunctionParameterName
            JsonMarshallerBasicTypedHttpRequest.instance(),
            JsonMarshallerBasicTypedHttpResponse.instance(),
            JsonMarshallerBasicTypedIndentation.instance(),
            JsonMarshallerBasicTypedJsonNode.instance(),
            JsonMarshallerBasicTypedJsonPropertyName.instance(),
            JsonMarshallerBasicTypedLink.instance(),
            JsonMarshallerBasicTypedLineEnding.instance(),
            JsonMarshallerBasicTypedLocalDate.instance(),
            JsonMarshallerBasicTypedLocalDateList.instance(),
            JsonMarshallerBasicTypedLocalDateTime.instance(),
            JsonMarshallerBasicTypedLocalDateTimeList.instance(),
            JsonMarshallerBasicTypedLocale.instance(),
            JsonMarshallerBasicTypedLocaleLanguageTag.instance(),
            JsonMarshallerBasicTypedLocaleLanguageTagSet.instance(),
            JsonMarshallerBasicTypedLocaleList.instance(),
            JsonMarshallerBasicTypedLocalTime.instance(),
            JsonMarshallerBasicTypedLocalTimeList.instance(),
            JsonMarshallerBasicTypedLoggingLevel.instance(),
            JsonMarshallerBasicTypedMailToUrl.instance(),
            JsonMarshallerBasicTypedMap.instance(),
            JsonMarshallerBasicTypedMathContext.instance(),
            JsonMarshallerBasicTypedMediaType.instance(),
            JsonMarshallerBasicTypedMultiLineText.instance(),
            JsonMarshallerBasicTypedNodeSelector.instance(),
            JsonMarshallerBasicTypedNumberByte.instance(),
            JsonMarshallerBasicTypedNumberShort.instance(),
            JsonMarshallerBasicTypedNumberInteger.instance(),
            JsonMarshallerBasicTypedNumberList.instance(),
            JsonMarshallerBasicTypedNumberLong.instance(),
            JsonMarshallerBasicTypedNumberFloat.instance(),
            JsonMarshallerBasicTypedOptional.instance(),
            JsonMarshallerBasicTypedProperties.instance(),
            JsonMarshallerBasicTypedRange.instance(),
            JsonMarshallerBasicTypedRelativeUrl.instance(),
            JsonMarshallerBasicTypedRoundingMode.instance(),
            JsonMarshallerBasicTypedStringList.instance(),
            JsonMarshallerBasicTypedStringName.instance(),
            JsonMarshallerBasicTypedTsvStringList.instance(),
            JsonMarshallerBasicTypedUrl.instance(),
            JsonMarshallerBasicTypedZoneOffset.instance()
        ).forEach(JsonMarshallerBasic::register);
    }

    /**
     * Registers the {@link JsonMarshallerBasic} for the given types.
     */
    @SafeVarargs
    static synchronized <T> Runnable register(final String typeName,
                                              final BiFunction<JsonNode, JsonNodeUnmarshallContext, T> from,
                                              final BiFunction<T, JsonNodeMarshallContext, JsonNode> to,
                                              final Class<T> type,
                                              final Class<? extends T>... types) {
        return JsonMarshallerBasicTypedGeneric.with(
            typeName,
            from,
            to,
            type,
            types
        ).registerGeneric();
    }

    /**
     * Returns the {@link Class} for the given type name.
     */
    static Optional<Class<?>> registeredType(final JsonString name) {
        Objects.requireNonNull(name, "name");

        return Optional.ofNullable(
            TYPENAME_TO_MARSHALLER.get(
                name.value()
            )
        ).map(JsonMarshallerBasic::type);
    }

    /**
     * Returns the type name identifying the given {@link Class} providing it is registered.
     */
    static Optional<JsonString> typeName(final Class<?> type) {
        Objects.requireNonNull(type, "type");

        return Optional.ofNullable(
            TYPENAME_TO_MARSHALLER.get(
                classToString(type)
            )
        ).map(m -> JsonNode.string(m.toString()));
    }

    static String classToString(final Class<?> type) {
        return type.getName();
    }

    // instance.........................................................................................................

    /**
     * Package private to limit sub classing.
     */
    JsonMarshallerBasic() {
        super();
    }

    // register........................................................................................................

    /**
     * Registers this {@link JsonMarshallerBasic}.
     */
    abstract void register();

    abstract Class<T> type();

    abstract String typeName();

    final void registerTypeNameAndType() {
        registerWithTypeName(this.typeName());
        registerWithTypeName(
            classToString(this.type())
        );
    }

    /**
     * Registers a {@link JsonMarshallerBasic} for a {@link String type name}.
     * If the name is already registered an {@link IllegalArgumentException} will be thrown.
     */
    final synchronized void registerWithTypeName(final String typeName) {
        final JsonMarshallerBasic<?> previous = TYPENAME_TO_MARSHALLER.get(typeName);

        // In GWT some charsets appear to register same "instance" more than once.
        if (null != previous && false == this.equals(previous)) {
            throw new IllegalArgumentException(
                "Type " +
                    CharSequences.quote(typeName) +
                    " already registered to " +
                    previous
            );
        }

        TYPENAME_TO_MARSHALLER.putIfAbsent(typeName, this);
    }

    // unmarshall.....................................................................................................

    /**
     * Returns the value from its {@link JsonNode} representation.
     */
    final T unmarshall(final JsonNode node,
                       final JsonNodeUnmarshallContext context) {
        try {
            return node.isNull() ?
                this.unmarshallNull(context) :
                this.unmarshallNonNull(node, context);
        } catch (final JsonNodeException | java.lang.NullPointerException | UnsupportedOperationException cause) {
            throw cause;
        } catch (final RuntimeException cause) {
            final String message = cause.getMessage();
            throw new JsonNodeUnmarshallException(
                CharSequences.isNullOrEmpty(message) ?
                    "Unmarshall failed" :
                    message,
                node,
                cause
            );
        }
    }

    abstract T unmarshallNull(final JsonNodeUnmarshallContext context);

    abstract T unmarshallNonNull(final JsonNode node,
                                 final JsonNodeUnmarshallContext context);

    // marshall.......................................................................................................

    /**
     * Creates the {@link JsonNode} representation of the given value without any type/value enclosing object.
     */
    final JsonNode marshall(final T value,
                            final JsonNodeMarshallContext context) {
        return null == value ?
            JsonNode.nullNode() :
            this.marshallNonNull(value, context);
    }

    abstract JsonNode marshallNonNull(final T value,
                                      final JsonNodeMarshallContext context);

    /**
     * Creates the {@link JsonNode} with the type representation of the given value.
     */
    final JsonNode marshallWithType(final T value,
                                    final JsonNodeMarshallContext context) {
        return null == value ?
            JsonNode.nullNode() :
            this.marshallWithTypeNonNull(
                value,
                context
            );
    }

    abstract JsonNode marshallWithTypeNonNull(final T value,
                                              final JsonNodeMarshallContext context);

    // toString.........................................................................................................

    @Override
    public final String toString() {
        return this.typeName();
    }
}
