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

import io.spine.net.string.NetStringifiers;
import io.spine.string.Stringifier;

import java.util.regex.Pattern;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.net.Patterns.EMAIL_ADDRESS;
import static java.util.Objects.requireNonNull;

/**
 * Utility class for working with {@link EmailAddress}es.
 */
public final class EmailAddresses {

    /** Prevent instantiation of this utility class. */
    private EmailAddresses() {
    }

    /**
     * Obtains the pattern for validating email addresses.
     */
    public static Pattern pattern() {
        return EMAIL_ADDRESS;
    }

    /**
     * Verifies if the passed sequence is a valid email address.
     */
    public static boolean isValid(String value) {
        var matcher = pattern().matcher(value);
        var result = matcher.matches();
        return result;
    }

    /**
     * Obtains the string representation of the passed email address.
     */
    public static String toString(EmailAddress address) {
        checkNotNull(address);
        var result = stringifier().convert(address);
        return requireNonNull(result);
    }

    /**
     * Creates a new {@code EmailAddress} instance for the passed value.
     *
     * @param value a valid email address
     * @return new {@code EmailAddress} instance
     * @throws IllegalArgumentException if the passed email address is not valid
     */
    public static EmailAddress valueOf(String value) {
        checkNotNull(value);
        checkArgument(isValid(value));
        var result = stringifier().reverse().convert(value);
        return requireNonNull(result);
    }

    private static Stringifier<EmailAddress> stringifier() {
        return NetStringifiers.forEmailAddress();
    }
}
