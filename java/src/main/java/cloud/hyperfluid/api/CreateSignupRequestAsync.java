// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateSignupRequestBody;
import cloud.hyperfluid.models.CreateSignupRequestResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code create_signup_request} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CreateSignupRequestAsync {
    private final CreateSignupRequest sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CreateSignupRequestAsync(CreateSignupRequest sync) {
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
     * Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit email verification
     * code; the id returned here is used by <code>/signup-requests/{id}/verify</code>.
     *
     * @param createSignupRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<CreateSignupRequestResponse> createSignupRequest(
            final CreateSignupRequestBody createSignupRequestBody) {
        return createSignupRequest(createSignupRequestBody, RequestOptions.none());
    }

    /**
     * Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit email verification
     * code; the id returned here is used by <code>/signup-requests/{id}/verify</code>.
     *
     * @param createSignupRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreateSignupRequestResponse> createSignupRequest(
            final CreateSignupRequestBody createSignupRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateSignupRequest(createSignupRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit email
         * verification code; the id returned here is used by <code>/signup-requests/{id}/verify
         * </code>.
         *
         * @param createSignupRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateSignupRequestResponse>> createSignupRequest(
                final CreateSignupRequestBody createSignupRequestBody) {
            return createSignupRequest(createSignupRequestBody, RequestOptions.none());
        }

        /**
         * Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit email
         * verification code; the id returned here is used by <code>/signup-requests/{id}/verify
         * </code>.
         *
         * @param createSignupRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateSignupRequestResponse>> createSignupRequest(
                final CreateSignupRequestBody createSignupRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateSignupRequest(createSignupRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
