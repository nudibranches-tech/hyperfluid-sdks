// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DownloadServiceAccountResponse;
import cloud.hyperfluid.models.ListServiceAccountsResponseData;
import cloud.hyperfluid.models.ServiceAccountSponsor;
import cloud.hyperfluid.models.SetServiceAccountSponsorRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code service_accounts} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ServiceAccountsAsync {
    private final ServiceAccounts sync;
    private final WithRawResponse withRawResponse;

    private final ServiceAccountsAttributesAsync attributes;

    private final ServiceAccountsCrdAsync crd;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ServiceAccountsAsync(ServiceAccounts sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.attributes = new ServiceAccountsAttributesAsync(sync.attributes());

        this.crd = new ServiceAccountsCrdAsync(sync.crd());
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
     * The {@code attributes} operations.
     *
     * @return the operations
     */
    public ServiceAccountsAttributesAsync attributes() {
        return attributes;
    }

    /**
     * The {@code crd} operations.
     *
     * @return the operations
     */
    public ServiceAccountsCrdAsync crd() {
        return crd;
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountSponsor> retrieveSponsor(
            final UUID organizationId, final UUID serviceAccountId) {
        return retrieveSponsor(organizationId, serviceAccountId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountSponsor> retrieveSponsor(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSponsor(organizationId, serviceAccountId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param setServiceAccountSponsorRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountSponsor> updateSponsor(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountSponsorRequest setServiceAccountSponsorRequest) {
        return updateSponsor(
                organizationId,
                serviceAccountId,
                setServiceAccountSponsorRequest,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param setServiceAccountSponsorRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ServiceAccountSponsor> updateSponsor(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountSponsorRequest setServiceAccountSponsorRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateSponsor(
                        organizationId,
                        serviceAccountId,
                        setServiceAccountSponsorRequest,
                        requestOptions)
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
         * The {@code attributes} operations.
         *
         * @return the operations
         */
        public ServiceAccountsAttributesAsync.WithRawResponse attributes() {
            return ServiceAccountsAsync.this.attributes.withRawResponse();
        }

        /**
         * The {@code crd} operations.
         *
         * @return the operations
         */
        public ServiceAccountsCrdAsync.WithRawResponse crd() {
            return ServiceAccountsAsync.this.crd.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountSponsor>> retrieveSponsor(
                final UUID organizationId, final UUID serviceAccountId) {
            return retrieveSponsor(organizationId, serviceAccountId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountSponsor>> retrieveSponsor(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSponsor(organizationId, serviceAccountId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param setServiceAccountSponsorRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountSponsor>> updateSponsor(
                final UUID organizationId,
                final UUID serviceAccountId,
                final SetServiceAccountSponsorRequest setServiceAccountSponsorRequest) {
            return updateSponsor(
                    organizationId,
                    serviceAccountId,
                    setServiceAccountSponsorRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param setServiceAccountSponsorRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ServiceAccountSponsor>> updateSponsor(
                final UUID organizationId,
                final UUID serviceAccountId,
                final SetServiceAccountSponsorRequest setServiceAccountSponsorRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateSponsor(
                            organizationId,
                            serviceAccountId,
                            setServiceAccountSponsorRequest,
                            requestOptions)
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
