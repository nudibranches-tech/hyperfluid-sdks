// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CustomerOrganization;
import cloud.hyperfluid.models.CustomerOrganizationUpdate;
import cloud.hyperfluid.models.OrganizationConnectionSpec;
import cloud.hyperfluid.models.OrganizationCreate;
import cloud.hyperfluid.models.PageCustomerOrganization;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code user_pools.organizations} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UserPoolsOrganizationsAsync {
    private final UserPoolsOrganizations sync;
    private final WithRawResponse withRawResponse;

    private final UserPoolsOrganizationsInvitationsAsync invitations;

    private final UserPoolsOrganizationsMembersAsync members;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UserPoolsOrganizationsAsync(UserPoolsOrganizations sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.invitations = new UserPoolsOrganizationsInvitationsAsync(sync.invitations());

        this.members = new UserPoolsOrganizationsMembersAsync(sync.members());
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
     * The {@code invitations} operations.
     *
     * @return the operations
     */
    public UserPoolsOrganizationsInvitationsAsync invitations() {
        return invitations;
    }

    /**
     * The {@code members} operations.
     *
     * @return the operations
     */
    public UserPoolsOrganizationsMembersAsync members() {
        return members;
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PageCustomerOrganization> list(
            final UUID organizationId, final UUID harborId, final String poolName) {
        return list(
                organizationId,
                harborId,
                poolName,
                UserPoolsOrganizationsListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PageCustomerOrganization> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsOrganizationsListOptions options) {
        return list(organizationId, harborId, poolName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PageCustomerOrganization> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return list(
                organizationId,
                harborId,
                poolName,
                UserPoolsOrganizationsListOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PageCustomerOrganization> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final UserPoolsOrganizationsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, poolName, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param organizationCreate the request body
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final OrganizationCreate organizationCreate) {
        return create(
                organizationId, harborId, poolName, organizationCreate, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param organizationCreate the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final OrganizationCreate organizationCreate,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, poolName, organizationCreate, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        return retrieve(organizationId, harborId, poolName, orgId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, poolName, orgId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        return delete(organizationId, harborId, poolName, orgId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, poolName, orgId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param customerOrganizationUpdate the request body
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final CustomerOrganizationUpdate customerOrganizationUpdate) {
        return update(
                organizationId,
                harborId,
                poolName,
                orgId,
                customerOrganizationUpdate,
                RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param customerOrganizationUpdate the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final CustomerOrganizationUpdate customerOrganizationUpdate,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId,
                        harborId,
                        poolName,
                        orgId,
                        customerOrganizationUpdate,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param organizationConnectionSpec the request body
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> updateConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final OrganizationConnectionSpec organizationConnectionSpec) {
        return updateConnection(
                organizationId,
                harborId,
                poolName,
                orgId,
                organizationConnectionSpec,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param organizationConnectionSpec the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> updateConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final OrganizationConnectionSpec organizationConnectionSpec,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateConnection(
                        organizationId,
                        harborId,
                        poolName,
                        orgId,
                        organizationConnectionSpec,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> deleteConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId) {
        return deleteConnection(organizationId, harborId, poolName, orgId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> deleteConnection(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteConnection(
                        organizationId, harborId, poolName, orgId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param domain the {@code domain} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> verifyDomain(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String domain) {
        return verifyDomain(
                organizationId, harborId, poolName, orgId, domain, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param orgId the {@code org_id} path parameter
     * @param domain the {@code domain} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerOrganization> verifyDomain(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String orgId,
            final String domain,
            final RequestOptions requestOptions) {
        return sync.exchangeVerifyDomain(
                        organizationId, harborId, poolName, orgId, domain, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code invitations} operations.
         *
         * @return the operations
         */
        public UserPoolsOrganizationsInvitationsAsync.WithRawResponse invitations() {
            return UserPoolsOrganizationsAsync.this.invitations.withRawResponse();
        }

        /**
         * The {@code members} operations.
         *
         * @return the operations
         */
        public UserPoolsOrganizationsMembersAsync.WithRawResponse members() {
            return UserPoolsOrganizationsAsync.this.members.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PageCustomerOrganization>> list(
                final UUID organizationId, final UUID harborId, final String poolName) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsOrganizationsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PageCustomerOrganization>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsOrganizationsListOptions options) {
            return list(organizationId, harborId, poolName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PageCustomerOrganization>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    harborId,
                    poolName,
                    UserPoolsOrganizationsListOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PageCustomerOrganization>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final UserPoolsOrganizationsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, poolName, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param organizationCreate the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final OrganizationCreate organizationCreate) {
            return create(
                    organizationId, harborId, poolName, organizationCreate, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param organizationCreate the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final OrganizationCreate organizationCreate,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, poolName, organizationCreate, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return retrieve(organizationId, harborId, poolName, orgId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, poolName, orgId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return delete(organizationId, harborId, poolName, orgId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, poolName, orgId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param customerOrganizationUpdate the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final CustomerOrganizationUpdate customerOrganizationUpdate) {
            return update(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    customerOrganizationUpdate,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param customerOrganizationUpdate the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final CustomerOrganizationUpdate customerOrganizationUpdate,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            poolName,
                            orgId,
                            customerOrganizationUpdate,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param organizationConnectionSpec the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> updateConnection(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final OrganizationConnectionSpec organizationConnectionSpec) {
            return updateConnection(
                    organizationId,
                    harborId,
                    poolName,
                    orgId,
                    organizationConnectionSpec,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param organizationConnectionSpec the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> updateConnection(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final OrganizationConnectionSpec organizationConnectionSpec,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateConnection(
                            organizationId,
                            harborId,
                            poolName,
                            orgId,
                            organizationConnectionSpec,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> deleteConnection(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId) {
            return deleteConnection(
                    organizationId, harborId, poolName, orgId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> deleteConnection(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteConnection(
                            organizationId, harborId, poolName, orgId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param domain the {@code domain} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> verifyDomain(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String domain) {
            return verifyDomain(
                    organizationId, harborId, poolName, orgId, domain, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param orgId the {@code org_id} path parameter
         * @param domain the {@code domain} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerOrganization>> verifyDomain(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String orgId,
                final String domain,
                final RequestOptions requestOptions) {
            return sync.exchangeVerifyDomain(
                            organizationId, harborId, poolName, orgId, domain, requestOptions)
                    .sendRawAsync();
        }
    }
}
