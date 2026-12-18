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

import java.util.regex.Pattern;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.net.Patterns.HOST_NAME_PATTERN;
import static java.util.Objects.requireNonNull;

/**
 * Utility class for working with {@link InternetDomain}s.
 */
public final class InternetDomains {

    /** Prevent instantiation of this utility class. */
    private InternetDomains() {
    }

    /**
     * Obtains {@code Pattern} for checking an Internet host name.
     *
     * <p>The pattern does not accept IP addresses.
     */
    public static Pattern pattern() {
        return HOST_NAME_PATTERN;
    }

    /**
     * Verifies if the passed sequence is a valid internet domain name.
     */
    public static boolean isValid(String name) {
        var matcher = pattern().matcher(name);
        var result = matcher.matches();
        return result;
    }

    /**
     * Obtains the string representation of the passed internet domain.
     */
    public static String toString(InternetDomain domain) {
        checkNotNull(domain);
        var result = NetStringifiers.forInternetDomain().convert(domain);
        return requireNonNull(result);
    }

    /**
     * Creates a new {@code InternetDomain} instance for the passed name.
     *
     * @param name
     *         a valid Internet domain name
     * @return new {@code InternetDomain} instance
     * @throws IllegalArgumentException
     *         if the passed domain name is not valid
     */
    public static InternetDomain valueOf(String name) {
        checkNotNull(name);
        checkArgument(isValid(name));
        var converter = NetStringifiers.forInternetDomain().reverse();
        var result = converter.convert(name);
        return requireNonNull(result);
    }
}
