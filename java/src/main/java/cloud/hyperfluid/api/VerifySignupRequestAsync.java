// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.VerifySignupRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code verify_signup_request} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VerifySignupRequestAsync {
    private final VerifySignupRequest sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VerifySignupRequestAsync(VerifySignupRequest sync) {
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
     * Redeem the emailed 6-digit code. Errors are deliberately generic 4xx messages
     * (invalid/expired code) — never confirming or denying whether a given id/email exists beyond
     * what the caller already knows (they hold the id returned by the create call).
     *
     * @param id the {@code id} path parameter
     * @param verifySignupRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> verifySignupRequest(
            final UUID id, final VerifySignupRequestBody verifySignupRequestBody) {
        return verifySignupRequest(id, verifySignupRequestBody, RequestOptions.none());
    }

    /**
     * Redeem the emailed 6-digit code. Errors are deliberately generic 4xx messages
     * (invalid/expired code) — never confirming or denying whether a given id/email exists beyond
     * what the caller already knows (they hold the id returned by the create call).
     *
     * @param id the {@code id} path parameter
     * @param verifySignupRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> verifySignupRequest(
            final UUID id,
            final VerifySignupRequestBody verifySignupRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeVerifySignupRequest(id, verifySignupRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Redeem the emailed 6-digit code. Errors are deliberately generic 4xx messages
         * (invalid/expired code) — never confirming or denying whether a given id/email exists
         * beyond what the caller already knows (they hold the id returned by the create call).
         *
         * @param id the {@code id} path parameter
         * @param verifySignupRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> verifySignupRequest(
                final UUID id, final VerifySignupRequestBody verifySignupRequestBody) {
            return verifySignupRequest(id, verifySignupRequestBody, RequestOptions.none());
        }

        /**
         * Redeem the emailed 6-digit code. Errors are deliberately generic 4xx messages
         * (invalid/expired code) — never confirming or denying whether a given id/email exists
         * beyond what the caller already knows (they hold the id returned by the create call).
         *
         * @param id the {@code id} path parameter
         * @param verifySignupRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> verifySignupRequest(
                final UUID id,
                final VerifySignupRequestBody verifySignupRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeVerifySignupRequest(id, verifySignupRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
