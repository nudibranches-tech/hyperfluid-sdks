// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AddWorkstationRepositoryResponse;
import cloud.hyperfluid.models.WorkstationRepositoryInput;
import cloud.hyperfluid.models.WorkstationRepositoryResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_repositories} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsRepositoriesAsync {
    private final DevWorkstationsRepositories sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsRepositoriesAsync(DevWorkstationsRepositories sync) {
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
     * {@code GET /api/dev/workstations/{id}/repositories}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationRepositoryResponse>> listDevWorkstationRepositories(
            final UUID id) {
        return listDevWorkstationRepositories(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/repositories}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationRepositoryResponse>> listDevWorkstationRepositories(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationRepositories(id, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/repositories}.
     *
     * @param id the {@code id} path parameter
     * @param workstationRepositoryInput the request body
     * @return the response body, once received
     */
    public CompletableFuture<AddWorkstationRepositoryResponse> createDevWorkstationRepository(
            final UUID id, final WorkstationRepositoryInput workstationRepositoryInput) {
        return createDevWorkstationRepository(
                id, workstationRepositoryInput, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/repositories}.
     *
     * @param id the {@code id} path parameter
     * @param workstationRepositoryInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AddWorkstationRepositoryResponse> createDevWorkstationRepository(
            final UUID id,
            final WorkstationRepositoryInput workstationRepositoryInput,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDevWorkstationRepository(
                        id, workstationRepositoryInput, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/repositories/{repo_id}}.
     *
     * @param id the {@code id} path parameter
     * @param repoId the {@code repo_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationRepository(
            final UUID id, final UUID repoId) {
        return deleteDevWorkstationRepository(id, repoId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/repositories/{repo_id}}.
     *
     * @param id the {@code id} path parameter
     * @param repoId the {@code repo_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationRepository(
            final UUID id, final UUID repoId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDevWorkstationRepository(id, repoId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/repositories}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationRepositoryResponse>>>
                listDevWorkstationRepositories(final UUID id) {
            return listDevWorkstationRepositories(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/repositories}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationRepositoryResponse>>>
                listDevWorkstationRepositories(final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationRepositories(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/repositories}.
         *
         * @param id the {@code id} path parameter
         * @param workstationRepositoryInput the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddWorkstationRepositoryResponse>>
                createDevWorkstationRepository(
                        final UUID id,
                        final WorkstationRepositoryInput workstationRepositoryInput) {
            return createDevWorkstationRepository(
                    id, workstationRepositoryInput, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/repositories}.
         *
         * @param id the {@code id} path parameter
         * @param workstationRepositoryInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddWorkstationRepositoryResponse>>
                createDevWorkstationRepository(
                        final UUID id,
                        final WorkstationRepositoryInput workstationRepositoryInput,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateDevWorkstationRepository(
                            id, workstationRepositoryInput, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/repositories/{repo_id}}.
         *
         * @param id the {@code id} path parameter
         * @param repoId the {@code repo_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationRepository(
                final UUID id, final UUID repoId) {
            return deleteDevWorkstationRepository(id, repoId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/repositories/{repo_id}}.
         *
         * @param id the {@code id} path parameter
         * @param repoId the {@code repo_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationRepository(
                final UUID id, final UUID repoId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDevWorkstationRepository(id, repoId, requestOptions)
                    .sendRawAsync();
        }
    }
}
