/*
 * Copyright 2026 CodeMatters, Lda.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file
 * except in compliance with the License. You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */

package io.spine.net;

import io.spine.testing.UtilityClassTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static io.spine.testing.Assertions.assertIllegalArgument;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("`UrlQueryParameters` utility should")
class UrlQueryParametersTest extends UtilityClassTest<UrlQueryParameters> {

    UrlQueryParametersTest() {
        super(UrlQueryParameters.class);
    }

    @Nested
    @DisplayName("fail on")
    class Fail {

        @Test
        @DisplayName("parsing wrong query")
        void wrongQuery() {
            assertIllegalArgument(() -> UrlQueryParameters.parse("123"));
        }

        @Test
        @DisplayName("missing key")
        void missingKey() {
            assertIllegalArgument(() -> UrlQueryParameters.from("", "123"));
        }

        @Test
        @DisplayName("missing value")
        void missingValue() {
            assertIllegalArgument(() -> UrlQueryParameters.from("123", ""));
        }
    }

    @Test
    @DisplayName("convert parameters")
    void convertParams() {
        var key = "keyOne";
        var value = "valueTwo";

        var query = key + '=' + value;

        var parameter1 = UrlQueryParameters.parse(query);
        var parameter2 = UrlQueryParameters.from(key, value);

        assertEquals(key, parameter1.getKey());
        assertEquals(value, parameter1.getValue());

        assertEquals(query, UrlQueryParameters.toString(parameter1));
        assertEquals(query, UrlQueryParameters.toString(parameter2));
    }
}
