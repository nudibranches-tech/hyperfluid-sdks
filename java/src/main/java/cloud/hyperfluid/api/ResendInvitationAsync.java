// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.OrganizationInvitation;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code resend_invitation} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ResendInvitationAsync {
    private final ResendInvitation sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ResendInvitationAsync(ResendInvitation sync) {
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
     * {@code POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationInvitation> resendOrganizationInvitation(
            final UUID organizationId, final UUID invitationId) {
        return resendOrganizationInvitation(organizationId, invitationId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationInvitation> resendOrganizationInvitation(
            final UUID organizationId,
            final UUID invitationId,
            final RequestOptions requestOptions) {
        return sync.exchangeResendOrganizationInvitation(
                        organizationId, invitationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationInvitation>> resendOrganizationInvitation(
                final UUID organizationId, final UUID invitationId) {
            return resendOrganizationInvitation(
                    organizationId, invitationId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationInvitation>> resendOrganizationInvitation(
                final UUID organizationId,
                final UUID invitationId,
                final RequestOptions requestOptions) {
            return sync.exchangeResendOrganizationInvitation(
                            organizationId, invitationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
