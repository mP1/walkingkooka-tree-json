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

import java.util.Collection;

public abstract class JsonNodeMarshallerBasicTypedCollectionTestCase<M extends JsonNodeMarshallerBasicTypedCollection<C>, C extends Collection<?>> extends JsonNodeMarshallerBasicTypedTestCase<M, C> {

    JsonNodeMarshallerBasicTypedCollectionTestCase() {
        super();
    }

    @Override
    public final void testTypeNameFromClass() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void testMarshallUnmarshallOptional() {
        throw new UnsupportedOperationException();
    }

    @BeforeAll
    public static void beforeAll() {
        TestJsonNodeValue.register();
    }

    @AfterAll
    public static void afterAll() {
        TestJsonNodeValue.unregister();
    }
}
