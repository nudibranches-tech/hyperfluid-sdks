// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.InvitationAccessView;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code get_invitation_access} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class GetInvitationAccessAsync {
    private final GetInvitationAccess sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public GetInvitationAccessAsync(GetInvitationAccess sync) {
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
     * What an invitation will give, whole: every environment of every role, with its id, name and
     * slug, and every group. A legacy invitation shows its <code>role_id</code> as one
     * organization-wide row.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<InvitationAccessView> retrieveOrganizationInvitationAccess(
            final UUID organizationId, final UUID invitationId) {
        return retrieveOrganizationInvitationAccess(
                organizationId, invitationId, RequestOptions.none());
    }

    /**
     * What an invitation will give, whole: every environment of every role, with its id, name and
     * slug, and every group. A legacy invitation shows its <code>role_id</code> as one
     * organization-wide row.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InvitationAccessView> retrieveOrganizationInvitationAccess(
            final UUID organizationId,
            final UUID invitationId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationInvitationAccess(
                        organizationId, invitationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What an invitation will give, whole: every environment of every role, with its id, name
         * and slug, and every group. A legacy invitation shows its <code>role_id</code> as one
         * organization-wide row.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvitationAccessView>>
                retrieveOrganizationInvitationAccess(
                        final UUID organizationId, final UUID invitationId) {
            return retrieveOrganizationInvitationAccess(
                    organizationId, invitationId, RequestOptions.none());
        }

        /**
         * What an invitation will give, whole: every environment of every role, with its id, name
         * and slug, and every group. A legacy invitation shows its <code>role_id</code> as one
         * organization-wide row.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvitationAccessView>>
                retrieveOrganizationInvitationAccess(
                        final UUID organizationId,
                        final UUID invitationId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationInvitationAccess(
                            organizationId, invitationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
