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

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;
import static java.util.Objects.requireNonNull;

/**
 * Utility class for working with {@link Url}.
 *
 * <p>Provides conversion and validation operations.
 */
public final class Urls {

    /** Prevent instantiation of this utility class. */
    private Urls() {
    }

    /**
     * Creates a new instance with the passed spec.
     *
     * <p>It is assumed that the passed value is a valid URL. No special checking is performed.
     *
     * @param spec
     *         a valid, non-null and not-empty URL spec.
     * @return new instance
     */
    public static Url create(String spec) {
        checkNotNull(spec);
        checkArgument(spec.length() > 0);
        var converter = NetStringifiers.forUrl().reverse();
        var result = converter.convert(spec);
        return requireNonNull(result);
    }

    /**
     * Performs String conversion for the passed value.
     *
     * @param url a value to convert to string
     * @return String representation of the given URL
     */
    public static String toString(Url url) {
        checkNotNull(url);
        var result = NetStringifiers.forUrl().convert(url);
        return requireNonNull(result);
    }
}
