// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.WorkstationFile;
import cloud.hyperfluid.models.WorkstationFileFindResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_agent_chat.files} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAgentChatFiles {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAgentChatFiles(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<WorkstationFile> list(final UUID id) {
        return list(id, DevWorkstationsAgentChatFilesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<WorkstationFile> list(
            final UUID id, final DevWorkstationsAgentChatFilesListOptions options) {
        return list(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WorkstationFile> list(final UUID id, final RequestOptions requestOptions) {
        return list(id, DevWorkstationsAgentChatFilesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WorkstationFile> list(
            final UUID id,
            final DevWorkstationsAgentChatFilesListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<WorkstationFile>> exchangeList(
            final UUID id,
            final DevWorkstationsAgentChatFilesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/files");
        String value1 = options.query().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("query", value1);
        }
        String value2 = options.repo().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repo", value2);
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "504")
                .options(requestOptions)
                .returning(new TypeReference<List<WorkstationFile>>() {});
    }

    /**
     * The quick-open fallback: the files of one clone whose path contains the query's characters in
     * order (<code>git ls-files -co --exclude-standard</code>, so <code>.gitignore</code> is
     * honoured).
     *
     * <p>The browser ranks the listing it already holds and calls this only for a root whose
     * listing came back truncated (D10.4). The query is data: it is turned into a case-insensitive
     * subsequence pattern here, every character escaped, so nothing the user types is ever a regex.
     * The permit, the origin check and the hardened git are the listing's.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @return the response body
     */
    public WorkstationFileFindResponse find(final UUID id, final String q) {
        return find(id, q, DevWorkstationsAgentChatFilesFindOptions.none(), RequestOptions.none());
    }

    /**
     * The quick-open fallback: the files of one clone whose path contains the query's characters in
     * order (<code>git ls-files -co --exclude-standard</code>, so <code>.gitignore</code> is
     * honoured).
     *
     * <p>The browser ranks the listing it already holds and calls this only for a root whose
     * listing came back truncated (D10.4). The query is data: it is turned into a case-insensitive
     * subsequence pattern here, every character escaped, so nothing the user types is ever a regex.
     * The permit, the origin check and the hardened git are the listing's.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public WorkstationFileFindResponse find(
            final UUID id, final String q, final DevWorkstationsAgentChatFilesFindOptions options) {
        return find(id, q, options, RequestOptions.none());
    }

    /**
     * The quick-open fallback: the files of one clone whose path contains the query's characters in
     * order (<code>git ls-files -co --exclude-standard</code>, so <code>.gitignore</code> is
     * honoured).
     *
     * <p>The browser ranks the listing it already holds and calls this only for a root whose
     * listing came back truncated (D10.4). The query is data: it is turned into a case-insensitive
     * subsequence pattern here, every character escaped, so nothing the user types is ever a regex.
     * The permit, the origin check and the hardened git are the listing's.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationFileFindResponse find(
            final UUID id, final String q, final RequestOptions requestOptions) {
        return find(id, q, DevWorkstationsAgentChatFilesFindOptions.none(), requestOptions);
    }

    /**
     * The quick-open fallback: the files of one clone whose path contains the query's characters in
     * order (<code>git ls-files -co --exclude-standard</code>, so <code>.gitignore</code> is
     * honoured).
     *
     * <p>The browser ranks the listing it already holds and calls this only for a root whose
     * listing came back truncated (D10.4). The query is data: it is turned into a case-insensitive
     * subsequence pattern here, every character escaped, so nothing the user types is ever a regex.
     * The permit, the origin check and the hardened git are the listing's.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationFileFindResponse find(
            final UUID id,
            final String q,
            final DevWorkstationsAgentChatFilesFindOptions options,
            final RequestOptions requestOptions) {
        return exchangeFind(id, q, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WorkstationFileFindResponse> exchangeFind(
            final UUID id,
            final String q,
            final DevWorkstationsAgentChatFilesFindOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(q, "q");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/files/find");
        url.addQueryParameter("q", q);
        String value2 = options.repo().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repo", value2);
        }
        Integer value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "504")
                .options(requestOptions)
                .returning(WorkstationFileFindResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> list(final UUID id) {
            return list(id, DevWorkstationsAgentChatFilesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> list(
                final UUID id, final DevWorkstationsAgentChatFilesListOptions options) {
            return list(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> list(
                final UUID id, final RequestOptions requestOptions) {
            return list(id, DevWorkstationsAgentChatFilesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> list(
                final UUID id,
                final DevWorkstationsAgentChatFilesListOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatFiles.this
                    .exchangeList(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * The quick-open fallback: the files of one clone whose path contains the query's
         * characters in order (<code>git ls-files -co --exclude-standard</code>, so <code>
         * .gitignore</code> is honoured).
         *
         * <p>The browser ranks the listing it already holds and calls this only for a root whose
         * listing came back truncated (D10.4). The query is data: it is turned into a
         * case-insensitive subsequence pattern here, every character escaped, so nothing the user
         * types is ever a regex. The permit, the origin check and the hardened git are the
         * listing's.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationFileFindResponse> find(final UUID id, final String q) {
            return find(
                    id, q, DevWorkstationsAgentChatFilesFindOptions.none(), RequestOptions.none());
        }

        /**
         * The quick-open fallback: the files of one clone whose path contains the query's
         * characters in order (<code>git ls-files -co --exclude-standard</code>, so <code>
         * .gitignore</code> is honoured).
         *
         * <p>The browser ranks the listing it already holds and calls this only for a root whose
         * listing came back truncated (D10.4). The query is data: it is turned into a
         * case-insensitive subsequence pattern here, every character escaped, so nothing the user
         * types is ever a regex. The permit, the origin check and the hardened git are the
         * listing's.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationFileFindResponse> find(
                final UUID id,
                final String q,
                final DevWorkstationsAgentChatFilesFindOptions options) {
            return find(id, q, options, RequestOptions.none());
        }

        /**
         * The quick-open fallback: the files of one clone whose path contains the query's
         * characters in order (<code>git ls-files -co --exclude-standard</code>, so <code>
         * .gitignore</code> is honoured).
         *
         * <p>The browser ranks the listing it already holds and calls this only for a root whose
         * listing came back truncated (D10.4). The query is data: it is turned into a
         * case-insensitive subsequence pattern here, every character escaped, so nothing the user
         * types is ever a regex. The permit, the origin check and the hardened git are the
         * listing's.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationFileFindResponse> find(
                final UUID id, final String q, final RequestOptions requestOptions) {
            return find(id, q, DevWorkstationsAgentChatFilesFindOptions.none(), requestOptions);
        }

        /**
         * The quick-open fallback: the files of one clone whose path contains the query's
         * characters in order (<code>git ls-files -co --exclude-standard</code>, so <code>
         * .gitignore</code> is honoured).
         *
         * <p>The browser ranks the listing it already holds and calls this only for a root whose
         * listing came back truncated (D10.4). The query is data: it is turned into a
         * case-insensitive subsequence pattern here, every character escaped, so nothing the user
         * types is ever a regex. The permit, the origin check and the hardened git are the
         * listing's.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationFileFindResponse> find(
                final UUID id,
                final String q,
                final DevWorkstationsAgentChatFilesFindOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatFiles.this
                    .exchangeFind(id, q, options, requestOptions)
                    .sendRaw();
        }
    }
}
