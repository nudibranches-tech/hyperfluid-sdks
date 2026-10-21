// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateServiceAccountCrdRequestBody;
import cloud.hyperfluid.models.ServiceAccount;
import cloud.hyperfluid.models.ServiceAccountCrdConfig;
import cloud.hyperfluid.models.UpdateServiceAccountCrdRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code service_accounts.crd} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ServiceAccountsCrdAsync {
    private final ServiceAccountsCrd sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ServiceAccountsCrdAsync(ServiceAccountsCrd sync) {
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
     * {@code POST /api/v1/organizations/{organization_id}/service-accounts/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createServiceAccountCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccount> create(
            final UUID organizationId,
            final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody) {
        return create(organizationId, createServiceAccountCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/service-accounts/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createServiceAccountCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccount> create(
            final UUID organizationId,
            final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, createServiceAccountCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Read the Keycloak-client settings of a service account.
     *
     * <p>These live on the <code>ServiceAccount</code> CRD, not in the console database: the
     * database row holds identity and credential location, the CRD holds the desired client
     * configuration the operator reconciles into Keycloak.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountCrdConfig> retrieve(
            final UUID organizationId, final String clientId) {
        return retrieve(organizationId, clientId, RequestOptions.none());
    }

    /**
     * Read the Keycloak-client settings of a service account.
     *
     * <p>These live on the <code>ServiceAccount</code> CRD, not in the console database: the
     * database row holds identity and credential location, the CRD holds the desired client
     * configuration the operator reconciles into Keycloak.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountCrdConfig> retrieve(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, clientId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param updateServiceAccountCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountCrdConfig> update(
            final UUID organizationId,
            final String clientId,
            final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody) {
        return update(
                organizationId,
                clientId,
                updateServiceAccountCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param updateServiceAccountCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountCrdConfig> update(
            final UUID organizationId,
            final String clientId,
            final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId,
                        clientId,
                        updateServiceAccountCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final String clientId) {
        return delete(organizationId, clientId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, clientId, requestOptions).sendAsync();
    }

    /**
     * Request a new Keycloak client secret for a service account.
     *
     * <p>Records the request on the CRD and returns immediately — the operator does the rotation
     * and republishes the credentials to the secret store. Poll the client configuration endpoint
     * and wait for <code>secret_rotation_pending</code> to clear before downloading the new
     * credentials.
     *
     * <p>The previous secret stops working as soon as the operator applies this, so every consumer
     * has to be handed the new one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountCrdConfig> rotateSecret(
            final UUID organizationId, final String clientId) {
        return rotateSecret(organizationId, clientId, RequestOptions.none());
    }

    /**
     * Request a new Keycloak client secret for a service account.
     *
     * <p>Records the request on the CRD and returns immediately — the operator does the rotation
     * and republishes the credentials to the secret store. Poll the client configuration endpoint
     * and wait for <code>secret_rotation_pending</code> to clear before downloading the new
     * credentials.
     *
     * <p>The previous secret stops working as soon as the operator applies this, so every consumer
     * has to be handed the new one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountCrdConfig> rotateSecret(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return sync.exchangeRotateSecret(organizationId, clientId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/organizations/{organization_id}/service-accounts/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createServiceAccountCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccount>> create(
                final UUID organizationId,
                final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody) {
            return create(
                    organizationId, createServiceAccountCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/service-accounts/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createServiceAccountCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccount>> create(
                final UUID organizationId,
                final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, createServiceAccountCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Read the Keycloak-client settings of a service account.
         *
         * <p>These live on the <code>ServiceAccount</code> CRD, not in the console database: the
         * database row holds identity and credential location, the CRD holds the desired client
         * configuration the operator reconciles into Keycloak.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> retrieve(
                final UUID organizationId, final String clientId) {
            return retrieve(organizationId, clientId, RequestOptions.none());
        }

        /**
         * Read the Keycloak-client settings of a service account.
         *
         * <p>These live on the <code>ServiceAccount</code> CRD, not in the console database: the
         * database row holds identity and credential location, the CRD holds the desired client
         * configuration the operator reconciles into Keycloak.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> retrieve(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, clientId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param updateServiceAccountCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> update(
                final UUID organizationId,
                final String clientId,
                final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody) {
            return update(
                    organizationId,
                    clientId,
                    updateServiceAccountCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param updateServiceAccountCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> update(
                final UUID organizationId,
                final String clientId,
                final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            clientId,
                            updateServiceAccountCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final String clientId) {
            return delete(organizationId, clientId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, clientId, requestOptions).sendRawAsync();
        }

        /**
         * Request a new Keycloak client secret for a service account.
         *
         * <p>Records the request on the CRD and returns immediately — the operator does the
         * rotation and republishes the credentials to the secret store. Poll the client
         * configuration endpoint and wait for <code>secret_rotation_pending</code> to clear before
         * downloading the new credentials.
         *
         * <p>The previous secret stops working as soon as the operator applies this, so every
         * consumer has to be handed the new one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> rotateSecret(
                final UUID organizationId, final String clientId) {
            return rotateSecret(organizationId, clientId, RequestOptions.none());
        }

        /**
         * Request a new Keycloak client secret for a service account.
         *
         * <p>Records the request on the CRD and returns immediately — the operator does the
         * rotation and republishes the credentials to the secret store. Poll the client
         * configuration endpoint and wait for <code>secret_rotation_pending</code> to clear before
         * downloading the new credentials.
         *
         * <p>The previous secret stops working as soon as the operator applies this, so every
         * consumer has to be handed the new one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> rotateSecret(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return sync.exchangeRotateSecret(organizationId, clientId, requestOptions)
                    .sendRawAsync();
        }
    }
}
