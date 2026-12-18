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

import io.spine.net.Url;

/**
 * The default stringifier for {@code Url}.
 */
final class UrlStringifier extends NetStringifier<Url> {

    private static final long serialVersionUID = 0L;
    private static final UrlStringifier INSTANCE = new UrlStringifier();

    private UrlStringifier() {
        super("NetStringifiers.forUrl()",
              Url::getSpec,
              (spec) -> Url.newBuilder()
                           .setSpec(spec)
                           .build());
    }

    static UrlStringifier getInstance() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }
}
