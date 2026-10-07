// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AddServiceAccountAttributeRequest;
import cloud.hyperfluid.models.CreateServiceAccountCrdRequestBody;
import cloud.hyperfluid.models.DownloadServiceAccountResponse;
import cloud.hyperfluid.models.ListServiceAccountsResponseData;
import cloud.hyperfluid.models.ServiceAccount;
import cloud.hyperfluid.models.ServiceAccountAttributesResponse;
import cloud.hyperfluid.models.ServiceAccountCrdConfig;
import cloud.hyperfluid.models.SetServiceAccountAttributesRequest;
import cloud.hyperfluid.models.UpdateServiceAccountCrdRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code service_accounts} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ServiceAccountsAsync {
    private final ServiceAccounts sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ServiceAccountsAsync(ServiceAccounts sync) {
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
    public CompletableFuture<ServiceAccount> createCrd(
            final UUID organizationId,
            final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody) {
        return createCrd(organizationId, createServiceAccountCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/service-accounts/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createServiceAccountCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccount> createCrd(
            final UUID organizationId,
            final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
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
    public CompletableFuture<ServiceAccountCrdConfig> retrieveCrd(
            final UUID organizationId, final String clientId) {
        return retrieveCrd(organizationId, clientId, RequestOptions.none());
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
    public CompletableFuture<ServiceAccountCrdConfig> retrieveCrd(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, clientId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param updateServiceAccountCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountCrdConfig> updateCrd(
            final UUID organizationId,
            final String clientId,
            final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody) {
        return updateCrd(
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
    public CompletableFuture<ServiceAccountCrdConfig> updateCrd(
            final UUID organizationId,
            final String clientId,
            final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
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
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final String clientId) {
        return deleteCrd(organizationId, clientId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, clientId, requestOptions).sendAsync();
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
    public CompletableFuture<ServiceAccountCrdConfig> rotateSecretCrd(
            final UUID organizationId, final String clientId) {
        return rotateSecretCrd(organizationId, clientId, RequestOptions.none());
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
    public CompletableFuture<ServiceAccountCrdConfig> rotateSecretCrd(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return sync.exchangeRotateSecretCrd(organizationId, clientId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountAttributesResponse> listAttributes(
            final UUID organizationId, final UUID serviceAccountId) {
        return listAttributes(organizationId, serviceAccountId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountAttributesResponse> listAttributes(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return sync.exchangeListAttributes(organizationId, serviceAccountId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param setServiceAccountAttributesRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateAttributes(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest) {
        return updateAttributes(
                organizationId,
                serviceAccountId,
                setServiceAccountAttributesRequest,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param setServiceAccountAttributesRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateAttributes(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateAttributes(
                        organizationId,
                        serviceAccountId,
                        setServiceAccountAttributesRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param addServiceAccountAttributeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> createAttribute(
            final UUID organizationId,
            final UUID serviceAccountId,
            final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest) {
        return createAttribute(
                organizationId,
                serviceAccountId,
                addServiceAccountAttributeRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param addServiceAccountAttributeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> createAttribute(
            final UUID organizationId,
            final UUID serviceAccountId,
            final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateAttribute(
                        organizationId,
                        serviceAccountId,
                        addServiceAccountAttributeRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param attribute the {@code attribute} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteAttribute(
            final UUID organizationId, final UUID serviceAccountId, final String attribute) {
        return deleteAttribute(organizationId, serviceAccountId, attribute, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param attribute the {@code attribute} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteAttribute(
            final UUID organizationId,
            final UUID serviceAccountId,
            final String attribute,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteAttribute(
                        organizationId, serviceAccountId, attribute, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ListServiceAccountsResponseData> list(final UUID organizationId) {
        return list(organizationId, ServiceAccountsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ListServiceAccountsResponseData> list(
            final UUID organizationId, final ServiceAccountsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListServiceAccountsResponseData> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, ServiceAccountsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListServiceAccountsResponseData> list(
            final UUID organizationId,
            final ServiceAccountsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DownloadServiceAccountResponse> download(
            final UUID organizationId, final UUID serviceAccountId) {
        return download(organizationId, serviceAccountId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DownloadServiceAccountResponse> download(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return sync.exchangeDownload(organizationId, serviceAccountId, requestOptions).sendAsync();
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
        public CompletableFuture<ApiResponse<ServiceAccount>> createCrd(
                final UUID organizationId,
                final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody) {
            return createCrd(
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
        public CompletableFuture<ApiResponse<ServiceAccount>> createCrd(
                final UUID organizationId,
                final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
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
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> retrieveCrd(
                final UUID organizationId, final String clientId) {
            return retrieveCrd(organizationId, clientId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> retrieveCrd(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, clientId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param updateServiceAccountCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> updateCrd(
                final UUID organizationId,
                final String clientId,
                final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody) {
            return updateCrd(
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
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> updateCrd(
                final UUID organizationId,
                final String clientId,
                final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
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
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final String clientId) {
            return deleteCrd(organizationId, clientId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, clientId, requestOptions).sendRawAsync();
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
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> rotateSecretCrd(
                final UUID organizationId, final String clientId) {
            return rotateSecretCrd(organizationId, clientId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<ServiceAccountCrdConfig>> rotateSecretCrd(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return sync.exchangeRotateSecretCrd(organizationId, clientId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountAttributesResponse>> listAttributes(
                final UUID organizationId, final UUID serviceAccountId) {
            return listAttributes(organizationId, serviceAccountId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountAttributesResponse>> listAttributes(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return sync.exchangeListAttributes(organizationId, serviceAccountId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param setServiceAccountAttributesRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateAttributes(
                final UUID organizationId,
                final UUID serviceAccountId,
                final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest) {
            return updateAttributes(
                    organizationId,
                    serviceAccountId,
                    setServiceAccountAttributesRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param setServiceAccountAttributesRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateAttributes(
                final UUID organizationId,
                final UUID serviceAccountId,
                final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateAttributes(
                            organizationId,
                            serviceAccountId,
                            setServiceAccountAttributesRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param addServiceAccountAttributeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createAttribute(
                final UUID organizationId,
                final UUID serviceAccountId,
                final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest) {
            return createAttribute(
                    organizationId,
                    serviceAccountId,
                    addServiceAccountAttributeRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param addServiceAccountAttributeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createAttribute(
                final UUID organizationId,
                final UUID serviceAccountId,
                final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateAttribute(
                            organizationId,
                            serviceAccountId,
                            addServiceAccountAttributeRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param attribute the {@code attribute} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteAttribute(
                final UUID organizationId, final UUID serviceAccountId, final String attribute) {
            return deleteAttribute(
                    organizationId, serviceAccountId, attribute, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param attribute the {@code attribute} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteAttribute(
                final UUID organizationId,
                final UUID serviceAccountId,
                final String attribute,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteAttribute(
                            organizationId, serviceAccountId, attribute, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListServiceAccountsResponseData>> list(
                final UUID organizationId) {
            return list(organizationId, ServiceAccountsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListServiceAccountsResponseData>> list(
                final UUID organizationId, final ServiceAccountsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListServiceAccountsResponseData>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, ServiceAccountsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListServiceAccountsResponseData>> list(
                final UUID organizationId,
                final ServiceAccountsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DownloadServiceAccountResponse>> download(
                final UUID organizationId, final UUID serviceAccountId) {
            return download(organizationId, serviceAccountId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DownloadServiceAccountResponse>> download(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return sync.exchangeDownload(organizationId, serviceAccountId, requestOptions)
                    .sendRawAsync();
        }
    }
}
