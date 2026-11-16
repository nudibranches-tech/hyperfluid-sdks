// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.FileContent;
import cloud.hyperfluid.models.MoveWorkstationPathRequest;
import cloud.hyperfluid.models.WriteFileRequest;
import cloud.hyperfluid.models.WriteFileResponse;
import cloud.hyperfluid.streaming.BinaryResponse;
import cloud.hyperfluid.streaming.Upload;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_files.file} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsFilesFileAsync {
    private final DevWorkstationsFilesFile sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsFilesFileAsync(DevWorkstationsFilesFile sync) {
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
    public CompletableFuture<FileContent> retrieve(final UUID id, final String path) {
        return retrieve(
                id, path, DevWorkstationsFilesFileRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<FileContent> retrieve(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileRetrieveOptions options) {
        return retrieve(id, path, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FileContent> retrieve(
            final UUID id, final String path, final RequestOptions requestOptions) {
        return retrieve(id, path, DevWorkstationsFilesFileRetrieveOptions.none(), requestOptions);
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
    public CompletableFuture<FileContent> retrieve(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, path, options, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param writeFileRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<WriteFileResponse> update(
            final UUID id, final WriteFileRequest writeFileRequest) {
        return update(id, writeFileRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param writeFileRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WriteFileResponse> update(
            final UUID id,
            final WriteFileRequest writeFileRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, writeFileRequest, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID id, final String path) {
        return delete(
                id, path, DevWorkstationsFilesFileDeleteOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID id, final String path, final DevWorkstationsFilesFileDeleteOptions options) {
        return delete(id, path, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID id, final String path, final RequestOptions requestOptions) {
        return delete(id, path, DevWorkstationsFilesFileDeleteOptions.none(), requestOptions);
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
    public CompletableFuture<Void> delete(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileDeleteOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(id, path, options, requestOptions).sendAsync();
    }

    /**
     * Download a file, or a folder as a <code>.tar.gz</code>.
     *
     * <p>Buffered (the answer carries its <code>Content-Length</code>), under the same read
     * confinement as a file view: a symlinked file or directory that leaves the clone is refused.
     * Never served as <code>text/*</code>, so the bytes cannot run as script on the console's
     * origin.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> download(final UUID id, final String path) {
        return download(
                id, path, DevWorkstationsFilesFileDownloadOptions.none(), RequestOptions.none());
    }

    /**
     * Download a file, or a folder as a <code>.tar.gz</code>.
     *
     * <p>Buffered (the answer carries its <code>Content-Length</code>), under the same read
     * confinement as a file view: a symlinked file or directory that leaves the clone is refused.
     * Never served as <code>text/*</code>, so the bytes cannot run as script on the console's
     * origin.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> download(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileDownloadOptions options) {
        return download(id, path, options, RequestOptions.none());
    }

    /**
     * Download a file, or a folder as a <code>.tar.gz</code>.
     *
     * <p>Buffered (the answer carries its <code>Content-Length</code>), under the same read
     * confinement as a file view: a symlinked file or directory that leaves the clone is refused.
     * Never served as <code>text/*</code>, so the bytes cannot run as script on the console's
     * origin.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> download(
            final UUID id, final String path, final RequestOptions requestOptions) {
        return download(id, path, DevWorkstationsFilesFileDownloadOptions.none(), requestOptions);
    }

    /**
     * Download a file, or a folder as a <code>.tar.gz</code>.
     *
     * <p>Buffered (the answer carries its <code>Content-Length</code>), under the same read
     * confinement as a file view: a symlinked file or directory that leaves the clone is refused.
     * Never served as <code>text/*</code>, so the bytes cannot run as script on the console's
     * origin.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> download(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileDownloadOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDownload(id, path, options, requestOptions).sendAsync();
    }

    /**
     * Rename or move a file or folder, inside one clone or into another.
     *
     * @param id the {@code id} path parameter
     * @param moveWorkstationPathRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> move(
            final UUID id, final MoveWorkstationPathRequest moveWorkstationPathRequest) {
        return move(id, moveWorkstationPathRequest, RequestOptions.none());
    }

    /**
     * Rename or move a file or folder, inside one clone or into another.
     *
     * @param id the {@code id} path parameter
     * @param moveWorkstationPathRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> move(
            final UUID id,
            final MoveWorkstationPathRequest moveWorkstationPathRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeMove(id, moveWorkstationPathRequest, requestOptions).sendAsync();
    }

    /**
     * Upload one file into a clone, streamed.
     *
     * <p>Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin closes): the
     * body streams into a temp file whose sha256 is computed on the way, then a stdin-less exec
     * verifies it, applies the same confinement and conflict rules as a create or a save, and moves
     * it into place.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<WriteFileResponse> upload(
            final UUID id, final String path, final Upload body) {
        return upload(
                id,
                path,
                body,
                DevWorkstationsFilesFileUploadOptions.none(),
                RequestOptions.none());
    }

    /**
     * Upload one file into a clone, streamed.
     *
     * <p>Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin closes): the
     * body streams into a temp file whose sha256 is computed on the way, then a stdin-less exec
     * verifies it, applies the same confinement and conflict rules as a create or a save, and moves
     * it into place.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param body the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<WriteFileResponse> upload(
            final UUID id,
            final String path,
            final Upload body,
            final DevWorkstationsFilesFileUploadOptions options) {
        return upload(id, path, body, options, RequestOptions.none());
    }

    /**
     * Upload one file into a clone, streamed.
     *
     * <p>Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin closes): the
     * body streams into a temp file whose sha256 is computed on the way, then a stdin-less exec
     * verifies it, applies the same confinement and conflict rules as a create or a save, and moves
     * it into place.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WriteFileResponse> upload(
            final UUID id,
            final String path,
            final Upload body,
            final RequestOptions requestOptions) {
        return upload(id, path, body, DevWorkstationsFilesFileUploadOptions.none(), requestOptions);
    }

    /**
     * Upload one file into a clone, streamed.
     *
     * <p>Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin closes): the
     * body streams into a temp file whose sha256 is computed on the way, then a stdin-less exec
     * verifies it, applies the same confinement and conflict rules as a create or a save, and moves
     * it into place.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param body the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WriteFileResponse> upload(
            final UUID id,
            final String path,
            final Upload body,
            final DevWorkstationsFilesFileUploadOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUpload(id, path, body, options, requestOptions).sendAsync();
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
        public CompletableFuture<ApiResponse<FileContent>> retrieve(
                final UUID id, final String path) {
            return retrieve(
                    id,
                    path,
                    DevWorkstationsFilesFileRetrieveOptions.none(),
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
        public CompletableFuture<ApiResponse<FileContent>> retrieve(
                final UUID id,
                final String path,
                final DevWorkstationsFilesFileRetrieveOptions options) {
            return retrieve(id, path, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileContent>> retrieve(
                final UUID id, final String path, final RequestOptions requestOptions) {
            return retrieve(
                    id, path, DevWorkstationsFilesFileRetrieveOptions.none(), requestOptions);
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
        public CompletableFuture<ApiResponse<FileContent>> retrieve(
                final UUID id,
                final String path,
                final DevWorkstationsFilesFileRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, path, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param writeFileRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WriteFileResponse>> update(
                final UUID id, final WriteFileRequest writeFileRequest) {
            return update(id, writeFileRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param writeFileRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WriteFileResponse>> update(
                final UUID id,
                final WriteFileRequest writeFileRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, writeFileRequest, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID id, final String path) {
            return delete(
                    id, path, DevWorkstationsFilesFileDeleteOptions.none(), RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID id,
                final String path,
                final DevWorkstationsFilesFileDeleteOptions options) {
            return delete(id, path, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID id, final String path, final RequestOptions requestOptions) {
            return delete(id, path, DevWorkstationsFilesFileDeleteOptions.none(), requestOptions);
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
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID id,
                final String path,
                final DevWorkstationsFilesFileDeleteOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(id, path, options, requestOptions).sendRawAsync();
        }

        /**
         * Download a file, or a folder as a <code>.tar.gz</code>.
         *
         * <p>Buffered (the answer carries its <code>Content-Length</code>), under the same read
         * confinement as a file view: a symlinked file or directory that leaves the clone is
         * refused. Never served as <code>text/*</code>, so the bytes cannot run as script on the
         * console's origin.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> download(
                final UUID id, final String path) {
            return download(
                    id,
                    path,
                    DevWorkstationsFilesFileDownloadOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Download a file, or a folder as a <code>.tar.gz</code>.
         *
         * <p>Buffered (the answer carries its <code>Content-Length</code>), under the same read
         * confinement as a file view: a symlinked file or directory that leaves the clone is
         * refused. Never served as <code>text/*</code>, so the bytes cannot run as script on the
         * console's origin.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> download(
                final UUID id,
                final String path,
                final DevWorkstationsFilesFileDownloadOptions options) {
            return download(id, path, options, RequestOptions.none());
        }

        /**
         * Download a file, or a folder as a <code>.tar.gz</code>.
         *
         * <p>Buffered (the answer carries its <code>Content-Length</code>), under the same read
         * confinement as a file view: a symlinked file or directory that leaves the clone is
         * refused. Never served as <code>text/*</code>, so the bytes cannot run as script on the
         * console's origin.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> download(
                final UUID id, final String path, final RequestOptions requestOptions) {
            return download(
                    id, path, DevWorkstationsFilesFileDownloadOptions.none(), requestOptions);
        }

        /**
         * Download a file, or a folder as a <code>.tar.gz</code>.
         *
         * <p>Buffered (the answer carries its <code>Content-Length</code>), under the same read
         * confinement as a file view: a symlinked file or directory that leaves the clone is
         * refused. Never served as <code>text/*</code>, so the bytes cannot run as script on the
         * console's origin.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> download(
                final UUID id,
                final String path,
                final DevWorkstationsFilesFileDownloadOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDownload(id, path, options, requestOptions).sendRawAsync();
        }

        /**
         * Rename or move a file or folder, inside one clone or into another.
         *
         * @param id the {@code id} path parameter
         * @param moveWorkstationPathRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> move(
                final UUID id, final MoveWorkstationPathRequest moveWorkstationPathRequest) {
            return move(id, moveWorkstationPathRequest, RequestOptions.none());
        }

        /**
         * Rename or move a file or folder, inside one clone or into another.
         *
         * @param id the {@code id} path parameter
         * @param moveWorkstationPathRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> move(
                final UUID id,
                final MoveWorkstationPathRequest moveWorkstationPathRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeMove(id, moveWorkstationPathRequest, requestOptions).sendRawAsync();
        }

        /**
         * Upload one file into a clone, streamed.
         *
         * <p>Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin closes):
         * the body streams into a temp file whose sha256 is computed on the way, then a stdin-less
         * exec verifies it, applies the same confinement and conflict rules as a create or a save,
         * and moves it into place.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param body the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WriteFileResponse>> upload(
                final UUID id, final String path, final Upload body) {
            return upload(
                    id,
                    path,
                    body,
                    DevWorkstationsFilesFileUploadOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Upload one file into a clone, streamed.
         *
         * <p>Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin closes):
         * the body streams into a temp file whose sha256 is computed on the way, then a stdin-less
         * exec verifies it, applies the same confinement and conflict rules as a create or a save,
         * and moves it into place.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param body the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WriteFileResponse>> upload(
                final UUID id,
                final String path,
                final Upload body,
                final DevWorkstationsFilesFileUploadOptions options) {
            return upload(id, path, body, options, RequestOptions.none());
        }

        /**
         * Upload one file into a clone, streamed.
         *
         * <p>Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin closes):
         * the body streams into a temp file whose sha256 is computed on the way, then a stdin-less
         * exec verifies it, applies the same confinement and conflict rules as a create or a save,
         * and moves it into place.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WriteFileResponse>> upload(
                final UUID id,
                final String path,
                final Upload body,
                final RequestOptions requestOptions) {
            return upload(
                    id, path, body, DevWorkstationsFilesFileUploadOptions.none(), requestOptions);
        }

        /**
         * Upload one file into a clone, streamed.
         *
         * <p>Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin closes):
         * the body streams into a temp file whose sha256 is computed on the way, then a stdin-less
         * exec verifies it, applies the same confinement and conflict rules as a create or a save,
         * and moves it into place.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param body the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WriteFileResponse>> upload(
                final UUID id,
                final String path,
                final Upload body,
                final DevWorkstationsFilesFileUploadOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUpload(id, path, body, options, requestOptions).sendRawAsync();
        }
    }
}
