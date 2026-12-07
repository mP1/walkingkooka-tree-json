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
import walkingkooka.tree.json.JsonNode;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public final class JsonNodeMarshallerBasicTypedLocalTimeTest extends JsonNodeMarshallerBasicTypedTestCase2<JsonNodeMarshallerBasicTypedLocalTime, LocalTime> {

    @Test
    public void testMarshallUnmarshallNoon() {
        this.marshallWithTypeAndCheck(LocalTime.NOON, typeAndValue(JsonNode.string("12:00")));
    }

    @Test
    public void testMarshallUnmarshallLocalTimeMAX() {
        this.marshallWithTypeAndCheck(LocalTime.MAX, typeAndValue(JsonNode.string(LocalTime.MAX.toString())));
    }

    @Test
    public void testUnmarshallInvalidDateFails() {
        this.unmarshallFailed(JsonNode.string("ABC123"), DateTimeParseException.class);
    }

    @Test
    public void testUnmarshallHoursOnlyFails() {
        this.unmarshallFailed(JsonNode.string("12"), DateTimeParseException.class);
    }

    @Override
    public JsonNodeMarshallerBasicTypedLocalTime createJsonNodeMarshaller() {
        return JsonNodeMarshallerBasicTypedLocalTime.instance();
    }

    @Override
    public LocalTime createJsonNodeMarshallingValue() {
        return LocalTime.of(23, 58, 59, 999);
    }

    @Override
    public Class<LocalTime> jsonNodeMarshallingValueType() {
        return LocalTime.class;
    }

    @Override
    JsonNode node() {
        return JsonNode.string("23:58:59.000000999");
    }

    @Override
    LocalTime jsonNullNode() {
        return null;
    }

    @Override
    String typeName() {
        return "local-time";
    }

    @Override
    public Class<JsonNodeMarshallerBasicTypedLocalTime> type() {
        return JsonNodeMarshallerBasicTypedLocalTime.class;
    }
}
