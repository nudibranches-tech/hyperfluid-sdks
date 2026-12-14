// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateUserPoolRequest;
import cloud.hyperfluid.models.PoolActivityEvent;
import cloud.hyperfluid.models.PoolSummary;
import cloud.hyperfluid.models.UserPoolPolicy;
import cloud.hyperfluid.models.UserPoolSpec;
import cloud.hyperfluid.models.UserPoolView;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code user_pools} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UserPoolsAsync {
    private final UserPools sync;
    private final WithRawResponse withRawResponse;

    private final UserPoolsClientsAsync clients;

    private final UserPoolsOrganizationsAsync organizations;

    private final UserPoolsUsersAsync users;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UserPoolsAsync(UserPools sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.clients = new UserPoolsClientsAsync(sync.clients());

        this.organizations = new UserPoolsOrganizationsAsync(sync.organizations());

        this.users = new UserPoolsUsersAsync(sync.users());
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
     * The {@code clients} operations.
     *
     * @return the operations
     */
    public UserPoolsClientsAsync clients() {
        return clients;
    }

    /**
     * The {@code organizations} operations.
     *
     * @return the operations
     */
    public UserPoolsOrganizationsAsync organizations() {
        return organizations;
    }

    /**
     * The {@code users} operations.
     *
     * @return the operations
     */
    public UserPoolsUsersAsync users() {
        return users;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolPolicy> retrieveOrganizationHarborUserPoolPolicy(
            final UUID organizationId, final UUID harborId) {
        return retrieveOrganizationHarborUserPoolPolicy(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolPolicy> retrieveOrganizationHarborUserPoolPolicy(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborUserPoolPolicy(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<UserPoolView>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<UserPoolView>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createUserPoolRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolView> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateUserPoolRequest createUserPoolRequest) {
        return create(organizationId, harborId, createUserPoolRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createUserPoolRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolView> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateUserPoolRequest createUserPoolRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, harborId, createUserPoolRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolView> retrieve(
            final UUID organizationId, final UUID harborId, final String poolName) {
        return retrieve(organizationId, harborId, poolName, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolView> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, poolName, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userPoolSpec the request body
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolView> update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolSpec userPoolSpec) {
        return update(organizationId, harborId, poolName, userPoolSpec, RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param userPoolSpec the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolView> update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolSpec userPoolSpec,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, harborId, poolName, userPoolSpec, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final String poolName) {
        return delete(organizationId, harborId, poolName, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, poolName, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PoolActivityEvent>> listActivity(
            final UUID organizationId, final UUID harborId, final String poolName) {
        return listActivity(
                organizationId,
                harborId,
                poolName,
                UserPoolsListActivityOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<PoolActivityEvent>> listActivity(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsListActivityOptions options) {
        return listActivity(organizationId, harborId, poolName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PoolActivityEvent>> listActivity(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return listActivity(
                organizationId,
                harborId,
                poolName,
                UserPoolsListActivityOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PoolActivityEvent>> listActivity(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsListActivityOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListActivity(
                        organizationId, harborId, poolName, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PoolSummary> retrieveSummary(
            final UUID organizationId, final UUID harborId, final String poolName) {
        return retrieveSummary(organizationId, harborId, poolName, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PoolSummary> retrieveSummary(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSummary(organizationId, harborId, poolName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code clients} operations.
         *
         * @return the operations
         */
        public UserPoolsClientsAsync.WithRawResponse clients() {
            return UserPoolsAsync.this.clients.withRawResponse();
        }

        /**
         * The {@code organizations} operations.
         *
         * @return the operations
         */
        public UserPoolsOrganizationsAsync.WithRawResponse organizations() {
            return UserPoolsAsync.this.organizations.withRawResponse();
        }

        /**
         * The {@code users} operations.
         *
         * @return the operations
         */
        public UserPoolsUsersAsync.WithRawResponse users() {
            return UserPoolsAsync.this.users.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolPolicy>>
                retrieveOrganizationHarborUserPoolPolicy(
                        final UUID organizationId, final UUID harborId) {
            return retrieveOrganizationHarborUserPoolPolicy(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolPolicy>>
                retrieveOrganizationHarborUserPoolPolicy(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborUserPoolPolicy(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<UserPoolView>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<UserPoolView>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createUserPoolRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolView>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateUserPoolRequest createUserPoolRequest) {
            return create(organizationId, harborId, createUserPoolRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createUserPoolRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolView>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateUserPoolRequest createUserPoolRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, createUserPoolRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolView>> retrieve(
                final UUID organizationId, final UUID harborId, final String poolName) {
            return retrieve(organizationId, harborId, poolName, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolView>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, poolName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userPoolSpec the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolView>> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolSpec userPoolSpec) {
            return update(organizationId, harborId, poolName, userPoolSpec, RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param userPoolSpec the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolView>> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolSpec userPoolSpec,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, harborId, poolName, userPoolSpec, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final String poolName) {
            return delete(organizationId, harborId, poolName, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, poolName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PoolActivityEvent>>> listActivity(
                final UUID organizationId, final UUID harborId, final String poolName) {
            return listActivity(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsListActivityOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PoolActivityEvent>>> listActivity(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsListActivityOptions options) {
            return listActivity(organizationId, harborId, poolName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PoolActivityEvent>>> listActivity(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return listActivity(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsListActivityOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PoolActivityEvent>>> listActivity(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsListActivityOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListActivity(
                            organizationId, harborId, poolName, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PoolSummary>> retrieveSummary(
                final UUID organizationId, final UUID harborId, final String poolName) {
            return retrieveSummary(organizationId, harborId, poolName, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PoolSummary>> retrieveSummary(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSummary(organizationId, harborId, poolName, requestOptions)
                    .sendRawAsync();
        }
    }
}
