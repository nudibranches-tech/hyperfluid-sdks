// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.InvitationAccessRequest;
import cloud.hyperfluid.models.UpdatedInvitationAccess;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code update_invitation_access} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UpdateInvitationAccessAsync {
    private final UpdateInvitationAccess sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UpdateInvitationAccessAsync(UpdateInvitationAccess sync) {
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
     * Replaces the whole access of a pending invitation. Rows that stay keep their author; removing
     * a row is always allowed, adding one needs the rights to give it. A legacy invitation becomes
     * explicit: the list sent is all it will give from then on.
     *
     * <p>Widening a <code>link</code> invitation (a row, an environment or a group added) replaces
     * its token: the old link stops working, and <code>invite_url</code> carries the new one when
     * the editor may hand out every row, otherwise it is <code>null</code> and <code>token_rotated
     * </code> is true.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param invitationAccessRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<UpdatedInvitationAccess> updateOrganizationInvitationAccess(
            final UUID organizationId,
            final UUID invitationId,
            final InvitationAccessRequest invitationAccessRequest) {
        return updateOrganizationInvitationAccess(
                organizationId, invitationId, invitationAccessRequest, RequestOptions.none());
    }

    /**
     * Replaces the whole access of a pending invitation. Rows that stay keep their author; removing
     * a row is always allowed, adding one needs the rights to give it. A legacy invitation becomes
     * explicit: the list sent is all it will give from then on.
     *
     * <p>Widening a <code>link</code> invitation (a row, an environment or a group added) replaces
     * its token: the old link stops working, and <code>invite_url</code> carries the new one when
     * the editor may hand out every row, otherwise it is <code>null</code> and <code>token_rotated
     * </code> is true.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param invitationAccessRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UpdatedInvitationAccess> updateOrganizationInvitationAccess(
            final UUID organizationId,
            final UUID invitationId,
            final InvitationAccessRequest invitationAccessRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationInvitationAccess(
                        organizationId, invitationId, invitationAccessRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Replaces the whole access of a pending invitation. Rows that stay keep their author;
         * removing a row is always allowed, adding one needs the rights to give it. A legacy
         * invitation becomes explicit: the list sent is all it will give from then on.
         *
         * <p>Widening a <code>link</code> invitation (a row, an environment or a group added)
         * replaces its token: the old link stops working, and <code>invite_url</code> carries the
         * new one when the editor may hand out every row, otherwise it is <code>null</code> and
         * <code>token_rotated</code> is true.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param invitationAccessRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UpdatedInvitationAccess>>
                updateOrganizationInvitationAccess(
                        final UUID organizationId,
                        final UUID invitationId,
                        final InvitationAccessRequest invitationAccessRequest) {
            return updateOrganizationInvitationAccess(
                    organizationId, invitationId, invitationAccessRequest, RequestOptions.none());
        }

        /**
         * Replaces the whole access of a pending invitation. Rows that stay keep their author;
         * removing a row is always allowed, adding one needs the rights to give it. A legacy
         * invitation becomes explicit: the list sent is all it will give from then on.
         *
         * <p>Widening a <code>link</code> invitation (a row, an environment or a group added)
         * replaces its token: the old link stops working, and <code>invite_url</code> carries the
         * new one when the editor may hand out every row, otherwise it is <code>null</code> and
         * <code>token_rotated</code> is true.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param invitationAccessRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UpdatedInvitationAccess>>
                updateOrganizationInvitationAccess(
                        final UUID organizationId,
                        final UUID invitationId,
                        final InvitationAccessRequest invitationAccessRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationInvitationAccess(
                            organizationId, invitationId, invitationAccessRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
