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
import walkingkooka.tree.expression.ExpressionNumber;
import walkingkooka.tree.json.JsonNode;

import java.math.BigDecimal;

public final class JsonNodeMarshallerBasicTypedExpressionNumberTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedExpressionNumber, ExpressionNumber> {

    @Test
    public void testMarshall0() {
        this.marshallAndCheck(
            EXPRESSION_NUMBER_KIND.create(123),
            JsonNode.string("123")
        );
    }

    @Test
    public void testUnmarshallEmptyString() {
        this.unmarshallFailed(JsonNode.string(""), NumberFormatException.class);
    }

    @Test
    public void testMarshallUnmarshallBigDecimalZero() {
        this.roundtripAndCheck(EXPRESSION_NUMBER_KIND.create(BigDecimal.ZERO));
    }

    @Test
    public void testMarshallUnmarshallBigDecimal() {
        this.roundtripAndCheck(EXPRESSION_NUMBER_KIND.create(BigDecimal.ONE));
    }

    @Test
    public void testMarshallUnmarshallDoubleZero() {
        this.roundtripAndCheck(EXPRESSION_NUMBER_KIND.create(0));
    }

    @Test
    public void testMarshallUnmarshallDouble() {
        this.roundtripAndCheck(EXPRESSION_NUMBER_KIND.create(1.5));
    }

    private void roundtripAndCheck(final ExpressionNumber number) {
        final JsonNode json = JSON_NODE_MARSHALL_CONTEXT.marshall(number);
        this.unmarshallAndCheck(json, number);
    }

    @Override
    public JsonNodeMarshallerBasicTypedExpressionNumber createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedExpressionNumber.instance();
    }

    @Override
    public ExpressionNumber createJsonNodeMarshallingValue() {
        return EXPRESSION_NUMBER_KIND.create(123.45);
    }

    @Override
    public Class<ExpressionNumber> jsonNodeMarshallingValueType() {
        return ExpressionNumber.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string(this.createJsonNodeMarshallingValue().toString());
    }

    @Override
    ExpressionNumber jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "expression-number";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedExpressionNumber> type() {
        return JsonNodeMarshallerBasicTypedExpressionNumber.class;
    }
}
