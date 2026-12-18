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

import java.util.Locale;

/**
 * Performs conversion of URLs to String.
 */
final class UrlPrinter {

    private UrlPrinter() {
    }

    /**
     * Converts {@link Uri} to String.
     */
    static String printToString(Uri url) {
        // We don't know the capacity at this point
        @SuppressWarnings("StringBufferWithoutInitialCapacity") var sb = new StringBuilder();

        appendProtocol(url, sb);
        appendAuth(url, sb);
        appendHost(url, sb);
        appendPort(url, sb);
        appendPath(url, sb);
        appendQueries(url, sb);
        appendFragment(url, sb);

        return sb.toString();
    }

    private static void appendProtocol(Uri record, StringBuilder sb) {
        if (!record.hasProtocol()) {
            return;
        }

        var protocol = record.getProtocol();
        if (protocol.getProtocolCase() == Uri.Protocol.ProtocolCase.NAME) {
            sb.append(protocol.getName())
              .append(UrlParser.PROTOCOL_ENDING);
            return;
        }

        sb.append(protocol.getSchema()
                          .name()
                          .toLowerCase(Locale.ENGLISH))
          .append(UrlParser.PROTOCOL_ENDING);
    }

    private static void appendAuth(Uri record, StringBuilder sb) {
        if (!record.hasAuth() || record.getAuth()
                                       .equals(Uri.Authorization.getDefaultInstance())) {
            return;
        }

        var auth = record.getAuth();
        var userName = auth.getUserName();
        var password = auth.getPassword();

        sb.append(userName);

        if (!password.isEmpty()) {
            sb.append(UrlParser.CREDENTIALS_SEPARATOR)
              .append(password);
        }

        sb.append(UrlParser.CREDENTIALS_ENDING);
    }

    private static void appendHost(Uri record, StringBuilder sb) {
        sb.append(record.getHost());
    }

    private static void appendPort(Uri record, StringBuilder sb) {
        var port = record.getPort();
        if (port.isEmpty()) {
            return;
        }

        sb.append(UrlParser.HOST_PORT_SEPARATOR)
          .append(port);
    }

    private static void appendPath(Uri record, StringBuilder sb) {
        var path = record.getPath();
        if (path.isEmpty()) {
            return;
        }

        sb.append(UrlParser.HOST_ENDING)
          .append(path);
    }

    private static void appendQueries(Uri record, StringBuilder sb) {
        var queryList = record.getQueryList();

        if (queryList.isEmpty()) {
            return;
        }

        sb.append(UrlParser.QUERIES_START);

        var queriesSize = queryList.size();
        for (var i = 0; i < queriesSize; i++) {
            var stringQuery = UrlQueryParameters.toString(queryList.get(i));
            sb.append(stringQuery);
            if (i != queriesSize - 1) {
                sb.append(UrlParser.QUERY_SEPARATOR);
            }
        }
    }

    private static void appendFragment(Uri record, StringBuilder sb) {
        var fragment = record.getFragment();
        if (fragment.isEmpty()) {
            return;
        }

        sb.append(UrlParser.FRAGMENT_START)
          .append(fragment);
    }
}
