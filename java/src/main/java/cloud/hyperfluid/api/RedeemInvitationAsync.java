// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code redeem_invitation} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RedeemInvitationAsync {
    private final RedeemInvitation sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RedeemInvitationAsync(RedeemInvitation sync) {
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
     * {@code POST /api/v1/invitations/{token}/redeem}.
     *
     * @param token the {@code token} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> redeemInvitation(final String token) {
        return redeemInvitation(token, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/invitations/{token}/redeem}.
     *
     * @param token the {@code token} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> redeemInvitation(
            final String token, final RequestOptions requestOptions) {
        return sync.exchangeRedeemInvitation(token, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/invitations/{token}/redeem}.
         *
         * @param token the {@code token} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> redeemInvitation(final String token) {
            return redeemInvitation(token, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/invitations/{token}/redeem}.
         *
         * @param token the {@code token} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> redeemInvitation(
                final String token, final RequestOptions requestOptions) {
            return sync.exchangeRedeemInvitation(token, requestOptions).sendRawAsync();
        }
    }
}
