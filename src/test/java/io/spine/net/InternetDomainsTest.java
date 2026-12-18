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

import com.google.common.truth.BooleanSubject;
import io.spine.testing.UtilityClassTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.google.common.truth.Truth.assertThat;
import static io.spine.net.InternetDomains.isValid;
import static io.spine.testing.Assertions.assertIllegalArgument;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("`InternetDomains` utility class should")
class InternetDomainsTest extends UtilityClassTest<InternetDomains> {

    InternetDomainsTest() {
        super(InternetDomains.class);
    }

    @Test
    @DisplayName("validate char sequence")
    void provideMatchingPattern() {
        assertValid("spine.io");

        assertValid("teamdev.com");
        assertValid("a.com");
        assertValid("boeng747.aero");

        assertInvalid("192.168.0.1");
        assertInvalid(".com");
        assertInvalid("com");
    }

    private static void assertValid(String sequence) {
        assertDomain(sequence).isTrue();
    }

    private static void assertInvalid(String sequence) {
        assertDomain(sequence).isFalse();
    }

    private static BooleanSubject assertDomain(String email) {
        return assertThat(isValid(email));
    }

    @Test
    @DisplayName("create new instance")
    void create() {
        var domainName = "example.org";

        assertEquals(domainName, InternetDomains.valueOf(domainName).getValue());
    }

    @Test
    @SuppressWarnings("CheckReturnValue")
    void rejectInvalidName() {
        assertIllegalArgument(() -> InternetDomains.valueOf("1.0"));
    }
}
