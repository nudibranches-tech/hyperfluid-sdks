// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateFolderRequest;
import cloud.hyperfluid.models.FileContent;
import cloud.hyperfluid.models.WriteFileRequest;
import cloud.hyperfluid.models.WriteFileResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_files} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsFilesAsync {
    private final DevWorkstationsFiles sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsFilesAsync(DevWorkstationsFiles sync) {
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
     * {@code GET /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<FileContent> retrieveDevWorkstationAgentFile(
            final UUID id, final String path) {
        return retrieveDevWorkstationAgentFile(
                id,
                path,
                DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<FileContent> retrieveDevWorkstationAgentFile(
            final UUID id,
            final String path,
            final DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options) {
        return retrieveDevWorkstationAgentFile(id, path, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FileContent> retrieveDevWorkstationAgentFile(
            final UUID id, final String path, final RequestOptions requestOptions) {
        return retrieveDevWorkstationAgentFile(
                id,
                path,
                DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FileContent> retrieveDevWorkstationAgentFile(
            final UUID id,
            final String path,
            final DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevWorkstationAgentFile(id, path, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param writeFileRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<WriteFileResponse> updateDevWorkstationAgentFile(
            final UUID id, final WriteFileRequest writeFileRequest) {
        return updateDevWorkstationAgentFile(id, writeFileRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param writeFileRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WriteFileResponse> updateDevWorkstationAgentFile(
            final UUID id,
            final WriteFileRequest writeFileRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevWorkstationAgentFile(id, writeFileRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationAgentFile(final UUID id, final String path) {
        return deleteDevWorkstationAgentFile(
                id,
                path,
                DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationAgentFile(
            final UUID id,
            final String path,
            final DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions options) {
        return deleteDevWorkstationAgentFile(id, path, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationAgentFile(
            final UUID id, final String path, final RequestOptions requestOptions) {
        return deleteDevWorkstationAgentFile(
                id,
                path,
                DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions.none(),
                requestOptions);
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationAgentFile(
            final UUID id,
            final String path,
            final DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteDevWorkstationAgentFile(id, path, options, requestOptions)
                .sendAsync();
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileContent>> retrieveDevWorkstationAgentFile(
                final UUID id, final String path) {
            return retrieveDevWorkstationAgentFile(
                    id,
                    path,
                    DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileContent>> retrieveDevWorkstationAgentFile(
                final UUID id,
                final String path,
                final DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options) {
            return retrieveDevWorkstationAgentFile(id, path, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileContent>> retrieveDevWorkstationAgentFile(
                final UUID id, final String path, final RequestOptions requestOptions) {
            return retrieveDevWorkstationAgentFile(
                    id,
                    path,
                    DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileContent>> retrieveDevWorkstationAgentFile(
                final UUID id,
                final String path,
                final DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevWorkstationAgentFile(id, path, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param writeFileRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WriteFileResponse>> updateDevWorkstationAgentFile(
                final UUID id, final WriteFileRequest writeFileRequest) {
            return updateDevWorkstationAgentFile(id, writeFileRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param writeFileRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WriteFileResponse>> updateDevWorkstationAgentFile(
                final UUID id,
                final WriteFileRequest writeFileRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevWorkstationAgentFile(id, writeFileRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationAgentFile(
                final UUID id, final String path) {
            return deleteDevWorkstationAgentFile(
                    id,
                    path,
                    DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationAgentFile(
                final UUID id,
                final String path,
                final DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions options) {
            return deleteDevWorkstationAgentFile(id, path, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationAgentFile(
                final UUID id, final String path, final RequestOptions requestOptions) {
            return deleteDevWorkstationAgentFile(
                    id,
                    path,
                    DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions.none(),
                    requestOptions);
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationAgentFile(
                final UUID id,
                final String path,
                final DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteDevWorkstationAgentFile(id, path, options, requestOptions)
                    .sendRawAsync();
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
    }
}
