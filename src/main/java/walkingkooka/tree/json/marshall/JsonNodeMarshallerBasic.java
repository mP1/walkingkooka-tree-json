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

/**
 * A marshaller that converts values to {@link JsonNode} and back.
 */
abstract class JsonNodeMarshallerBasic<T> implements JsonNodeMarshaller<T, JsonNodeMarshallContext>,
    JsonNodeUnmarshaller<T, JsonNodeUnmarshallContext> {

    /**
     * All factory registrations for all {@link JsonNodeMarshallerBasic marshaller}.
     */
    // @VisibleForTesting
    final static Map<String, JsonNodeMarshallerBasic<?>> TYPENAME_TO_MARSHALLER = Maps.sorted();

    /**
     * Returns the marshaller for the given {@link Object value}.
     */
    static <T> JsonNodeMarshallerBasic<T> marshaller(final T value) {
        String name = classToString(value.getClass());

        // try and find by class name, then try again if list/set/map.
        JsonNodeMarshallerBasic<?> marshaller = TYPENAME_TO_MARSHALLER.get(name);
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
    static <T> JsonNodeMarshallerBasic<T> marshaller(final Class<T> type) {
        final String name = classToString(type);

        final JsonNodeMarshallerBasic<?> marshaller = TYPENAME_TO_MARSHALLER.get(name);
        if (null == marshaller) {
            throw notFound(name);
        }
        return Cast.to(marshaller);
    }

    static UnsupportedTypeJsonNodeException notFound(final String name) {
        return UnsupportedTypeJsonNodeException.withName(
            name,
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
            JsonNodeMarshallerBasicBoolean.instance(),
            JsonNodeMarshallerBasicDouble.instance(),
            JsonNodeMarshallerBasicNumber.instance(),
            JsonNodeMarshallerBasicString.instance(),
            JsonNodeMarshallerBasicTypedAbsoluteUrl.instance(),
            JsonNodeMarshallerBasicTypedAuditInfo.instance(),
            JsonNodeMarshallerBasicTypedBooleanList.instance(),
            JsonNodeMarshallerBasicTypedBigDecimal.instance(),
            JsonNodeMarshallerBasicTypedBigInteger.instance(),
            JsonNodeMarshallerBasicTypedBinary.instance(),
            JsonNodeMarshallerBasicTypedCharacter.instance(),
            JsonNodeMarshallerBasicTypedCharset.instance(),
            JsonNodeMarshallerBasicTypedClass.instance(),
            JsonNodeMarshallerBasicTypedCollectionCollection.instance(),
            JsonNodeMarshallerBasicTypedCollectionList.instance(),
            JsonNodeMarshallerBasicTypedCollectionSet.instance(),
            JsonNodeMarshallerBasicTypedCsvStringList.instance(),
            JsonNodeMarshallerBasicTypedCurrency.instance(),
            JsonNodeMarshallerBasicTypedCurrencyCode.instance(),
            JsonNodeMarshallerBasicTypedCurrencyCodeSet.instance(),
            JsonNodeMarshallerBasicTypedCurrencyExchange.instance(),
            JsonNodeMarshallerBasicTypedCurrencyExchangeSet.instance(),
            JsonNodeMarshallerBasicTypedCurrencyList.instance(),
            JsonNodeMarshallerBasicTypedCurrencyValue.instance(),
            JsonNodeMarshallerBasicTypedDateTimeSymbols.instance(),
            JsonNodeMarshallerBasicTypedDateTimeSymbolsList.instance(),
            JsonNodeMarshallerBasicTypedDataUrl.instance(),
            JsonNodeMarshallerBasicTypedDecimalNumberSymbols.instance(),
            JsonNodeMarshallerBasicTypedDecimalNumberSymbolsList.instance(),
            JsonNodeMarshallerBasicTypedEmailAddress.instance(),
            JsonNodeMarshallerBasicTypedEnvironment.instance(),
            JsonNodeMarshallerBasicTypedEnvironmentValueName.instance(),
            JsonNodeMarshallerBasicTypedEnvironmentValueNameSet.instance(),
            JsonNodeMarshallerBasicTypedETagList.instance(),
            JsonNodeMarshallerBasicTypedExpression.value(),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::add, AddExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::and, AndExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::divide, DivideExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::equalsExpression, EqualsExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::greaterThan, GreaterThanExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::greaterThanEquals, GreaterThanEqualsExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::lessThan, LessThanExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::lessThanEquals, LessThanEqualsExpression.class),
            JsonNodeMarshallerBasicTypedExpression.list(),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::modulo, ModuloExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::multiply, MultiplyExpression.class),
            JsonNodeMarshallerBasicTypedExpression.unary(Expression::negative, NegativeExpression.class),
            JsonNodeMarshallerBasicTypedExpression.unary(Expression::not, NotExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::notEquals, NotEqualsExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::or, OrExpression.class),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::power, PowerExpression.class),
            JsonNodeMarshallerBasicTypedExpression.reference(),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::subtract, SubtractExpression.class),
//                JsonNodeMarshallerBasicTypedExpression.value(),
            JsonNodeMarshallerBasicTypedExpression.binary(Expression::xor, XorExpression.class),
            JsonNodeMarshallerBasicTypedExpression.lambdaFunction(),
            JsonNodeMarshallerBasicTypedExpression.namedFunction(),
            JsonNodeMarshallerBasicTypedExpression.call(), // must be after namedFunction
            JsonNodeMarshallerBasicTypedExpressionNumber.instance(),
            JsonNodeMarshallerBasicTypedExpressionNumberKind.instance(),
            JsonNodeMarshallerBasicTypedExpressionFunctionName.instance(), // ExpressionFunctionName
            JsonNodeMarshallerBasicTypedExpressionFunctionParameter.instance(), // ExpressionFunctionParameter
            JsonNodeMarshallerBasicTypedExpressionFunctionParameterName.instance(), // ExpressionFunctionParameterName
            JsonNodeMarshallerBasicTypedHttpRequest.instance(),
            JsonNodeMarshallerBasicTypedHttpResponse.instance(),
            JsonNodeMarshallerBasicTypedIndentation.instance(),
            JsonMarshallerBasicTypedJsonNodeNode.instance(),
            JsonMarshallerBasicTypedJsonNodePropertyName.instance(),
            JsonNodeMarshallerBasicTypedLink.instance(),
            JsonNodeMarshallerBasicTypedLineEnding.instance(),
            JsonNodeMarshallerBasicTypedLocalDate.instance(),
            JsonNodeMarshallerBasicTypedLocalDateList.instance(),
            JsonNodeMarshallerBasicTypedLocalDateTime.instance(),
            JsonNodeMarshallerBasicTypedLocalDateTimeList.instance(),
            JsonNodeMarshallerBasicTypedLocale.instance(),
            JsonNodeMarshallerBasicTypedLocaleLanguageTag.instance(),
            JsonNodeMarshallerBasicTypedLocaleLanguageTagSet.instance(),
            JsonNodeMarshallerBasicTypedLocaleList.instance(),
            JsonNodeMarshallerBasicTypedLocalTime.instance(),
            JsonNodeMarshallerBasicTypedLocalTimeList.instance(),
            JsonNodeMarshallerBasicTypedLoggingLevel.instance(),
            JsonNodeMarshallerBasicTypedMailToUrl.instance(),
            JsonNodeMarshallerBasicTypedMap.instance(),
            JsonNodeMarshallerBasicTypedMathContext.instance(),
            JsonNodeMarshallerBasicTypedMediaType.instance(),
            JsonNodeMarshallerBasicTypedMultiLineText.instance(),
            JsonNodeMarshallerBasicTypedNodeSelector.instance(),
            JsonNodeMarshallerBasicTypedNumberByte.instance(),
            JsonNodeMarshallerBasicTypedNumberShort.instance(),
            JsonNodeMarshallerBasicTypedNumberInteger.instance(),
            JsonNodeMarshallerBasicTypedNumberList.instance(),
            JsonNodeMarshallerBasicTypedNumberLong.instance(),
            JsonNodeMarshallerBasicTypedNumberFloat.instance(),
            JsonNodeMarshallerBasicTypedOptional.instance(),
            JsonNodeMarshallerBasicTypedPipeStringList.instance(),
            JsonNodeMarshallerBasicTypedProperties.instance(),
            JsonNodeMarshallerBasicTypedRange.instance(),
            JsonNodeMarshallerBasicTypedRelativeUrl.instance(),
            JsonNodeMarshallerBasicTypedRoundingMode.instance(),
            JsonNodeMarshallerBasicTypedSemiColonStringList.instance(),
            JsonNodeMarshallerBasicTypedStringList.instance(),
            JsonNodeMarshallerBasicTypedStringName.instance(),
            JsonNodeMarshallerBasicTypedTsvStringList.instance(),
            JsonNodeMarshallerBasicTypedUrl.instance(),
            JsonNodeMarshallerBasicTypedZoneOffset.instance()
        ).forEach(JsonNodeMarshallerBasic::register);
    }

    /**
     * Registers the {@link JsonNodeMarshallerBasic} for the given types.
     */
    @SafeVarargs
    static synchronized <T> Runnable register(final String typeName,
                                              final JsonNodeUnmarshaller<T, JsonNodeUnmarshallContext> unmarshaller,
                                              final JsonNodeMarshaller<T, JsonNodeMarshallContext> marshaller,
                                              final Class<T> type,
                                              final Class<? extends T>... types) {
        return JsonNodeMarshallerBasicTypedGeneric.with(
            typeName,
            unmarshaller,
            marshaller,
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
        ).map(JsonNodeMarshallerBasic::type);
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
    JsonNodeMarshallerBasic() {
        super();
    }

    // register........................................................................................................

    /**
     * Registers this {@link JsonNodeMarshallerBasic}.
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
     * Registers a {@link JsonNodeMarshallerBasic} for a {@link String type name}.
     * If the name is already registered an {@link IllegalArgumentException} will be thrown.
     */
    final synchronized void registerWithTypeName(final String typeName) {
        final JsonNodeMarshallerBasic<?> previous = TYPENAME_TO_MARSHALLER.get(typeName);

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
    @Override
    public final T unmarshall(final JsonNode node,
                              final JsonNodeUnmarshallContext context) {
        Objects.requireNonNull(node, "node");
        Objects.requireNonNull(context, "context");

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
    @Override
    public final JsonNode marshall(final T value,
                                   final JsonNodeMarshallContext context) {
        Objects.requireNonNull(context, "context");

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
