// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ScmBranch;
import cloud.hyperfluid.models.ScmRepository;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_scm} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsScmAsync {
    private final DevWorkstationsScm sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsScmAsync(DevWorkstationsScm sync) {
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
     * {@code GET /api/dev/scm/{secret_id}/branches}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param repo the {@code repo} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmBranch>> listDevScmBranches(
            final UUID secretId, final String repo) {
        return listDevScmBranches(secretId, repo, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/branches}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param repo the {@code repo} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmBranch>> listDevScmBranches(
            final UUID secretId, final String repo, final RequestOptions requestOptions) {
        return sync.exchangeListDevScmBranches(secretId, repo, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmRepository>> listDevScmRepositories(final UUID secretId) {
        return listDevScmRepositories(
                secretId,
                DevWorkstationsScmListDevScmRepositoriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmRepository>> listDevScmRepositories(
            final UUID secretId, final DevWorkstationsScmListDevScmRepositoriesOptions options) {
        return listDevScmRepositories(secretId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmRepository>> listDevScmRepositories(
            final UUID secretId, final RequestOptions requestOptions) {
        return listDevScmRepositories(
                secretId, DevWorkstationsScmListDevScmRepositoriesOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmRepository>> listDevScmRepositories(
            final UUID secretId,
            final DevWorkstationsScmListDevScmRepositoriesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevScmRepositories(secretId, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/branches}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param repo the {@code repo} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmBranch>> listScmBranches(
            final UUID secretId, final String repo) {
        return listScmBranches(secretId, repo, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/branches}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param repo the {@code repo} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmBranch>> listScmBranches(
            final UUID secretId, final String repo, final RequestOptions requestOptions) {
        return sync.exchangeListScmBranches(secretId, repo, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmRepository>> listScmRepositories(final UUID secretId) {
        return listScmRepositories(
                secretId,
                DevWorkstationsScmListScmRepositoriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmRepository>> listScmRepositories(
            final UUID secretId, final DevWorkstationsScmListScmRepositoriesOptions options) {
        return listScmRepositories(secretId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmRepository>> listScmRepositories(
            final UUID secretId, final RequestOptions requestOptions) {
        return listScmRepositories(
                secretId, DevWorkstationsScmListScmRepositoriesOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ScmRepository>> listScmRepositories(
            final UUID secretId,
            final DevWorkstationsScmListScmRepositoriesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListScmRepositories(secretId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/scm/{secret_id}/branches}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param repo the {@code repo} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmBranch>>> listDevScmBranches(
                final UUID secretId, final String repo) {
            return listDevScmBranches(secretId, repo, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/branches}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param repo the {@code repo} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmBranch>>> listDevScmBranches(
                final UUID secretId, final String repo, final RequestOptions requestOptions) {
            return sync.exchangeListDevScmBranches(secretId, repo, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmRepository>>> listDevScmRepositories(
                final UUID secretId) {
            return listDevScmRepositories(
                    secretId,
                    DevWorkstationsScmListDevScmRepositoriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmRepository>>> listDevScmRepositories(
                final UUID secretId,
                final DevWorkstationsScmListDevScmRepositoriesOptions options) {
            return listDevScmRepositories(secretId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmRepository>>> listDevScmRepositories(
                final UUID secretId, final RequestOptions requestOptions) {
            return listDevScmRepositories(
                    secretId,
                    DevWorkstationsScmListDevScmRepositoriesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmRepository>>> listDevScmRepositories(
                final UUID secretId,
                final DevWorkstationsScmListDevScmRepositoriesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDevScmRepositories(secretId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/branches}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param repo the {@code repo} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmBranch>>> listScmBranches(
                final UUID secretId, final String repo) {
            return listScmBranches(secretId, repo, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/branches}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param repo the {@code repo} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmBranch>>> listScmBranches(
                final UUID secretId, final String repo, final RequestOptions requestOptions) {
            return sync.exchangeListScmBranches(secretId, repo, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmRepository>>> listScmRepositories(
                final UUID secretId) {
            return listScmRepositories(
                    secretId,
                    DevWorkstationsScmListScmRepositoriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmRepository>>> listScmRepositories(
                final UUID secretId, final DevWorkstationsScmListScmRepositoriesOptions options) {
            return listScmRepositories(secretId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmRepository>>> listScmRepositories(
                final UUID secretId, final RequestOptions requestOptions) {
            return listScmRepositories(
                    secretId, DevWorkstationsScmListScmRepositoriesOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ScmRepository>>> listScmRepositories(
                final UUID secretId,
                final DevWorkstationsScmListScmRepositoriesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListScmRepositories(secretId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
