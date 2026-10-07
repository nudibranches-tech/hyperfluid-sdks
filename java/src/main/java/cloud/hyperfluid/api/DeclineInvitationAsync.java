// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code decline_invitation} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DeclineInvitationAsync {
    private final DeclineInvitation sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DeclineInvitationAsync(DeclineInvitation sync) {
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
     * {@code POST /api/v1/invitations/{token}/decline}.
     *
     * @param token the {@code token} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> declineInvitation(final String token) {
        return declineInvitation(token, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/invitations/{token}/decline}.
     *
     * @param token the {@code token} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> declineInvitation(
            final String token, final RequestOptions requestOptions) {
        return sync.exchangeDeclineInvitation(token, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/invitations/{token}/decline}.
         *
         * @param token the {@code token} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> declineInvitation(final String token) {
            return declineInvitation(token, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/invitations/{token}/decline}.
         *
         * @param token the {@code token} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> declineInvitation(
                final String token, final RequestOptions requestOptions) {
            return sync.exchangeDeclineInvitation(token, requestOptions).sendRawAsync();
        }
    }
}
