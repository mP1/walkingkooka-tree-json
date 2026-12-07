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
import walkingkooka.collect.list.Lists;
import walkingkooka.tree.expression.function.ExpressionFunctionParameter;
import walkingkooka.tree.expression.function.ExpressionFunctionParameterCardinality;
import walkingkooka.tree.expression.function.ExpressionFunctionParameterKind;
import walkingkooka.tree.expression.function.ExpressionFunctionParameterName;
import walkingkooka.tree.json.JsonNode;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class JsonNodeMarshallerBasicTypedExpressionFunctionParameterTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedExpressionFunctionParameter, ExpressionFunctionParameter<?>> {

    private final static ExpressionFunctionParameterName NAME = ExpressionFunctionParameterName.with("parameter123");

    private final static Class<List<String>> TYPE = Cast.to(List.class);

    private final static ExpressionFunctionParameterCardinality CARDINALITY = ExpressionFunctionParameterCardinality.REQUIRED;

    private final static Optional<List<String>> DEFAULT_VALUE = Optional.of(
        Lists.of(
            "Hello1",
            "Hello2"
        )
    );

    private final static Set<ExpressionFunctionParameterKind> KINDS = ExpressionFunctionParameterKind.CONVERT_EVALUATE;

    @Test
    @Override
    public void testUnmarshallJsonNullNode() {
        this.unmarshallFailed(
            JsonNode.nullNode(),
            java.lang.NullPointerException.class
        );
    }

    @Override
    public JsonNodeMarshallerBasicTypedExpressionFunctionParameter createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedExpressionFunctionParameter.instance();
    }

    @Override
    public ExpressionFunctionParameter<?> createJsonNodeMarshallingValue() {
        return ExpressionFunctionParameter.with(
            NAME,
            TYPE,
            CARDINALITY,
            DEFAULT_VALUE,
            KINDS
        );
    }

    @Override
    public Class<ExpressionFunctionParameter<?>> jsonNodeMarshallingValueType() {
        return Cast.to(ExpressionFunctionParameter.class);
    }

    @Override
    JsonNode node() {
        return JsonNode.object()
            .set(JsonNodeMarshallerBasicTypedExpressionFunctionParameter.NAME_PROPERTY, JsonNode.string(NAME.value()))
            .set(JsonNodeMarshallerBasicTypedExpressionFunctionParameter.TYPE_PROPERTY, JsonNode.string("java.util.List"))
            .set(JsonNodeMarshallerBasicTypedExpressionFunctionParameter.CARDINALITY_PROPERTY, JsonNode.string("REQUIRED"))
            .set(
                JsonNodeMarshallerBasicTypedExpressionFunctionParameter.DEFAULT_VALUE_PROPERTY,
                JSON_NODE_MARSHALL_CONTEXT
                    .marshallOptionalWithType(DEFAULT_VALUE)
            ).set(JsonNodeMarshallerBasicTypedExpressionFunctionParameter.KINDS_PROPERTY, JsonNode.string("CONVERT,EVALUATE"));
    }

    @Override
    ExpressionFunctionParameter<?> jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "expression-function-parameter";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedExpressionFunctionParameter> type() {
        return JsonNodeMarshallerBasicTypedExpressionFunctionParameter.class;
    }
}
