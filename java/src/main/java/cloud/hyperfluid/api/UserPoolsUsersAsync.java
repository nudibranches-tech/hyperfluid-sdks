// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PagePoolUser;
import cloud.hyperfluid.models.PoolUser;
import cloud.hyperfluid.models.UserInvite;
import cloud.hyperfluid.models.UserUpdate;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code user_pools.users} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UserPoolsUsersAsync {
    private final UserPoolsUsers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UserPoolsUsersAsync(UserPoolsUsers sync) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PagePoolUser> list(
            final UUID organizationId, final UUID harborId, final String poolName) {
        return list(
                organizationId,
                harborId,
                poolName,
                UserPoolsUsersListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PagePoolUser> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsUsersListOptions options) {
        return list(organizationId, harborId, poolName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PagePoolUser> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return list(
                organizationId,
                harborId,
                poolName,
                UserPoolsUsersListOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PagePoolUser> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsUsersListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, poolName, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userInvite the request body
     * @return the response body, once received
     */
    public CompletableFuture<PoolUser> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserInvite userInvite) {
        return create(organizationId, harborId, poolName, userInvite, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userInvite the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PoolUser> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserInvite userInvite,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, harborId, poolName, userInvite, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId) {
        return delete(organizationId, harborId, poolName, userId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, poolName, userId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @param userUpdate the request body
     * @return the response body, once received
     */
    public CompletableFuture<PoolUser> update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final UserUpdate userUpdate) {
        return update(
                organizationId, harborId, poolName, userId, userUpdate, RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @param userUpdate the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PoolUser> update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final UserUpdate userUpdate,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, poolName, userId, userUpdate, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> passwordReset(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId) {
        return passwordReset(organizationId, harborId, poolName, userId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> passwordReset(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String userId,
            final RequestOptions requestOptions) {
        return sync.exchangePasswordReset(
                        organizationId, harborId, poolName, userId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PagePoolUser>> list(
                final UUID organizationId, final UUID harborId, final String poolName) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsUsersListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PagePoolUser>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsUsersListOptions options) {
            return list(organizationId, harborId, poolName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PagePoolUser>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsUsersListOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PagePoolUser>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsUsersListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, poolName, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userInvite the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PoolUser>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserInvite userInvite) {
            return create(organizationId, harborId, poolName, userInvite, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userInvite the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PoolUser>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserInvite userInvite,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, poolName, userInvite, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId) {
            return delete(organizationId, harborId, poolName, userId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, poolName, userId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @param userUpdate the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PoolUser>> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId,
                final UserUpdate userUpdate) {
            return update(
                    organizationId, harborId, poolName, userId, userUpdate, RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @param userUpdate the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PoolUser>> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId,
                final UserUpdate userUpdate,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, harborId, poolName, userId, userUpdate, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> passwordReset(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId) {
            return passwordReset(organizationId, harborId, poolName, userId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> passwordReset(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String userId,
                final RequestOptions requestOptions) {
            return sync.exchangePasswordReset(
                            organizationId, harborId, poolName, userId, requestOptions)
                    .sendRawAsync();
        }
    }
}
