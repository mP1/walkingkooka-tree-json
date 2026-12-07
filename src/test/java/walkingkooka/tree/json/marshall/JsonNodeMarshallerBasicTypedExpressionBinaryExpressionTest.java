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
import walkingkooka.tree.expression.AddExpression;
import walkingkooka.tree.expression.Expression;
import walkingkooka.tree.json.JsonNode;

public final class JsonNodeMarshallerBasicTypedExpressionBinaryExpressionTest extends JsonNodeMarshallerBasicTypedExpressionTestCase<JsonNodeMarshallerBasicTypedExpressionBinaryExpression<AddExpression>, AddExpression> {

    private final static Expression LEFT = Expression.value(
        EXPRESSION_NUMBER_KIND.create(11)
    );

    private final static Expression RIGHT = Expression.value("b2");

    @Test
    public void testUnmarshallBooleanFails() {
        this.unmarshallFailed(
            JsonNode.booleanNode(true),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallNumberFails() {
        this.unmarshallFailed(
            JsonNode.number(123),
            JsonNodeUnmarshallException.class
        );
    }

    @Test
    public void testUnmarshallStringFails() {
        this.unmarshallFailed(
            JsonNode.string("abc123"),
            JsonNodeUnmarshallException.class
        );
    }

    @Override
    public JsonNodeMarshallerBasicTypedExpressionBinaryExpression<AddExpression> createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedExpressionBinaryExpression.with(Expression::add, AddExpression.class);
    }

    @Override
    public AddExpression createJsonNodeMarshallingValue() {
        return AddExpression.add(
            LEFT,
            RIGHT
        );
    }

    @Override
    public Class<AddExpression> jsonNodeMarshallingValueType() {
        return AddExpression.class;
    }
    
    @Override
    JsonNode node() {
        final JsonNodeMarshallContext context = JSON_NODE_MARSHALL_CONTEXT;

        return JsonNode.array()
            .appendChild(
                context.marshallWithType(LEFT)
            ).appendChild(
                context.marshallWithType(RIGHT)
            );
    }

    @Override
    String typeName() {
        return "add-expression";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedExpressionBinaryExpression<AddExpression>> type() {
        return Cast.to(JsonNodeMarshallerBasicTypedExpressionBinaryExpression.class);
    }
}
