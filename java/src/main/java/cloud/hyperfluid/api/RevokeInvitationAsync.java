// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code revoke_invitation} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RevokeInvitationAsync {
    private final RevokeInvitation sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RevokeInvitationAsync(RevokeInvitation sync) {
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
     * {@code DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> revokeInvitation(
            final UUID organizationId, final UUID invitationId) {
        return revokeInvitation(organizationId, invitationId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> revokeInvitation(
            final UUID organizationId,
            final UUID invitationId,
            final RequestOptions requestOptions) {
        return sync.exchangeRevokeInvitation(organizationId, invitationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revokeInvitation(
                final UUID organizationId, final UUID invitationId) {
            return revokeInvitation(organizationId, invitationId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revokeInvitation(
                final UUID organizationId,
                final UUID invitationId,
                final RequestOptions requestOptions) {
            return sync.exchangeRevokeInvitation(organizationId, invitationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
