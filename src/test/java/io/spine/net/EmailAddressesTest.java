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
import static io.spine.net.EmailAddresses.isValid;
import static io.spine.testing.Assertions.assertIllegalArgument;

@DisplayName("`EmailAddresses` utility should")
class EmailAddressesTest extends UtilityClassTest<EmailAddresses> {

    EmailAddressesTest() {
        super(EmailAddresses.class);
    }

    @Test
    @DisplayName("validate character sequence")
    void validate() {
        assertValid("user@site.com");
        assertValid("a@b.com");
        assertValid("a@b-c.com");

        assertInvalid("@site.org");
        assertInvalid("user@");
        assertInvalid("user @ site.com");
    }

    private static void assertValid(String sequence) {
        assertEmail(sequence).isTrue();
    }

    private static void assertInvalid(String sequence) {
        assertEmail(sequence).isFalse();
    }

    private static BooleanSubject assertEmail(String email) {
        return assertThat(isValid(email));
    }

    @Test
    @DisplayName("create new instance")
    void create() {
        var email = "jdoe@spine.org";

        var emailAddress = EmailAddresses.valueOf(email);

        assertThat(emailAddress.getValue())
                .isEqualTo(email);

        assertThat(emailAddress.validate()).isEmpty();
    }

    @Test
    @SuppressWarnings("CheckReturnValue")
    void invalidEmail() {
        assertIllegalArgument(() -> EmailAddresses.valueOf("fiz baz"));
    }
}
