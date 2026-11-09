// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.InvitationLink;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code create_invitation_link} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CreateInvitationLinkAsync {
    private final CreateInvitationLink sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CreateInvitationLinkAsync(CreateInvitationLink sync) {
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
     * Mint a shareable link for an existing invitation, for an invitee who can't receive the email.
     * Nothing is sent. The invitation gets a new token, so any link emailed or copied before stops
     * working.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<InvitationLink> createInvitationLink(
            final UUID organizationId, final UUID invitationId) {
        return createInvitationLink(organizationId, invitationId, RequestOptions.none());
    }

    /**
     * Mint a shareable link for an existing invitation, for an invitee who can't receive the email.
     * Nothing is sent. The invitation gets a new token, so any link emailed or copied before stops
     * working.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InvitationLink> createInvitationLink(
            final UUID organizationId,
            final UUID invitationId,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateInvitationLink(organizationId, invitationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Mint a shareable link for an existing invitation, for an invitee who can't receive the
         * email. Nothing is sent. The invitation gets a new token, so any link emailed or copied
         * before stops working.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvitationLink>> createInvitationLink(
                final UUID organizationId, final UUID invitationId) {
            return createInvitationLink(organizationId, invitationId, RequestOptions.none());
        }

        /**
         * Mint a shareable link for an existing invitation, for an invitee who can't receive the
         * email. Nothing is sent. The invitation gets a new token, so any link emailed or copied
         * before stops working.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvitationLink>> createInvitationLink(
                final UUID organizationId,
                final UUID invitationId,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateInvitationLink(organizationId, invitationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
