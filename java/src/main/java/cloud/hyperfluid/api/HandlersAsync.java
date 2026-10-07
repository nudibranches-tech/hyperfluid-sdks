// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AddUser;
import cloud.hyperfluid.models.CreateUser;
import cloud.hyperfluid.models.User;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code handlers} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class HandlersAsync {
    private final Handlers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public HandlersAsync(Handlers sync) {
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
     * {@code DELETE /api/v1/data-containers/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainer(final UUID dataContainerId) {
        return deleteDataContainer(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainer(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDataContainer(dataContainerId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param addUser the request body
     * @return the response body, once received
     */
    public CompletableFuture<User> createOrganizationUser(
            final UUID organizationId, final AddUser addUser) {
        return createOrganizationUser(organizationId, addUser, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param addUser the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<User> createOrganizationUser(
            final UUID organizationId, final AddUser addUser, final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationUser(organizationId, addUser, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationUser(
            final UUID organizationId, final UUID userId) {
        return deleteOrganizationUser(organizationId, userId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationUser(
            final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationUser(organizationId, userId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/users}.
     *
     * @param createUser the request body
     * @return the response body, once received
     */
    public CompletableFuture<User> createUser(final CreateUser createUser) {
        return createUser(createUser, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/users}.
     *
     * @param createUser the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<User> createUser(
            final CreateUser createUser, final RequestOptions requestOptions) {
        return sync.exchangeCreateUser(createUser, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainer(
                final UUID dataContainerId) {
            return deleteDataContainer(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainer(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDataContainer(dataContainerId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param addUser the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<User>> createOrganizationUser(
                final UUID organizationId, final AddUser addUser) {
            return createOrganizationUser(organizationId, addUser, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param addUser the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<User>> createOrganizationUser(
                final UUID organizationId,
                final AddUser addUser,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationUser(organizationId, addUser, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationUser(
                final UUID organizationId, final UUID userId) {
            return deleteOrganizationUser(organizationId, userId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationUser(
                final UUID organizationId, final UUID userId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationUser(organizationId, userId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/users}.
         *
         * @param createUser the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<User>> createUser(final CreateUser createUser) {
            return createUser(createUser, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/users}.
         *
         * @param createUser the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<User>> createUser(
                final CreateUser createUser, final RequestOptions requestOptions) {
            return sync.exchangeCreateUser(createUser, requestOptions).sendRawAsync();
        }
    }
}
