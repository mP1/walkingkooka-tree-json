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
import walkingkooka.collect.Range;
import walkingkooka.tree.json.JsonNode;


public final class JsonNodeMarshallerBasicTypedRangeTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedRange, Range<?>> {

    private final static JsonNode VALUE1 = JSON_NODE_MARSHALL_CONTEXT
        .marshallWithType(1);

    private final static JsonNode VALUE2 = JSON_NODE_MARSHALL_CONTEXT
        .marshallWithType(2);

    @Test
    public void testUnmarshallRangeAll() {
        this.unmarshallAndCheck(
            JsonNode.object(),
            Range.all()
        );
    }

    @Test
    public void testMarshallRangeAll() {
        this.marshallAndCheck(
            Range.all(),
            JsonNode.object()
        );
    }

    @Test
    public void testUnmarshallRangeGreaterThan() {
        this.unmarshallAndCheck(
            JsonNode.object()
                .set(JsonNodeMarshallerBasicTypedRange.LOWER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.EXCLUSIVE_PROPERTY,
                            VALUE1
                        )
                ),
            Range.greaterThan(1)
        );
    }

    @Test
    public void testMarshallRangeGreaterThan() {
        this.marshallAndCheck(
            Range.greaterThan(1),
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.LOWER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.EXCLUSIVE_PROPERTY,
                            VALUE1
                        )
                )
        );
    }

    @Test
    public void testUnmarshallRangeGreaterThanEquals() {
        this.unmarshallAndCheck(
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.LOWER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.INCLUSIVE_PROPERTY,
                            VALUE1
                        )
                ),
            Range.greaterThanEquals(1)
        );
    }

    @Test
    public void testMarshallRangeGreaterThanEquals() {
        this.marshallAndCheck(
            Range.greaterThanEquals(1),
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.LOWER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.INCLUSIVE_PROPERTY,
                            VALUE1
                        )
                )
        );
    }

    @Test
    public void testUnmarshallRangeLessThan() {
        this.unmarshallAndCheck(
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.UPPER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.EXCLUSIVE_PROPERTY,
                            VALUE1
                        )
                ),
            Range.lessThan(1)
        );
    }

    @Test
    public void testMarshallRangeLessThan() {
        this.marshallAndCheck(
            Range.lessThan(1),
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.UPPER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.EXCLUSIVE_PROPERTY,
                            VALUE1
                        )
                )
        );
    }

    @Test
    public void testUnmarshallRangeLessThanEquals() {
        this.unmarshallAndCheck(
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.UPPER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.INCLUSIVE_PROPERTY,
                            VALUE1
                        )
                ),
            Range.lessThanEquals(1)
        );
    }

    @Test
    public void testMarshallRangeLessThanEquals() {
        this.marshallAndCheck(
            Range.lessThanEquals(1),
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.UPPER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.INCLUSIVE_PROPERTY,
                            VALUE1
                        )
                )
        );
    }

    @Test
    public void testUnmarshallRangeLowerInclusiveUpperExclusive() {
        this.unmarshallAndCheck(
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.LOWER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.INCLUSIVE_PROPERTY,
                            VALUE1
                        )
                ).set(
                    JsonNodeMarshallerBasicTypedRange.UPPER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.EXCLUSIVE_PROPERTY,
                            VALUE2
                        )
                ),
            Range.greaterThanEquals(1)
                .and(
                    Range.lessThan(2)
                )
        );
    }

    @Test
    public void testMarshallRangeLowerInclusiveUpperExclusive() {
        this.marshallAndCheck(
            Range.greaterThanEquals(1)
                .and(
                    Range.lessThan(2)
                ),
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.LOWER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.INCLUSIVE_PROPERTY,
                            VALUE1
                        )
                )
                .set(
                    JsonNodeMarshallerBasicTypedRange.UPPER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.EXCLUSIVE_PROPERTY,
                            VALUE2
                        )
                )
        );
    }

    @Test
    public void testUnmarshallRangeLowerExclusiveUpperInclusive() {
        this.unmarshallAndCheck(
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.LOWER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.EXCLUSIVE_PROPERTY,
                            VALUE1
                        )
                ).set(
                    JsonNodeMarshallerBasicTypedRange.UPPER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.INCLUSIVE_PROPERTY,
                            VALUE2
                        )
                ),
            Range.greaterThan(1)
                .and(
                    Range.lessThanEquals(2)
                )
        );
    }

    @Test
    public void testMarshallRangeLowerExclusiveUpperInclusive() {
        this.marshallAndCheck(
            Range.greaterThan(1)
                .and(
                    Range.lessThanEquals(2)
                ),
            JsonNode.object()
                .set(
                    JsonNodeMarshallerBasicTypedRange.LOWER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.EXCLUSIVE_PROPERTY,
                            VALUE1
                        )
                ).set(
                    JsonNodeMarshallerBasicTypedRange.UPPER_BOUND_PROPERTY,
                    JsonNode.object()
                        .set(
                            JsonNodeMarshallerBasicTypedRange.INCLUSIVE_PROPERTY,
                            VALUE2
                        )
                )
        );
    }

    // helpers..........................................................................................................

    @Override
    public JsonNodeMarshallerBasicTypedRange createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedRange.instance();
    }

    @Override
    public Range<Integer> createJsonNodeMarshallingValue() {
        return Range.all();
    }

    @Override
    public Class<Range<?>> jsonNodeMarshallingValueType() {
        return Cast.to(Range.class);
    }

    @Override
    JsonNode node() {
        return JsonNode.object();
    }

    @Override
    Range<Integer> jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "range";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedRange> type() {
        return JsonNodeMarshallerBasicTypedRange.class;
    }
}
