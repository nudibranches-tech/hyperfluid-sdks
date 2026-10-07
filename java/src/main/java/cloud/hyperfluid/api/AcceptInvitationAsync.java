// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AcceptInvitationBody;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code accept_invitation} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AcceptInvitationAsync {
    private final AcceptInvitation sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AcceptInvitationAsync(AcceptInvitation sync) {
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
     * {@code POST /api/v1/invitations/{token}/accept}.
     *
     * @param token the {@code token} path parameter
     * @param acceptInvitationBody the request body, or null
     * @return the response body, once received
     */
    public CompletableFuture<Void> acceptInvitation(
            final String token, final AcceptInvitationBody acceptInvitationBody) {
        return acceptInvitation(token, acceptInvitationBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/invitations/{token}/accept}.
     *
     * @param token the {@code token} path parameter
     * @param acceptInvitationBody the request body, or null
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> acceptInvitation(
            final String token,
            final AcceptInvitationBody acceptInvitationBody,
            final RequestOptions requestOptions) {
        return sync.exchangeAcceptInvitation(token, acceptInvitationBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/invitations/{token}/accept}.
         *
         * @param token the {@code token} path parameter
         * @param acceptInvitationBody the request body, or null
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> acceptInvitation(
                final String token, final AcceptInvitationBody acceptInvitationBody) {
            return acceptInvitation(token, acceptInvitationBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/invitations/{token}/accept}.
         *
         * @param token the {@code token} path parameter
         * @param acceptInvitationBody the request body, or null
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> acceptInvitation(
                final String token,
                final AcceptInvitationBody acceptInvitationBody,
                final RequestOptions requestOptions) {
            return sync.exchangeAcceptInvitation(token, acceptInvitationBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
