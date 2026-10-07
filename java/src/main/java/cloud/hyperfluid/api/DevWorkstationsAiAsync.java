// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AiEditRequest;
import cloud.hyperfluid.models.AiEditResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_ai} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAiAsync {
    private final DevWorkstationsAi sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAiAsync(DevWorkstationsAi sync) {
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
     * {@code POST /api/dev/workstations/{id}/ai/edit}.
     *
     * @param id the {@code id} path parameter
     * @param aiEditRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<AiEditResponse> editDevWorkstation(
            final UUID id, final AiEditRequest aiEditRequest) {
        return editDevWorkstation(id, aiEditRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/ai/edit}.
     *
     * @param id the {@code id} path parameter
     * @param aiEditRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiEditResponse> editDevWorkstation(
            final UUID id, final AiEditRequest aiEditRequest, final RequestOptions requestOptions) {
        return sync.exchangeEditDevWorkstation(id, aiEditRequest, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/dev/workstations/{id}/ai/edit}.
         *
         * @param id the {@code id} path parameter
         * @param aiEditRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiEditResponse>> editDevWorkstation(
                final UUID id, final AiEditRequest aiEditRequest) {
            return editDevWorkstation(id, aiEditRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/ai/edit}.
         *
         * @param id the {@code id} path parameter
         * @param aiEditRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiEditResponse>> editDevWorkstation(
                final UUID id,
                final AiEditRequest aiEditRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeEditDevWorkstation(id, aiEditRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
