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

import io.spine.net.Uri.QueryParameter;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.util.Exceptions.newIllegalArgumentException;

/**
 * The utility class that helps perform URL query parameters parsing and String conversion.
 */
final class UrlQueryParameters {

    private static final char SEPARATOR = '=';

    /** Prevent instantiation of this utility class. */
    private UrlQueryParameters() {
    }

    /**
     * Performs parsing of {@link QueryParameter} from String.
     *
     * @param queryParameter
     *         String representation of {@link QueryParameter}
     * @return parsed instance
     * @throws IllegalArgumentException
     *         in case of non-well-formed argument value
     */
    public static QueryParameter parse(String queryParameter) {
        var separatorIndex = queryParameter.indexOf(SEPARATOR);

        if (separatorIndex == -1) {
            throw newIllegalArgumentException("Query Parameter is invalid: %s", queryParameter);
        }

        var key = queryParameter.substring(0, separatorIndex);
        var value = queryParameter.substring(separatorIndex + 1);

        var result = QueryParameter.newBuilder()
                .setKey(key)
                .setValue(value)
                .build();
        return result;
    }

    /**
     * Builds {@link QueryParameter} from a given key-value pair.
     *
     * <p>Performs simple validation.
     *
     * @param key
     *         {@link QueryParameter} key
     * @param value
     *         {@link QueryParameter} value
     * @return {@link QueryParameter} instance
     */
    public static QueryParameter from(String key, String value) {
        checkNotNull(key);
        checkNotNull(value);
        checkArgument(!key.isEmpty(), "Query parameter key cannot be empty.");
        checkArgument(!value.isEmpty(), "Query parameter value cannot be empty.");

        var result = QueryParameter.newBuilder()
                .setKey(key)
                .setValue(value)
                .build();
        return result;
    }

    /**
     * Performs String conversion of {@link QueryParameter}.
     *
     * @param param
     *         {@link QueryParameter} instance
     * @return {@code key=value} String
     */
    public static String toString(QueryParameter param) {
        var result = param.getKey() + SEPARATOR + param.getValue();
        return result;
    }
}
