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

package io.spine.net.string;

import io.spine.net.EmailAddress;
import io.spine.net.InternetDomain;
import io.spine.net.Url;
import io.spine.string.Stringifier;
import io.spine.string.StringifierRegistry;

/**
 * Provides stringifiers for network-related types.
 */
public final class NetStringifiers {

    static {
        StringifierRegistry.instance().register(
                forUrl(),
                forEmailAddress(),
                forInternetDomain()
        );
    }

    /** Prevents instantiation of this utility class. */
    private NetStringifiers() {
    }

    /** Obtains the default stringifier for {@code Url}. */
    public static Stringifier<Url> forUrl() {
        return UrlStringifier.getInstance();
    }

    /** Obtains the default stringifier for {@code EmailAddress}. */
    public static Stringifier<EmailAddress> forEmailAddress() {
        return EmailAddressStringifier.getInstance();
    }

    /** Obtains the default stringifier for {@code InternetDomain}. */
    public static Stringifier<InternetDomain> forInternetDomain() {
        return InternetDomainStringifier.getInstance();
    }
}
