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

package walkingkooka.text.cursor.parser;

import org.junit.jupiter.api.Test;
import walkingkooka.compare.CompareResult;
import walkingkooka.reflect.PublicClassTesting;
import walkingkooka.reflect.ThrowableTesting;

import static org.junit.jupiter.api.Assertions.assertThrows;

public final class InvalidParserTokenCountExceptionTest implements ThrowableTesting,
    PublicClassTesting<InvalidParserTokenCountException> {

    @Test
    public void testGetMessage() {
        this.getMessageAndCheck(
            new InvalidParserTokenCountException(
                12,
                34,
                CompareResult.NE
            ),
            "Invalid tokens count 34 != 12"
        );
    }

    // throwIfIfDifferent...............................................................................................

    @Test
    public void testThrowIfIfDifferentWhenSame() {
        InvalidParserTokenCountException.throwIfDifferent(
            12,
            12
        );
    }

    @Test
    public void testThrowIfDifferentWhenDifferent() {
        assertThrows(
            InvalidParserTokenCountException.class,
            () -> InvalidParserTokenCountException.throwIfDifferent(
                12,
                34
            )
        );
    }

    // throwIfIfLessThan...............................................................................................

    @Test
    public void testThrowIfIfLessThanWhenSame() {
        InvalidParserTokenCountException.throwIfLessThan(
            12,
            12
        );
    }

    @Test
    public void testThrowIfIfLessThanWhenMore() {
        InvalidParserTokenCountException.throwIfLessThan(
            13,
            12
        );
    }

    @Test
    public void testThrowIfLessThanWhenLessThan() {
        this.getMessageAndCheck(
            assertThrows(
                InvalidParserTokenCountException.class,
                () -> InvalidParserTokenCountException.throwIfLessThan(
                    12,
                    34
                )
            ),
            "Invalid tokens count 12 < 34"
        );
    }
    
    // class............................................................................................................

    @Override
    public Class<InvalidParserTokenCountException> type() {
        return InvalidParserTokenCountException.class;
    }
}
