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

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import walkingkooka.Cast;
import walkingkooka.ToStringTesting;
import walkingkooka.reflect.PackagePrivateClassTesting;
import walkingkooka.reflect.ThrowableTesting;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonObject;
import walkingkooka.tree.json.JsonPropertyName;
import walkingkooka.tree.json.UnsupportedTypeJsonNodeException;
import walkingkooka.util.BiFunctionTesting2;

import static org.junit.jupiter.api.Assertions.assertThrows;

public final class JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunctionTest implements BiFunctionTesting2<JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction<TestJsonNodeValue>,
    JsonNode,
    JsonNodeUnmarshallContext,
    TestJsonNodeValue>,
    JsonNodeMarshallUnmarshallContextTesting,
    PackagePrivateClassTesting<JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction<TestJsonNodeValue>>,
    ThrowableTesting,
    ToStringTesting {

    @BeforeAll
    public static void beforeAll() {
        TestJsonNodeValue.register();
    }

    @AfterAll
    public static void afterAll() {
        TestJsonNodeValue.unregister();
    }

    // with.............................................................................................................

    @Test
    public void testWithNullSourceFails() {
        assertThrows(
            java.lang.NullPointerException.class,
            () -> JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction.with(
                this.typeNameProperty(),
                null,
                this.valueType()
            )
        );
    }

    @Test
    public void testWithNullTypeFails() {
        assertThrows(
            java.lang.NullPointerException.class,
            () -> JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction.with(
                this.typeNameProperty(),
                JsonNode.object(),
                null
            )
        );
    }

    @Test
    public void testWith() {
        this.createBiFunction();
    }

    // apply............................................................................................................

    @Test
    public void testApply() {
        final TestJsonNodeValue value = this.value();
        final JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction<TestJsonNodeValue> function = this.createBiFunction();

        this.applyAndCheck(
            function,
            value.marshall(JSON_NODE_MARSHALL_CONTEXT),
            JSON_NODE_UNMARSHALL_CONTEXT,
            value
        );
    }

    @Test
    public void testApplyTwice() {
        final TestJsonNodeValue value1 = this.value();
        final JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction<TestJsonNodeValue> function = this.createBiFunction();
        
        this.applyAndCheck(
            function,
            value1.marshall(JSON_NODE_MARSHALL_CONTEXT),
            JSON_NODE_UNMARSHALL_CONTEXT,
            value1
        );

        final TestJsonNodeValue value2 = TestJsonNodeValue.with("test-JsonNodeMap-b2");
        this.applyAndCheck(
            function,
            value2.marshall(JSON_NODE_MARSHALL_CONTEXT),
            JSON_NODE_UNMARSHALL_CONTEXT,
            value2
        );
    }

    @Test
    public void testApplyTypeMissingFromSource() {
        final JsonNodeUnmarshallException thrown = assertThrows(
            JsonNodeUnmarshallException.class,
            () -> this.createBiFunction(
                JsonNode.object()
            ).apply(
                this.value()
                    .marshall(
                        JSON_NODE_MARSHALL_CONTEXT
                    ),
                JSON_NODE_UNMARSHALL_CONTEXT
            )
        );
        this.getMessageAndCheck(
            thrown,
            "Unknown property \"typeNameProperty1\""
        );
    }

    @Test
    public void testApplyInvalidType() {
        final UnsupportedTypeJsonNodeException thrown = assertThrows(
            UnsupportedTypeJsonNodeException.class,
            () -> JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction.with(
                    this.typeNameProperty(),
                    JsonNode.object()
                        .set(
                            this.typeNameProperty(),
                            JsonNode.string(
                                this.getClass()
                                    .getName()
                            )
                        ),
                    Void.class
                )
                .apply(
                    JsonNode.object(),
                    JSON_NODE_UNMARSHALL_CONTEXT
                )
        );
        this.checkEquals(
            this.getClass().getName(),
            thrown.name()
        );
        this.checkEquals(
            "Missing JsonNodeMarshaller for type \"walkingkooka.tree.json.marshall.JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunctionTest\"",
            thrown.getMessage()
        );
    }

    @Override
    public JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction<TestJsonNodeValue> createBiFunction() {
        return this.createBiFunction(
            this.objectWithType(TestJsonNodeValue.class)
        );
    }

    public JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction<TestJsonNodeValue> createBiFunction(final JsonObject objectWithType) {
        final Class<TestJsonNodeValue> type = this.valueType();

        return JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction.with(
            this.typeNameProperty(),
            objectWithType,
            type
        );
    }

    private JsonPropertyName typeNameProperty() {
        return JsonPropertyName.with("typeNameProperty1");
    }

    private JsonObject objectWithType(final Class<?> type) {
        return JsonNode.object()
            .set(
                typeNameProperty(),
                JSON_NODE_MARSHALL_CONTEXT
                    .typeName(type)
                    .get()
            );
    }

    private TestJsonNodeValue value() {
        return TestJsonNodeValue.with("test-JsonNodeMap-a1");
    }

    private Class<TestJsonNodeValue> valueType() {
        return TestJsonNodeValue.class;
    }
    
    // toString.........................................................................................................

    @Test
    public void testToString() {
        final JsonObject object = this.objectWithType(TestJsonNodeValue.class);
        this.toStringAndCheck(this.createBiFunction(object), this.typeNameProperty() + " in " + object);
    }

    // class............................................................................................................

    @Override
    public Class<JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction<TestJsonNodeValue>> type() {
        return Cast.to(JsonNodeUnmarshallContextUnmarshallWithTypePropertyBiFunction.class);
    }
}
