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

import io.spine.net.Uri.Authorization;
import io.spine.net.Uri.Protocol;
import io.spine.testing.UtilityClassTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static com.google.common.truth.Truth.assertThat;
import static io.spine.net.UrlPrinter.printToString;

@SuppressWarnings("CheckReturnValue") // Calling builder methods.
@DisplayName("`UrlPrinter` should")
class UrlPrinterTest extends UtilityClassTest<UrlPrinter> {

    private static final String HOST = "spine.io";

    private static final Authorization AUTH =
            Authorization.newBuilder()
                    .setUserName("admin")
                    .setPassword("root")
                    .build();

    private static final Uri FULL_RECORD =
            Uri.newBuilder()
                    .setHost(HOST)
                    .setPort("80")
                    .setProtocol(Protocol.newBuilder()
                                         .setSchema(Uri.Schema.HTTP))
                    .setAuth(AUTH)
                    .setPath("index")
                    .addQuery(UrlQueryParameters.parse("key=value"))
                    .addQuery(UrlQueryParameters.parse("key2=value2"))
                    .setFragment("frag1")
                    .build();

    UrlPrinterTest() {
        super(UrlPrinter.class);
    }

    @SuppressWarnings({"UnusedMethod", "unused"}) /* It is a `@MethodSource`. */
    private static Stream<Arguments> recordAndResult() {
        return Stream.of(
                Arguments.of(
                        FULL_RECORD,
                        "http://admin:root@spine.io:80/index?key=value&key2=value2#frag1"
                ),
                Arguments.of(
                        Uri.newBuilder()
                           .setHost(HOST)
                           .build(),
                        HOST
                ),
                Arguments.of(
                        Uri.newBuilder(FULL_RECORD)
                           .setAuth(Authorization.newBuilder(AUTH)
                                                       .setPassword("")
                                                       .build())
                           .build(),
                        "http://admin@spine.io:80/index?key=value&key2=value2#frag1"
                ),

                Arguments.of(
                        Uri.newBuilder()
                           .setHost(HOST)
                           .setProtocol(Protocol.newBuilder()
                                                      .setName("custom")
                                                      .build())
                           .build(),
                        "custom://" + HOST
                )
        );
    }

    @ParameterizedTest
    @MethodSource("recordAndResult")
    void verifyPrinting(Uri record, String expectedOutput) {
        var str = printToString(record);
        assertThat(str).isEqualTo(expectedOutput);
    }
}
