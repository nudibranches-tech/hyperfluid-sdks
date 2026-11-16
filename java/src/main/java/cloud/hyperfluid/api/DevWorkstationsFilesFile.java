// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.FileContent;
import cloud.hyperfluid.models.MoveWorkstationPathRequest;
import cloud.hyperfluid.models.WriteFileRequest;
import cloud.hyperfluid.models.WriteFileResponse;
import cloud.hyperfluid.streaming.BinaryResponse;
import cloud.hyperfluid.streaming.Upload;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_files.file} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsFilesFile {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsFilesFile(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @return the response body
     */
    public FileContent retrieve(final UUID id, final String path) {
        return retrieve(
                id, path, DevWorkstationsFilesFileRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public FileContent retrieve(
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
     * @return the response body
     */
    public FileContent retrieve(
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
     * @return the response body
     */
    public FileContent retrieve(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileRetrieveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(id, path, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FileContent> exchangeRetrieve(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileRetrieveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/file");
        url.addQueryParameter("path", path);
        String value2 = options.repo().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repo", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(FileContent.class);
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param writeFileRequest the request body
     * @return the response body
     */
    public WriteFileResponse update(final UUID id, final WriteFileRequest writeFileRequest) {
        return update(id, writeFileRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param writeFileRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WriteFileResponse update(
            final UUID id,
            final WriteFileRequest writeFileRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(id, writeFileRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WriteFileResponse> exchangeUpdate(
            final UUID id,
            final WriteFileRequest writeFileRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(writeFileRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/file")
                        .build();
        return client.call("PUT", url)
                .json(writeFileRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(WriteFileResponse.class);
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     */
    public void delete(final UUID id, final String path) {
        delete(id, path, DevWorkstationsFilesFileDeleteOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     */
    public void delete(
            final UUID id, final String path, final DevWorkstationsFilesFileDeleteOptions options) {
        delete(id, path, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID id, final String path, final RequestOptions requestOptions) {
        delete(id, path, DevWorkstationsFilesFileDeleteOptions.none(), requestOptions);
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param path the {@code path} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileDeleteOptions options,
            final RequestOptions requestOptions) {
        exchangeDelete(id, path, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileDeleteOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/file");
        url.addQueryParameter("path", path);
        String value2 = options.repo().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repo", value2);
        }
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse download(final UUID id, final String path) {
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse download(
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse download(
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse download(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileDownloadOptions options,
            final RequestOptions requestOptions) {
        return exchangeDownload(id, path, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BinaryResponse> exchangeDownload(
            final UUID id,
            final String path,
            final DevWorkstationsFilesFileDownloadOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/file/download");
        url.addQueryParameter("path", path);
        String value2 = options.repo().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repo", value2);
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "413",
                        "429",
                        "504")
                .options(requestOptions)
                .returningBinary();
    }

    /**
     * Rename or move a file or folder, inside one clone or into another.
     *
     * @param id the {@code id} path parameter
     * @param moveWorkstationPathRequest the request body
     */
    public void move(final UUID id, final MoveWorkstationPathRequest moveWorkstationPathRequest) {
        move(id, moveWorkstationPathRequest, RequestOptions.none());
    }

    /**
     * Rename or move a file or folder, inside one clone or into another.
     *
     * @param id the {@code id} path parameter
     * @param moveWorkstationPathRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void move(
            final UUID id,
            final MoveWorkstationPathRequest moveWorkstationPathRequest,
            final RequestOptions requestOptions) {
        exchangeMove(id, moveWorkstationPathRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeMove(
            final UUID id,
            final MoveWorkstationPathRequest moveWorkstationPathRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(moveWorkstationPathRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/file/move")
                        .build();
        return client.call("POST", url)
                .json(moveWorkstationPathRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "504")
                .options(requestOptions)
                .returningNothing();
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
     * @return the response body
     */
    public WriteFileResponse upload(final UUID id, final String path, final Upload body) {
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
     * @return the response body
     */
    public WriteFileResponse upload(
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
     * @return the response body
     */
    public WriteFileResponse upload(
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
     * @return the response body
     */
    public WriteFileResponse upload(
            final UUID id,
            final String path,
            final Upload body,
            final DevWorkstationsFilesFileUploadOptions options,
            final RequestOptions requestOptions) {
        return exchangeUpload(id, path, body, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WriteFileResponse> exchangeUpload(
            final UUID id,
            final String path,
            final Upload body,
            final DevWorkstationsFilesFileUploadOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(body, "body");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/file/upload");
        url.addQueryParameter("path", path);
        String value2 = options.repo().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repo", value2);
        }
        Boolean value3 = options.overwrite().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("overwrite", Utils.serializeQueryParam(value3));
        }
        return client.call("POST", url.build())
                .body(body.toRequestBody("application/octet-stream"))
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "408",
                        "409",
                        "413",
                        "429",
                        "504")
                .options(requestOptions)
                .returning(WriteFileResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<FileContent> retrieve(final UUID id, final String path) {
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
         * @return the status, headers and body
         */
        public ApiResponse<FileContent> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<FileContent> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<FileContent> retrieve(
                final UUID id,
                final String path,
                final DevWorkstationsFilesFileRetrieveOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsFilesFile.this
                    .exchangeRetrieve(id, path, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param writeFileRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<WriteFileResponse> update(
                final UUID id, final WriteFileRequest writeFileRequest) {
            return update(id, writeFileRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param writeFileRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WriteFileResponse> update(
                final UUID id,
                final WriteFileRequest writeFileRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsFilesFile.this
                    .exchangeUpdate(id, writeFileRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID id, final String path) {
            return delete(
                    id, path, DevWorkstationsFilesFileDeleteOptions.none(), RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param path the {@code path} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID id,
                final String path,
                final DevWorkstationsFilesFileDeleteOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsFilesFile.this
                    .exchangeDelete(id, path, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> download(final UUID id, final String path) {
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> download(
                final UUID id,
                final String path,
                final DevWorkstationsFilesFileDownloadOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsFilesFile.this
                    .exchangeDownload(id, path, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Rename or move a file or folder, inside one clone or into another.
         *
         * @param id the {@code id} path parameter
         * @param moveWorkstationPathRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> move(
                final UUID id, final MoveWorkstationPathRequest moveWorkstationPathRequest) {
            return move(id, moveWorkstationPathRequest, RequestOptions.none());
        }

        /**
         * Rename or move a file or folder, inside one clone or into another.
         *
         * @param id the {@code id} path parameter
         * @param moveWorkstationPathRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> move(
                final UUID id,
                final MoveWorkstationPathRequest moveWorkstationPathRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsFilesFile.this
                    .exchangeMove(id, moveWorkstationPathRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<WriteFileResponse> upload(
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
         * @return the status, headers and body
         */
        public ApiResponse<WriteFileResponse> upload(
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
         * @return the status, headers and body
         */
        public ApiResponse<WriteFileResponse> upload(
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
         * @return the status, headers and body
         */
        public ApiResponse<WriteFileResponse> upload(
                final UUID id,
                final String path,
                final Upload body,
                final DevWorkstationsFilesFileUploadOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsFilesFile.this
                    .exchangeUpload(id, path, body, options, requestOptions)
                    .sendRaw();
        }
    }
}
