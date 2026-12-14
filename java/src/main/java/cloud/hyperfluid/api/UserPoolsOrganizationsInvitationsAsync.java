// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.Invitation;
import cloud.hyperfluid.models.InvitationCreate;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code user_pools.organizations.invitations} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UserPoolsOrganizationsInvitationsAsync {
    private final UserPoolsOrganizationsInvitations sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UserPoolsOrganizationsInvitationsAsync(UserPoolsOrganizationsInvitations sync) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Invitation>> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        return list(organizationId, harborId, poolName, orgId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Invitation>> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, poolName, orgId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param invitationCreate the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final InvitationCreate invitationCreate) {
        return create(
                organizationId, harborId, poolName, orgId, invitationCreate, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param invitationCreate the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final InvitationCreate invitationCreate,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, poolName, orgId, invitationCreate, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String invitationId) {
        return delete(
                organizationId, harborId, poolName, orgId, invitationId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param invitationId the {@code invitation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String invitationId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(
                        organizationId, harborId, poolName, orgId, invitationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Invitation>>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return list(organizationId, harborId, poolName, orgId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Invitation>>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, poolName, orgId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param invitationCreate the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final InvitationCreate invitationCreate) {
            return create(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    invitationCreate,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param invitationCreate the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final InvitationCreate invitationCreate,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            harborId,
                            poolName,
                            orgId,
                            invitationCreate,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String invitationId) {
            return delete(
                    organizationId, harborId, poolName, orgId, invitationId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param invitationId the {@code invitation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String invitationId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(
                            organizationId, harborId, poolName, orgId, invitationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
