// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.WorkstationFile;
import cloud.hyperfluid.models.WorkstationFileFindResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_agent_chat.files} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAgentChatFilesAsync {
    private final DevWorkstationsAgentChatFiles sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAgentChatFilesAsync(DevWorkstationsAgentChatFiles sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationFile>> list(final UUID id) {
        return list(id, DevWorkstationsAgentChatFilesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationFile>> list(
            final UUID id, final DevWorkstationsAgentChatFilesListOptions options) {
        return list(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationFile>> list(
            final UUID id, final RequestOptions requestOptions) {
        return list(id, DevWorkstationsAgentChatFilesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationFile>> list(
            final UUID id,
            final DevWorkstationsAgentChatFilesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(id, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationFileFindResponse> find(final UUID id, final String q) {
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
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationFileFindResponse> find(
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
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationFileFindResponse> find(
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
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationFileFindResponse> find(
            final UUID id,
            final String q,
            final DevWorkstationsAgentChatFilesFindOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeFind(id, q, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationFile>>> list(final UUID id) {
            return list(id, DevWorkstationsAgentChatFilesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationFile>>> list(
                final UUID id, final DevWorkstationsAgentChatFilesListOptions options) {
            return list(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationFile>>> list(
                final UUID id, final RequestOptions requestOptions) {
            return list(id, DevWorkstationsAgentChatFilesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationFile>>> list(
                final UUID id,
                final DevWorkstationsAgentChatFilesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(id, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationFileFindResponse>> find(
                final UUID id, final String q) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationFileFindResponse>> find(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationFileFindResponse>> find(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationFileFindResponse>> find(
                final UUID id,
                final String q,
                final DevWorkstationsAgentChatFilesFindOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeFind(id, q, options, requestOptions).sendRawAsync();
        }
    }
}
