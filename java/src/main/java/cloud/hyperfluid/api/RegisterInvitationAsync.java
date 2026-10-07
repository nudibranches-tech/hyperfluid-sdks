// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RegisterInvitationRequest;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code register_invitation} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegisterInvitationAsync {
    private final RegisterInvitation sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegisterInvitationAsync(RegisterInvitation sync) {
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
     * {@code POST /api/v1/invitations/{token}/register}.
     *
     * @param token the {@code token} path parameter
     * @param registerInvitationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> registerInvitation(
            final String token, final RegisterInvitationRequest registerInvitationRequest) {
        return registerInvitation(token, registerInvitationRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/invitations/{token}/register}.
     *
     * @param token the {@code token} path parameter
     * @param registerInvitationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> registerInvitation(
            final String token,
            final RegisterInvitationRequest registerInvitationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeRegisterInvitation(token, registerInvitationRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/invitations/{token}/register}.
         *
         * @param token the {@code token} path parameter
         * @param registerInvitationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> registerInvitation(
                final String token, final RegisterInvitationRequest registerInvitationRequest) {
            return registerInvitation(token, registerInvitationRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/invitations/{token}/register}.
         *
         * @param token the {@code token} path parameter
         * @param registerInvitationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> registerInvitation(
                final String token,
                final RegisterInvitationRequest registerInvitationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeRegisterInvitation(token, registerInvitationRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
