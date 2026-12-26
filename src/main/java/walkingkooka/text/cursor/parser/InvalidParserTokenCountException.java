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

public class InvalidParserTokenCountException extends IllegalArgumentException {

    private static final long serialVersionUID = 0;

    public static void throwIfDifferent(final int expected,
                                        final int count) {
        if (expected != count) {
            throw new InvalidParserTokenCountException(
                expected,
                count
            );
        }
    }

    public InvalidParserTokenCountException(final int expected,
                                            final int count) {
        super();

        this.expected = expected;
        this.count = count;
    }

    @Override
    public String getMessage() {
        return "Invalid tokens count " + this.count + " expected " + this.expected;
    }

    private final int expected;

    private final int count;
}
