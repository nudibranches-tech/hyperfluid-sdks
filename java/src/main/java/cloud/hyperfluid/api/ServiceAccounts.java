// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DownloadServiceAccountResponse;
import cloud.hyperfluid.models.ListServiceAccountsResponseData;
import cloud.hyperfluid.models.ServiceAccountSponsor;
import cloud.hyperfluid.models.SetServiceAccountSponsorRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code service_accounts} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ServiceAccounts {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final ServiceAccountsAttributes attributes;

    private final ServiceAccountsCrd crd;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ServiceAccounts(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.attributes = new ServiceAccountsAttributes(client);

        this.crd = new ServiceAccountsCrd(client);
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
    public ServiceAccountsAttributes attributes() {
        return attributes;
    }

    /**
     * The {@code crd} operations.
     *
     * @return the operations
     */
    public ServiceAccountsCrd crd() {
        return crd;
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body
     */
    public ServiceAccountSponsor retrieveSponsor(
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
     * @return the response body
     */
    public ServiceAccountSponsor retrieveSponsor(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveSponsor(organizationId, serviceAccountId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountSponsor> exchangeRetrieveSponsor(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("service-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "service_account_id",
                                        Utils.encodePathParam(
                                                "service_account_id",
                                                serviceAccountId,
                                                "simple",
                                                false)))
                        .addPathSegments("sponsor")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ServiceAccountSponsor.class);
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param setServiceAccountSponsorRequest the request body
     * @return the response body
     */
    public ServiceAccountSponsor updateSponsor(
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
     * @return the response body
     */
    public ServiceAccountSponsor updateSponsor(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountSponsorRequest setServiceAccountSponsorRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateSponsor(
                        organizationId,
                        serviceAccountId,
                        setServiceAccountSponsorRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountSponsor> exchangeUpdateSponsor(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountSponsorRequest setServiceAccountSponsorRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
        Objects.requireNonNull(setServiceAccountSponsorRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("service-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "service_account_id",
                                        Utils.encodePathParam(
                                                "service_account_id",
                                                serviceAccountId,
                                                "simple",
                                                false)))
                        .addPathSegments("sponsor")
                        .build();
        return client.call("PUT", url)
                .json(setServiceAccountSponsorRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "422")
                .options(requestOptions)
                .returning(ServiceAccountSponsor.class);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ListServiceAccountsResponseData list(final UUID organizationId) {
        return list(organizationId, ServiceAccountsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ListServiceAccountsResponseData list(
            final UUID organizationId, final ServiceAccountsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListServiceAccountsResponseData list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, ServiceAccountsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListServiceAccountsResponseData list(
            final UUID organizationId,
            final ServiceAccountsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListServiceAccountsResponseData> exchangeList(
            final UUID organizationId,
            final ServiceAccountsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("service-accounts");
        String value1 = options.name().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("name", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ListServiceAccountsResponseData.class);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body
     */
    public DownloadServiceAccountResponse download(
            final UUID organizationId, final UUID serviceAccountId) {
        return download(organizationId, serviceAccountId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DownloadServiceAccountResponse download(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return exchangeDownload(organizationId, serviceAccountId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DownloadServiceAccountResponse> exchangeDownload(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("service-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "service_account_id",
                                        Utils.encodePathParam(
                                                "service_account_id",
                                                serviceAccountId,
                                                "simple",
                                                false)))
                        .addPathSegments("download")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(DownloadServiceAccountResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code attributes} operations.
         *
         * @return the operations
         */
        public ServiceAccountsAttributes.WithRawResponse attributes() {
            return ServiceAccounts.this.attributes.withRawResponse();
        }

        /**
         * The {@code crd} operations.
         *
         * @return the operations
         */
        public ServiceAccountsCrd.WithRawResponse crd() {
            return ServiceAccounts.this.crd.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountSponsor> retrieveSponsor(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountSponsor> retrieveSponsor(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeRetrieveSponsor(organizationId, serviceAccountId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param setServiceAccountSponsorRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountSponsor> updateSponsor(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountSponsor> updateSponsor(
                final UUID organizationId,
                final UUID serviceAccountId,
                final SetServiceAccountSponsorRequest setServiceAccountSponsorRequest,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeUpdateSponsor(
                            organizationId,
                            serviceAccountId,
                            setServiceAccountSponsorRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListServiceAccountsResponseData> list(final UUID organizationId) {
            return list(organizationId, ServiceAccountsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ListServiceAccountsResponseData> list(
                final UUID organizationId, final ServiceAccountsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListServiceAccountsResponseData> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, ServiceAccountsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/service-accounts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListServiceAccountsResponseData> list(
                final UUID organizationId,
                final ServiceAccountsListOptions options,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeList(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DownloadServiceAccountResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<DownloadServiceAccountResponse> download(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeDownload(organizationId, serviceAccountId, requestOptions)
                    .sendRaw();
        }
    }
}
