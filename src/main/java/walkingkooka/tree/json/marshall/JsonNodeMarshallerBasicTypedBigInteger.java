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

import walkingkooka.tree.json.JsonNode;

import java.math.BigInteger;

final class JsonNodeMarshallerBasicTypedBigInteger extends JsonNodeMarshallerBasicTyped<BigInteger> {

    static JsonNodeMarshallerBasicTypedBigInteger instance() {
        return new JsonNodeMarshallerBasicTypedBigInteger();
    }

    private JsonNodeMarshallerBasicTypedBigInteger() {
        super();
    }

    @Override
    void register() {
        this.registerTypeNameAndType();
    }

    @Override
    Class<BigInteger> type() {
        return BigInteger.class;
    }

    @Override
    String typeName() {
        return JsonNodeContext.computeTypeName(BigInteger.class);
    }

    @Override
    BigInteger unmarshallNull(final JsonNodeUnmarshallContext context) {
        return null;
    }

    @Override
    BigInteger unmarshallNonNull(final JsonNode node,
                                 final JsonNodeUnmarshallContext context) {
        return new BigInteger(node.stringOrFail());
    }

    @Override
    JsonNode marshallNonNull(final BigInteger value,
                             final JsonNodeMarshallContext context) {
        return JsonNode.string(value.toString());
    }
}
