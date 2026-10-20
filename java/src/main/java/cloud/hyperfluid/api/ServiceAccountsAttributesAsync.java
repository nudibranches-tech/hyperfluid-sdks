// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AddServiceAccountAttributeRequest;
import cloud.hyperfluid.models.ServiceAccountAttributesResponse;
import cloud.hyperfluid.models.SetServiceAccountAttributesRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code service_accounts.attributes} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ServiceAccountsAttributesAsync {
    private final ServiceAccountsAttributes sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ServiceAccountsAttributesAsync(ServiceAccountsAttributes sync) {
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
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountAttributesResponse> list(
            final UUID organizationId, final UUID serviceAccountId) {
        return list(organizationId, serviceAccountId, RequestOptions.none());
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
    public CompletableFuture<ServiceAccountAttributesResponse> list(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, serviceAccountId, requestOptions).sendAsync();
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
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest) {
        return update(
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
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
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
    public CompletableFuture<Void> create(
            final UUID organizationId,
            final UUID serviceAccountId,
            final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest) {
        return create(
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
    public CompletableFuture<Void> create(
            final UUID organizationId,
            final UUID serviceAccountId,
            final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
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
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID serviceAccountId, final String attribute) {
        return delete(organizationId, serviceAccountId, attribute, RequestOptions.none());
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
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID serviceAccountId,
            final String attribute,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, serviceAccountId, attribute, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountAttributesResponse>> list(
                final UUID organizationId, final UUID serviceAccountId) {
            return list(organizationId, serviceAccountId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<ServiceAccountAttributesResponse>> list(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, serviceAccountId, requestOptions)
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
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final UUID serviceAccountId,
                final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest) {
            return update(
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
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final UUID serviceAccountId,
                final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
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
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID organizationId,
                final UUID serviceAccountId,
                final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest) {
            return create(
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
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID organizationId,
                final UUID serviceAccountId,
                final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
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
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID serviceAccountId, final String attribute) {
            return delete(organizationId, serviceAccountId, attribute, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID serviceAccountId,
                final String attribute,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, serviceAccountId, attribute, requestOptions)
                    .sendRawAsync();
        }
    }
}
