// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateUserPoolClientRequest;
import cloud.hyperfluid.models.UpdateUserPoolClientRequest;
import cloud.hyperfluid.models.UserPoolClientCredentials;
import cloud.hyperfluid.models.UserPoolClientView;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code user_pools.clients} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UserPoolsClientsAsync {
    private final UserPoolsClients sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UserPoolsClientsAsync(UserPoolsClients sync) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<UserPoolClientView>> list(
            final UUID organizationId, final UUID harborId, final String poolName) {
        return list(organizationId, harborId, poolName, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<UserPoolClientView>> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, poolName, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param createUserPoolClientRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolClientView> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final CreateUserPoolClientRequest createUserPoolClientRequest) {
        return create(
                organizationId,
                harborId,
                poolName,
                createUserPoolClientRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param createUserPoolClientRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolClientView> create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final CreateUserPoolClientRequest createUserPoolClientRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId,
                        harborId,
                        poolName,
                        createUserPoolClientRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName) {
        return delete(organizationId, harborId, poolName, clientName, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, poolName, clientName, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     * @param updateUserPoolClientRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolClientView> update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final UpdateUserPoolClientRequest updateUserPoolClientRequest) {
        return update(
                organizationId,
                harborId,
                poolName,
                clientName,
                updateUserPoolClientRequest,
                RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     * @param updateUserPoolClientRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolClientView> update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final UpdateUserPoolClientRequest updateUserPoolClientRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId,
                        harborId,
                        poolName,
                        clientName,
                        updateUserPoolClientRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolClientCredentials> listCredentials(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName) {
        return listCredentials(
                organizationId, harborId, poolName, clientName, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UserPoolClientCredentials> listCredentials(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final RequestOptions requestOptions) {
        return sync.exchangeListCredentials(
                        organizationId, harborId, poolName, clientName, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> rotateSecret(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName) {
        return rotateSecret(organizationId, harborId, poolName, clientName, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> rotateSecret(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final RequestOptions requestOptions) {
        return sync.exchangeRotateSecret(
                        organizationId, harborId, poolName, clientName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<UserPoolClientView>>> list(
                final UUID organizationId, final UUID harborId, final String poolName) {
            return list(organizationId, harborId, poolName, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<UserPoolClientView>>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, poolName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param createUserPoolClientRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolClientView>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final CreateUserPoolClientRequest createUserPoolClientRequest) {
            return create(
                    organizationId,
                    harborId,
                    poolName,
                    createUserPoolClientRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param createUserPoolClientRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolClientView>> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final CreateUserPoolClientRequest createUserPoolClientRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            harborId,
                            poolName,
                            createUserPoolClientRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName) {
            return delete(organizationId, harborId, poolName, clientName, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(
                            organizationId, harborId, poolName, clientName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @param updateUserPoolClientRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolClientView>> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName,
                final UpdateUserPoolClientRequest updateUserPoolClientRequest) {
            return update(
                    organizationId,
                    harborId,
                    poolName,
                    clientName,
                    updateUserPoolClientRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @param updateUserPoolClientRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolClientView>> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName,
                final UpdateUserPoolClientRequest updateUserPoolClientRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            poolName,
                            clientName,
                            updateUserPoolClientRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolClientCredentials>> listCredentials(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName) {
            return listCredentials(
                    organizationId, harborId, poolName, clientName, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserPoolClientCredentials>> listCredentials(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName,
                final RequestOptions requestOptions) {
            return sync.exchangeListCredentials(
                            organizationId, harborId, poolName, clientName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> rotateSecret(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName) {
            return rotateSecret(
                    organizationId, harborId, poolName, clientName, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> rotateSecret(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName,
                final RequestOptions requestOptions) {
            return sync.exchangeRotateSecret(
                            organizationId, harborId, poolName, clientName, requestOptions)
                    .sendRawAsync();
        }
    }
}
