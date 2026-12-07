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
import walkingkooka.InvalidCharacterException;
import walkingkooka.text.CaseSensitivity;
import walkingkooka.tree.expression.ExpressionFunctionName;
import walkingkooka.tree.json.JsonNode;

import static org.junit.jupiter.api.Assertions.assertThrows;

public final class JsonNodeMarshallerBasicTypedExpressionFunctionNameTest extends JsonNodeMarshallerBasicTypedTestCase<JsonNodeMarshallerBasicTypedExpressionFunctionName, ExpressionFunctionName> {

    @Test
    public void testExpressionFunctionNameWithAtSignPrefixFails() {
        final InvalidCharacterException thrown = assertThrows(
            InvalidCharacterException.class,
            () -> ExpressionFunctionName.with("@Hello")
        );

        this.checkEquals(
            0,
            thrown.position()
        );
    }

    @Test
    public void testUnmarshallBooleanFails() {
        this.unmarshallFailed(
            JsonNode.booleanNode(true),
            ClassCastException.class
        );
    }

    @Test
    public void testUnmarshallNumberFails() {
        this.unmarshallFailed(
            JsonNode.number(1.5),
            ClassCastException.class
        );
    }

    @Test
    public void testUnmarshallObjectFails() {
        this.unmarshallFailed(
            JsonNode.object(),
            ClassCastException.class
        );
    }

    @Test
    public void testUnmarshallArrayFails() {
        this.unmarshallFailed(
            JsonNode.array(),
            ClassCastException.class
        );
    }

    @Test
    public void testUnmarshallStringEmptyFails() {
        this.unmarshallFailed(
            JsonNode.string(""),
            IllegalArgumentException.class
        );
    }

    @Test
    public void testUnmarshallStringWithCaseInsensitiveName() {
        this.unmarshallAndCheck(
            JsonNode.string("@Hello"),
            ExpressionFunctionName.with("Hello")
                .setCaseSensitivity(CaseSensitivity.INSENSITIVE)
        );
    }

    @Override
    public JsonNodeMarshallerBasicTypedExpressionFunctionName createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedExpressionFunctionName.instance();
    }

    @Override
    public ExpressionFunctionName createJsonNodeMarshallingValue() {
        return ExpressionFunctionName.with("Test123");
    }

    @Override
    public Class<ExpressionFunctionName> jsonNodeMarshallingValueType() {
        return ExpressionFunctionName.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string(
            this.createJsonNodeMarshallingValue()
                .value()
        );
    }

    @Override
    ExpressionFunctionName jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "expression-function-name";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedExpressionFunctionName> type() {
        return JsonNodeMarshallerBasicTypedExpressionFunctionName.class;
    }
}
