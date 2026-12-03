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

package walkingkooka.tree.json.parser;

import walkingkooka.math.DecimalNumberContext;
import walkingkooka.math.DecimalNumberContextDelegator;
import walkingkooka.tree.json.parser.JsonNodeParserContextDelegatorTest.TestJsonNodeParserContextDelegator;

import java.math.MathContext;

public final class JsonNodeParserContextDelegatorTest implements JsonNodeParserContextTesting2<TestJsonNodeParserContextDelegator>,
    DecimalNumberContextDelegator {

    @Override
    public TestJsonNodeParserContextDelegator createContext() {
        return new TestJsonNodeParserContextDelegator();
    }

    @Override
    public int decimalNumberDigitCount() {
        return DECIMAL_NUMBER_DIGIT_COUNT;
    }

    @Override
    public DecimalNumberContext decimalNumberContext() {
        return DECIMAL_NUMBER_CONTEXT;
    }

    @Override
    public MathContext mathContext() {
        //return new MathContext(16);
        throw new UnsupportedOperationException();
    }

    @Override
    public Class<TestJsonNodeParserContextDelegator> type() {
        return TestJsonNodeParserContextDelegator.class;
    }

    @Override
    public void testExponentSymbol() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testMathContext() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testTestNaming() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testTypeNaming() {
        throw new UnsupportedOperationException();
    }

    final static class TestJsonNodeParserContextDelegator implements JsonNodeParserContextDelegator {

        @Override
        public JsonNodeParserContext jsonNodeParserContext() {
            return JsonNodeParserContexts.basic();
        }
    }
}
