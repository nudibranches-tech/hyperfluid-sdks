// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.MemberAdd;
import cloud.hyperfluid.models.MemberRoles;
import cloud.hyperfluid.models.PageMember;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code user_pools.organizations.members} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UserPoolsOrganizationsMembersAsync {
    private final UserPoolsOrganizationsMembers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UserPoolsOrganizationsMembersAsync(UserPoolsOrganizationsMembers sync) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PageMember> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        return list(
                organizationId,
                harborId,
                poolName,
                orgId,
                UserPoolsOrganizationsMembersListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PageMember> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final UserPoolsOrganizationsMembersListOptions options) {
        return list(organizationId, harborId, poolName, orgId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PageMember> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        return list(
                organizationId,
                harborId,
                poolName,
                orgId,
                UserPoolsOrganizationsMembersListOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PageMember> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final UserPoolsOrganizationsMembersListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, poolName, orgId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param memberAdd the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final MemberAdd memberAdd) {
        return create(organizationId, harborId, poolName, orgId, memberAdd, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param memberAdd the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final MemberAdd memberAdd,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, poolName, orgId, memberAdd, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId) {
        return delete(organizationId, harborId, poolName, orgId, userId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(
                        organizationId, harborId, poolName, orgId, userId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param memberRoles the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateRoles(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId,
            final MemberRoles memberRoles) {
        return updateRoles(
                organizationId,
                harborId,
                poolName,
                orgId,
                userId,
                memberRoles,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param memberRoles the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateRoles(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String userId,
            final MemberRoles memberRoles,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateRoles(
                        organizationId,
                        harborId,
                        poolName,
                        orgId,
                        userId,
                        memberRoles,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PageMember>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    UserPoolsOrganizationsMembersListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PageMember>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final UserPoolsOrganizationsMembersListOptions options) {
            return list(organizationId, harborId, poolName, orgId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PageMember>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    UserPoolsOrganizationsMembersListOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PageMember>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final UserPoolsOrganizationsMembersListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(
                            organizationId, harborId, poolName, orgId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param memberAdd the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final MemberAdd memberAdd) {
            return create(
                    organizationId, harborId, poolName, orgId, memberAdd, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param memberAdd the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final MemberAdd memberAdd,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, poolName, orgId, memberAdd, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String userId) {
            return delete(organizationId, harborId, poolName, orgId, userId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String userId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(
                            organizationId, harborId, poolName, orgId, userId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param memberRoles the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateRoles(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String userId,
                final MemberRoles memberRoles) {
            return updateRoles(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    userId,
                    memberRoles,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param memberRoles the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateRoles(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String userId,
                final MemberRoles memberRoles,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateRoles(
                            organizationId,
                            harborId,
                            poolName,
                            orgId,
                            userId,
                            memberRoles,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
