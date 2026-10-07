// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AuthorizePreviewResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_preview_proxy} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsPreviewProxyAsync {
    private final DevWorkstationsPreviewProxy sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsPreviewProxyAsync(DevWorkstationsPreviewProxy sync) {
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
     * {@code POST /api/dev/workstations/{id}/preview-authorize/{port}}.
     *
     * @param id the {@code id} path parameter
     * @param port the {@code port} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AuthorizePreviewResponse> authorizePreview(
            final UUID id, final Integer port) {
        return authorizePreview(id, port, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/preview-authorize/{port}}.
     *
     * @param id the {@code id} path parameter
     * @param port the {@code port} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AuthorizePreviewResponse> authorizePreview(
            final UUID id, final Integer port, final RequestOptions requestOptions) {
        return sync.exchangeAuthorizePreview(id, port, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/dev/workstations/{id}/preview-authorize/{port}}.
         *
         * @param id the {@code id} path parameter
         * @param port the {@code port} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AuthorizePreviewResponse>> authorizePreview(
                final UUID id, final Integer port) {
            return authorizePreview(id, port, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/preview-authorize/{port}}.
         *
         * @param id the {@code id} path parameter
         * @param port the {@code port} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AuthorizePreviewResponse>> authorizePreview(
                final UUID id, final Integer port, final RequestOptions requestOptions) {
            return sync.exchangeAuthorizePreview(id, port, requestOptions).sendRawAsync();
        }
    }
}
