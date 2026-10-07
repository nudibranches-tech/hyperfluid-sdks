// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.FileContent;
import cloud.hyperfluid.models.WriteFileRequest;
import cloud.hyperfluid.models.WriteFileResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_files} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DevWorkstationsFiles {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsFiles(HyperfluidHttpClient client) {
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
    public FileContent retrieveDevWorkstationAgentFile(final UUID id, final String path) {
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
     * @return the response body
     */
    public FileContent retrieveDevWorkstationAgentFile(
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
     * @return the response body
     */
    public FileContent retrieveDevWorkstationAgentFile(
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
     * @return the response body
     */
    public FileContent retrieveDevWorkstationAgentFile(
            final UUID id,
            final String path,
            final DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveDevWorkstationAgentFile(id, path, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FileContent> exchangeRetrieveDevWorkstationAgentFile(
            final UUID id,
            final String path,
            final DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options,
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
    public WriteFileResponse updateDevWorkstationAgentFile(
            final UUID id, final WriteFileRequest writeFileRequest) {
        return updateDevWorkstationAgentFile(id, writeFileRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/file}.
     *
     * @param id the {@code id} path parameter
     * @param writeFileRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WriteFileResponse updateDevWorkstationAgentFile(
            final UUID id,
            final WriteFileRequest writeFileRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDevWorkstationAgentFile(id, writeFileRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WriteFileResponse> exchangeUpdateDevWorkstationAgentFile(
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
        public ApiResponse<FileContent> retrieveDevWorkstationAgentFile(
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
         * @return the status, headers and body
         */
        public ApiResponse<FileContent> retrieveDevWorkstationAgentFile(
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
         * @return the status, headers and body
         */
        public ApiResponse<FileContent> retrieveDevWorkstationAgentFile(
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
         * @return the status, headers and body
         */
        public ApiResponse<FileContent> retrieveDevWorkstationAgentFile(
                final UUID id,
                final String path,
                final DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsFiles.this
                    .exchangeRetrieveDevWorkstationAgentFile(id, path, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param writeFileRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<WriteFileResponse> updateDevWorkstationAgentFile(
                final UUID id, final WriteFileRequest writeFileRequest) {
            return updateDevWorkstationAgentFile(id, writeFileRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/file}.
         *
         * @param id the {@code id} path parameter
         * @param writeFileRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WriteFileResponse> updateDevWorkstationAgentFile(
                final UUID id,
                final WriteFileRequest writeFileRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsFiles.this
                    .exchangeUpdateDevWorkstationAgentFile(id, writeFileRequest, requestOptions)
                    .sendRaw();
        }
    }
}
