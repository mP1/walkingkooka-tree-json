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
import walkingkooka.tree.expression.DivideExpression;
import walkingkooka.tree.json.JsonNode;

import java.util.List;
import java.util.Map;
import java.util.Set;

public final class JsonNodeMarshallerBasicTypedClassTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedClass, Class<?>> {

    @Test
    @Override
    public void testUnmarshallJsonNullNode() {
        this.unmarshallFailed(
            JsonNode.nullNode(),
            java.lang.NullPointerException.class
        );
    }

    @Test
    public void testUnmarshallString() {
        this.unmarshallClassAndCheck(String.class);
    }

    @Test
    public void testUnmarshallAddExpression() {
        this.unmarshallClassAndCheck(AddExpression.class);
    }

    private void unmarshallClassAndCheck(final Class<?> classs) {
        this.unmarshallAndCheck(
            JsonNode.string(
                JsonNodeMarshallerBasic.classToString(classs)
            ),
            classs
        );
    }

    @Test
    public void testMarshallDivideExpression() {
        this.marshallAndCheck(
            DivideExpression.class,
            JsonNode.string(
                JsonNodeMarshallerBasic.classToString(DivideExpression.class)
            )
        );
    }

    @Test
    public void testMarshallUnmarshallObject() {
        this.marshallUnmarshallAndCheck(Object.class);
    }

    @Override
    @Test
    public void testMarshallUnmarshallList() {
        this.marshallUnmarshallAndCheck(List.class);
    }

    @Test
    public void testMarshallUnmarshallMap2() {
        this.marshallUnmarshallAndCheck(Map.class);
    }

    @Override
    @Test
    public void testMarshallUnmarshallSet() {
        this.marshallUnmarshallAndCheck(Set.class);
    }

    private void marshallUnmarshallAndCheck(final Class<?> classs) {
        final JsonNode json = JSON_NODE_MARSHALL_CONTEXT
            .marshall(classs);
        this.checkEquals(
            classs,
            JSON_NODE_UNMARSHALL_CONTEXT
                .unmarshall(
                    json,
                    Class.class
                )
        );
    }

    @Override
    public JsonNodeMarshallerBasicTypedClass createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedClass.instance();
    }

    @Override
    public Class<?> createJsonNodeMarshallingValue() {
        return String.class;
    }

    @Override
    public Class<Class<?>> jsonNodeMarshallingValueType() {
        return Cast.to(Class.class);
    }

    @Override
    JsonNode node() {
        return JsonNode.string(
            JsonNodeMarshallerBasic.classToString(this.createJsonNodeMarshallingValue())
        );
    }

    @Override
    Class<?> jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "class";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedClass> type() {
        return JsonNodeMarshallerBasicTypedClass.class;
    }
}
