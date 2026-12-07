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
import walkingkooka.tree.expression.Expression;
import walkingkooka.tree.expression.ValueExpression;
import walkingkooka.tree.json.JsonNode;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public final class JsonNodeMarshallerBasicTypedExpressionValueExpressionTest extends JsonNodeMarshallerBasicTypedExpressionTestCase<JsonNodeMarshallerBasicTypedExpressionValueExpression, ValueExpression<?>> {

    @Test
    public void testMarshallUnmarshallBooleanFalse() {
        this.roundTripAndCheck(Boolean.FALSE);
    }

    @Test
    public void testMarshallUnmarshallBooleanTrue() {
        this.roundTripAndCheck(Boolean.TRUE);
    }

    @Test
    public void testMarshallUnmarshallExpressionNumber() {
        this.roundTripAndCheck(
            EXPRESSION_NUMBER_KIND.create(123)
        );
    }

    @Test
    public void testMarshallUnmarshallLocalDate() {
        this.roundTripAndCheck(
            LocalDate.of(1999, 12, 31)
        );
    }

    @Test
    public void testMarshallUnmarshallLocalDateTime() {
        this.roundTripAndCheck(
            LocalDateTime.of(1999, 12, 31, 12, 58, 59)
        );
    }

    @Test
    public void testMarshallUnmarshallLocalTime() {
        this.roundTripAndCheck(
            LocalTime.of(12, 58, 59)
        );
    }

    @Test
    public void testMarshallUnmarshallString() {
        this.roundTripAndCheck("text123");
    }

    private void roundTripAndCheck(final Object value) {
        final ValueExpression<Object> expression = Expression.value(value);
        final JsonNode json = JSON_NODE_MARSHALL_CONTEXT
            .marshall(expression);
        this.unmarshallAndCheck(json, expression);
    }

    @SuppressWarnings("unchecked")
    @Override
    public JsonNodeMarshallerBasicTypedExpressionValueExpression createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedExpressionValueExpression.instance();
    }

    @Override
    public ValueExpression<?> createJsonNodeMarshallingValue() {
        return Expression.value("1234");
    }

    @Override
    public Class<ValueExpression<?>> jsonNodeMarshallingValueType() {
        return Cast.to(ValueExpression.class);
    }

    @Override
    JsonNode node() {
        return JsonNode.string("1234");
    }

    @Override
    String typeName() {
        return "value-expression";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedExpressionValueExpression> type() {
        return JsonNodeMarshallerBasicTypedExpressionValueExpression.class;
    }
}
