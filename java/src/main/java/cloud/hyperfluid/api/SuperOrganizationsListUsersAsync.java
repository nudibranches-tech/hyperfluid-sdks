// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.UserWithRoles;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code super_organizations_list_users} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SuperOrganizationsListUsersAsync {
    private final SuperOrganizationsListUsers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SuperOrganizationsListUsersAsync(SuperOrganizationsListUsers sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<UserWithRoles>> listOrganizationUsers(final UUID organizationId) {
        return listOrganizationUsers(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<UserWithRoles>> listOrganizationUsers(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationUsers(organizationId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<UserWithRoles>>> listOrganizationUsers(
                final UUID organizationId) {
            return listOrganizationUsers(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<UserWithRoles>>> listOrganizationUsers(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationUsers(organizationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
