// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.LlmAsyncFileList;
import cloud.hyperfluid.models.LlmAsyncFileView;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code deferred_inference.async_files} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DeferredInferenceAsyncFilesAsync {
    private final DeferredInferenceAsyncFiles sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DeferredInferenceAsyncFilesAsync(DeferredInferenceAsyncFiles sync) {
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
     * Files of the organization: batch inputs, and the outputs and error files of finished batches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncFileList> list(final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncFileList> list(
            final UUID organizationId, final DeferredInferenceAsyncFilesListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * Files of the organization: batch inputs, and the outputs and error files of finished batches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncFileList> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, DeferredInferenceAsyncFilesListOptions.none(), requestOptions);
    }

    /**
     * Files of the organization: batch inputs, and the outputs and error files of finished batches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncFileList> list(
            final UUID organizationId,
            final DeferredInferenceAsyncFilesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * One file's metadata. Its content is downloaded through the public <code>/v1/files</code> API.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param fileId the {@code file_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncFileView> retrieve(
            final UUID organizationId, final UUID fileId) {
        return retrieve(organizationId, fileId, RequestOptions.none());
    }

    /**
     * One file's metadata. Its content is downloaded through the public <code>/v1/files</code> API.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param fileId the {@code file_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncFileView> retrieve(
            final UUID organizationId, final UUID fileId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, fileId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Files of the organization: batch inputs, and the outputs and error files of finished
         * batches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncFileList>> list(final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncFileList>> list(
                final UUID organizationId, final DeferredInferenceAsyncFilesListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * Files of the organization: batch inputs, and the outputs and error files of finished
         * batches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncFileList>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncFileList>> list(
                final UUID organizationId,
                final DeferredInferenceAsyncFilesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * One file's metadata. Its content is downloaded through the public <code>/v1/files</code>
         * API.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param fileId the {@code file_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncFileView>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncFileView>> retrieve(
                final UUID organizationId, final UUID fileId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, fileId, requestOptions).sendRawAsync();
        }
    }
}
