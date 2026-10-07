// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ForgejoRepoEntry;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_forgejo} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsForgejoAsync {
    private final DevWorkstationsForgejo sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsForgejoAsync(DevWorkstationsForgejo sync) {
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
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ForgejoRepoEntry>> listDevForgejoRepositories(
            final UUID harborId) {
        return listDevForgejoRepositories(
                harborId,
                DevWorkstationsForgejoListDevForgejoRepositoriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<ForgejoRepoEntry>> listDevForgejoRepositories(
            final UUID harborId,
            final DevWorkstationsForgejoListDevForgejoRepositoriesOptions options) {
        return listDevForgejoRepositories(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ForgejoRepoEntry>> listDevForgejoRepositories(
            final UUID harborId, final RequestOptions requestOptions) {
        return listDevForgejoRepositories(
                harborId,
                DevWorkstationsForgejoListDevForgejoRepositoriesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ForgejoRepoEntry>> listDevForgejoRepositories(
            final UUID harborId,
            final DevWorkstationsForgejoListDevForgejoRepositoriesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevForgejoRepositories(harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param owner the {@code owner} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> listDevForgejoRepositoryBranches(
            final UUID harborId, final String owner, final String name) {
        return listDevForgejoRepositoryBranches(harborId, owner, name, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param owner the {@code owner} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> listDevForgejoRepositoryBranches(
            final UUID harborId,
            final String owner,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevForgejoRepositoryBranches(harborId, owner, name, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ForgejoRepoEntry>>> listDevForgejoRepositories(
                final UUID harborId) {
            return listDevForgejoRepositories(
                    harborId,
                    DevWorkstationsForgejoListDevForgejoRepositoriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ForgejoRepoEntry>>> listDevForgejoRepositories(
                final UUID harborId,
                final DevWorkstationsForgejoListDevForgejoRepositoriesOptions options) {
            return listDevForgejoRepositories(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ForgejoRepoEntry>>> listDevForgejoRepositories(
                final UUID harborId, final RequestOptions requestOptions) {
            return listDevForgejoRepositories(
                    harborId,
                    DevWorkstationsForgejoListDevForgejoRepositoriesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ForgejoRepoEntry>>> listDevForgejoRepositories(
                final UUID harborId,
                final DevWorkstationsForgejoListDevForgejoRepositoriesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDevForgejoRepositories(harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param owner the {@code owner} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> listDevForgejoRepositoryBranches(
                final UUID harborId, final String owner, final String name) {
            return listDevForgejoRepositoryBranches(harborId, owner, name, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param owner the {@code owner} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> listDevForgejoRepositoryBranches(
                final UUID harborId,
                final String owner,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeListDevForgejoRepositoryBranches(
                            harborId, owner, name, requestOptions)
                    .sendRawAsync();
        }
    }
}
