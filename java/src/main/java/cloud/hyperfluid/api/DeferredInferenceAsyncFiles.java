// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.LlmAsyncFileList;
import cloud.hyperfluid.models.LlmAsyncFilePurpose;
import cloud.hyperfluid.models.LlmAsyncFileView;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code deferred_inference.async_files} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class DeferredInferenceAsyncFiles {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DeferredInferenceAsyncFiles(HyperfluidHttpClient client) {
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
     * Files of the organization: batch inputs, and the outputs and error files of finished batches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public LlmAsyncFileList list(final UUID organizationId) {
        return list(
                organizationId,
                DeferredInferenceAsyncFilesListOptions.none(),
                RequestOptions.none());
    }

    /**
     * Files of the organization: batch inputs, and the outputs and error files of finished batches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public LlmAsyncFileList list(
            final UUID organizationId, final DeferredInferenceAsyncFilesListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * Files of the organization: batch inputs, and the outputs and error files of finished batches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LlmAsyncFileList list(final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, DeferredInferenceAsyncFilesListOptions.none(), requestOptions);
    }

    /**
     * Files of the organization: batch inputs, and the outputs and error files of finished batches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LlmAsyncFileList list(
            final UUID organizationId,
            final DeferredInferenceAsyncFilesListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LlmAsyncFileList> exchangeList(
            final UUID organizationId,
            final DeferredInferenceAsyncFilesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("sapience/async-files");
        LlmAsyncFilePurpose value1 = options.purpose().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("purpose", Utils.serializeQueryParam(value1));
        }
        UUID value2 = options.after().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("after", Utils.serializeQueryParam(value2));
        }
        Integer value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(LlmAsyncFileList.class);
    }

    /**
     * One file's metadata. Its content is downloaded through the public <code>/v1/files</code> API.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param fileId the {@code file_id} path parameter
     * @return the response body
     */
    public LlmAsyncFileView retrieve(final UUID organizationId, final UUID fileId) {
        return retrieve(organizationId, fileId, RequestOptions.none());
    }

    /**
     * One file's metadata. Its content is downloaded through the public <code>/v1/files</code> API.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param fileId the {@code file_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LlmAsyncFileView retrieve(
            final UUID organizationId, final UUID fileId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, fileId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LlmAsyncFileView> exchangeRetrieve(
            final UUID organizationId, final UUID fileId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(fileId, "file_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("sapience/async-files")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "file_id",
                                        Utils.encodePathParam("file_id", fileId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(LlmAsyncFileView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Files of the organization: batch inputs, and the outputs and error files of finished
         * batches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncFileList> list(final UUID organizationId) {
            return list(
                    organizationId,
                    DeferredInferenceAsyncFilesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Files of the organization: batch inputs, and the outputs and error files of finished
         * batches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncFileList> list(
                final UUID organizationId, final DeferredInferenceAsyncFilesListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * Files of the organization: batch inputs, and the outputs and error files of finished
         * batches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncFileList> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(
                    organizationId, DeferredInferenceAsyncFilesListOptions.none(), requestOptions);
        }

        /**
         * Files of the organization: batch inputs, and the outputs and error files of finished
         * batches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncFileList> list(
                final UUID organizationId,
                final DeferredInferenceAsyncFilesListOptions options,
                final RequestOptions requestOptions) {
            return DeferredInferenceAsyncFiles.this
                    .exchangeList(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * One file's metadata. Its content is downloaded through the public <code>/v1/files</code>
         * API.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param fileId the {@code file_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncFileView> retrieve(
                final UUID organizationId, final UUID fileId) {
            return retrieve(organizationId, fileId, RequestOptions.none());
        }

        /**
         * One file's metadata. Its content is downloaded through the public <code>/v1/files</code>
         * API.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param fileId the {@code file_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncFileView> retrieve(
                final UUID organizationId, final UUID fileId, final RequestOptions requestOptions) {
            return DeferredInferenceAsyncFiles.this
                    .exchangeRetrieve(organizationId, fileId, requestOptions)
                    .sendRaw();
        }
    }
}
