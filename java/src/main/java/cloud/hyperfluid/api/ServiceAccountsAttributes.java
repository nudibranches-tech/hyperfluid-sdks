// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AddServiceAccountAttributeRequest;
import cloud.hyperfluid.models.ServiceAccountAttributesResponse;
import cloud.hyperfluid.models.SetServiceAccountAttributesRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code service_accounts.attributes} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class ServiceAccountsAttributes {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ServiceAccountsAttributes(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public ServiceAccountAttributesResponse list(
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
     * @return the response body
     */
    public ServiceAccountAttributesResponse list(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, serviceAccountId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountAttributesResponse> exchangeList(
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
                        .addPathSegments("attributes")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ServiceAccountAttributesResponse.class);
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param setServiceAccountAttributesRequest the request body
     */
    public void update(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest) {
        update(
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
     */
    public void update(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
            final RequestOptions requestOptions) {
        exchangeUpdate(
                        organizationId,
                        serviceAccountId,
                        setServiceAccountAttributesRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdate(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
        Objects.requireNonNull(setServiceAccountAttributesRequest, "body");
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
                        .addPathSegments("attributes")
                        .build();
        return client.call("PUT", url)
                .json(setServiceAccountAttributesRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param addServiceAccountAttributeRequest the request body
     */
    public void create(
            final UUID organizationId,
            final UUID serviceAccountId,
            final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest) {
        create(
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
     */
    public void create(
            final UUID organizationId,
            final UUID serviceAccountId,
            final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
            final RequestOptions requestOptions) {
        exchangeCreate(
                        organizationId,
                        serviceAccountId,
                        addServiceAccountAttributeRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreate(
            final UUID organizationId,
            final UUID serviceAccountId,
            final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
        Objects.requireNonNull(addServiceAccountAttributeRequest, "body");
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
                        .addPathSegments("attributes")
                        .build();
        return client.call("POST", url)
                .json(addServiceAccountAttributeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param attribute the {@code attribute} path parameter
     */
    public void delete(
            final UUID organizationId, final UUID serviceAccountId, final String attribute) {
        delete(organizationId, serviceAccountId, attribute, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @param attribute the {@code attribute} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID serviceAccountId,
            final String attribute,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, serviceAccountId, attribute, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID serviceAccountId,
            final String attribute,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(serviceAccountId, "service_account_id");
        Objects.requireNonNull(attribute, "attribute");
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
                        .addPathSegments("attributes")
                        .addPathSegment(Utils.pathSegment("attribute", attribute))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountAttributesResponse> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountAttributesResponse> list(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return ServiceAccountsAttributes.this
                    .exchangeList(organizationId, serviceAccountId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param setServiceAccountAttributesRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID serviceAccountId,
                final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
                final RequestOptions requestOptions) {
            return ServiceAccountsAttributes.this
                    .exchangeUpdate(
                            organizationId,
                            serviceAccountId,
                            setServiceAccountAttributesRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param addServiceAccountAttributeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID organizationId,
                final UUID serviceAccountId,
                final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
                final RequestOptions requestOptions) {
            return ServiceAccountsAttributes.this
                    .exchangeCreate(
                            organizationId,
                            serviceAccountId,
                            addServiceAccountAttributeRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @param attribute the {@code attribute} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID serviceAccountId,
                final String attribute,
                final RequestOptions requestOptions) {
            return ServiceAccountsAttributes.this
                    .exchangeDelete(organizationId, serviceAccountId, attribute, requestOptions)
                    .sendRaw();
        }
    }
}
