// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateFolderRequest;
import cloud.hyperfluid.models.WorkstationSearchResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_files} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsFilesAsync {
    private final DevWorkstationsFiles sync;
    private final WithRawResponse withRawResponse;

    private final DevWorkstationsFilesFileAsync file;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsFilesAsync(DevWorkstationsFiles sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.file = new DevWorkstationsFilesFileAsync(sync.file());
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
     * The {@code file} operations.
     *
     * @return the operations
     */
    public DevWorkstationsFilesFileAsync file() {
        return file;
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/folder}.
     *
     * @param id the {@code id} path parameter
     * @param createFolderRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> createFolder(
            final UUID id, final CreateFolderRequest createFolderRequest) {
        return createFolder(id, createFolderRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/folder}.
     *
     * @param id the {@code id} path parameter
     * @param createFolderRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> createFolder(
            final UUID id,
            final CreateFolderRequest createFolderRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateFolder(id, createFolderRequest, requestOptions).sendAsync();
    }

    /**
     * Search the text of the files of one clone.
     *
     * <p>One read-exec permit per workstation is held for the whole search; a request waits up to 5
     * s for it before it is answered 429, so a fan-out over several clones queues instead of
     * failing. The clone must still be the registered repository.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationSearchResponse> searchWorkstation(
            final UUID id, final String q) {
        return searchWorkstation(
                id, q, DevWorkstationsFilesSearchWorkstationOptions.none(), RequestOptions.none());
    }

    /**
     * Search the text of the files of one clone.
     *
     * <p>One read-exec permit per workstation is held for the whole search; a request waits up to 5
     * s for it before it is answered 429, so a fan-out over several clones queues instead of
     * failing. The clone must still be the registered repository.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationSearchResponse> searchWorkstation(
            final UUID id,
            final String q,
            final DevWorkstationsFilesSearchWorkstationOptions options) {
        return searchWorkstation(id, q, options, RequestOptions.none());
    }

    /**
     * Search the text of the files of one clone.
     *
     * <p>One read-exec permit per workstation is held for the whole search; a request waits up to 5
     * s for it before it is answered 429, so a fan-out over several clones queues instead of
     * failing. The clone must still be the registered repository.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationSearchResponse> searchWorkstation(
            final UUID id, final String q, final RequestOptions requestOptions) {
        return searchWorkstation(
                id, q, DevWorkstationsFilesSearchWorkstationOptions.none(), requestOptions);
    }

    /**
     * Search the text of the files of one clone.
     *
     * <p>One read-exec permit per workstation is held for the whole search; a request waits up to 5
     * s for it before it is answered 429, so a fan-out over several clones queues instead of
     * failing. The clone must still be the registered repository.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationSearchResponse> searchWorkstation(
            final UUID id,
            final String q,
            final DevWorkstationsFilesSearchWorkstationOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeSearchWorkstation(id, q, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code file} operations.
         *
         * @return the operations
         */
        public DevWorkstationsFilesFileAsync.WithRawResponse file() {
            return DevWorkstationsFilesAsync.this.file.withRawResponse();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/folder}.
         *
         * @param id the {@code id} path parameter
         * @param createFolderRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createFolder(
                final UUID id, final CreateFolderRequest createFolderRequest) {
            return createFolder(id, createFolderRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/folder}.
         *
         * @param id the {@code id} path parameter
         * @param createFolderRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createFolder(
                final UUID id,
                final CreateFolderRequest createFolderRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateFolder(id, createFolderRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Search the text of the files of one clone.
         *
         * <p>One read-exec permit per workstation is held for the whole search; a request waits up
         * to 5 s for it before it is answered 429, so a fan-out over several clones queues instead
         * of failing. The clone must still be the registered repository.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationSearchResponse>> searchWorkstation(
                final UUID id, final String q) {
            return searchWorkstation(
                    id,
                    q,
                    DevWorkstationsFilesSearchWorkstationOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Search the text of the files of one clone.
         *
         * <p>One read-exec permit per workstation is held for the whole search; a request waits up
         * to 5 s for it before it is answered 429, so a fan-out over several clones queues instead
         * of failing. The clone must still be the registered repository.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationSearchResponse>> searchWorkstation(
                final UUID id,
                final String q,
                final DevWorkstationsFilesSearchWorkstationOptions options) {
            return searchWorkstation(id, q, options, RequestOptions.none());
        }

        /**
         * Search the text of the files of one clone.
         *
         * <p>One read-exec permit per workstation is held for the whole search; a request waits up
         * to 5 s for it before it is answered 429, so a fan-out over several clones queues instead
         * of failing. The clone must still be the registered repository.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationSearchResponse>> searchWorkstation(
                final UUID id, final String q, final RequestOptions requestOptions) {
            return searchWorkstation(
                    id, q, DevWorkstationsFilesSearchWorkstationOptions.none(), requestOptions);
        }

        /**
         * Search the text of the files of one clone.
         *
         * <p>One read-exec permit per workstation is held for the whole search; a request waits up
         * to 5 s for it before it is answered 429, so a fan-out over several clones queues instead
         * of failing. The clone must still be the registered repository.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationSearchResponse>> searchWorkstation(
                final UUID id,
                final String q,
                final DevWorkstationsFilesSearchWorkstationOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeSearchWorkstation(id, q, options, requestOptions).sendRawAsync();
        }
    }
}
