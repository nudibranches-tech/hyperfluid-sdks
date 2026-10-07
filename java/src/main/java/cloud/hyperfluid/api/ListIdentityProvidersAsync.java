// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.InvitationIdentityProvider;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code list_identity_providers} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ListIdentityProvidersAsync {
    private final ListIdentityProviders sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ListIdentityProvidersAsync(ListIdentityProviders sync) {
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
     * {@code GET /api/v1/invitations/{token}/identity-providers}.
     *
     * @param token the {@code token} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<InvitationIdentityProvider>> listInvitationIdentityProviders(
            final String token) {
        return listInvitationIdentityProviders(token, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/invitations/{token}/identity-providers}.
     *
     * @param token the {@code token} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<InvitationIdentityProvider>> listInvitationIdentityProviders(
            final String token, final RequestOptions requestOptions) {
        return sync.exchangeListInvitationIdentityProviders(token, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/invitations/{token}/identity-providers}.
         *
         * @param token the {@code token} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<InvitationIdentityProvider>>>
                listInvitationIdentityProviders(final String token) {
            return listInvitationIdentityProviders(token, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/invitations/{token}/identity-providers}.
         *
         * @param token the {@code token} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<InvitationIdentityProvider>>>
                listInvitationIdentityProviders(
                        final String token, final RequestOptions requestOptions) {
            return sync.exchangeListInvitationIdentityProviders(token, requestOptions)
                    .sendRawAsync();
        }
    }
}
