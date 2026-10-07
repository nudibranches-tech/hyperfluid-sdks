// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateInvitationRequest;
import cloud.hyperfluid.models.OrganizationInvitation;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code create_invitation} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CreateInvitationAsync {
    private final CreateInvitation sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CreateInvitationAsync(CreateInvitation sync) {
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
     * {@code POST /api/v1/organizations/{organization_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createInvitationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationInvitation> createOrganizationInvitation(
            final UUID organizationId, final CreateInvitationRequest createInvitationRequest) {
        return createOrganizationInvitation(
                organizationId, createInvitationRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createInvitationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationInvitation> createOrganizationInvitation(
            final UUID organizationId,
            final CreateInvitationRequest createInvitationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationInvitation(
                        organizationId, createInvitationRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/organizations/{organization_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createInvitationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationInvitation>> createOrganizationInvitation(
                final UUID organizationId, final CreateInvitationRequest createInvitationRequest) {
            return createOrganizationInvitation(
                    organizationId, createInvitationRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createInvitationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationInvitation>> createOrganizationInvitation(
                final UUID organizationId,
                final CreateInvitationRequest createInvitationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationInvitation(
                            organizationId, createInvitationRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
