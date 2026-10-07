// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AddServiceAccountAttributeRequest;
import cloud.hyperfluid.models.CreateServiceAccountCrdRequestBody;
import cloud.hyperfluid.models.DownloadServiceAccountResponse;
import cloud.hyperfluid.models.ListServiceAccountsResponseData;
import cloud.hyperfluid.models.ServiceAccount;
import cloud.hyperfluid.models.ServiceAccountAttributesResponse;
import cloud.hyperfluid.models.ServiceAccountCrdConfig;
import cloud.hyperfluid.models.SetServiceAccountAttributesRequest;
import cloud.hyperfluid.models.UpdateServiceAccountCrdRequestBody;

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

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ServiceAccounts(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/organizations/{organization_id}/service-accounts/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createServiceAccountCrdRequestBody the request body
     * @return the response body
     */
    public ServiceAccount createCrd(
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
     * @return the response body
     */
    public ServiceAccount createCrd(
            final UUID organizationId,
            final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(organizationId, createServiceAccountCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccount> exchangeCreateCrd(
            final UUID organizationId,
            final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createServiceAccountCrdRequestBody, "body");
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
                        .addPathSegments("service-accounts/crd")
                        .build();
        return client.call("POST", url)
                .json(createServiceAccountCrdRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(ServiceAccount.class);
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
     * @return the response body
     */
    public ServiceAccountCrdConfig retrieveCrd(final UUID organizationId, final String clientId) {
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
     * @return the response body
     */
    public ServiceAccountCrdConfig retrieveCrd(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountCrdConfig> exchangeRetrieveCrd(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clientId, "client_id");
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
                        .addPathSegments("service-accounts/crd")
                        .addPathSegment(Utils.pathSegment("client_id", clientId))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ServiceAccountCrdConfig.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param updateServiceAccountCrdRequestBody the request body
     * @return the response body
     */
    public ServiceAccountCrdConfig updateCrd(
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
     * @return the response body
     */
    public ServiceAccountCrdConfig updateCrd(
            final UUID organizationId,
            final String clientId,
            final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateCrd(
                        organizationId,
                        clientId,
                        updateServiceAccountCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountCrdConfig> exchangeUpdateCrd(
            final UUID organizationId,
            final String clientId,
            final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clientId, "client_id");
        Objects.requireNonNull(updateServiceAccountCrdRequestBody, "body");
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
                        .addPathSegments("service-accounts/crd")
                        .addPathSegment(Utils.pathSegment("client_id", clientId))
                        .build();
        return client.call("PUT", url)
                .json(updateServiceAccountCrdRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(ServiceAccountCrdConfig.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final String clientId) {
        deleteCrd(organizationId, clientId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clientId, "client_id");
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
                        .addPathSegments("service-accounts/crd")
                        .addPathSegment(Utils.pathSegment("client_id", clientId))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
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
     * @return the response body
     */
    public ServiceAccountCrdConfig rotateSecretCrd(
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
     * @return the response body
     */
    public ServiceAccountCrdConfig rotateSecretCrd(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return exchangeRotateSecretCrd(organizationId, clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountCrdConfig> exchangeRotateSecretCrd(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clientId, "client_id");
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
                        .addPathSegments("service-accounts/crd")
                        .addPathSegment(Utils.pathSegment("client_id", clientId))
                        .addPathSegments("rotate-secret")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ServiceAccountCrdConfig.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param serviceAccountId the {@code service_account_id} path parameter
     * @return the response body
     */
    public ServiceAccountAttributesResponse listAttributes(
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
     * @return the response body
     */
    public ServiceAccountAttributesResponse listAttributes(
            final UUID organizationId,
            final UUID serviceAccountId,
            final RequestOptions requestOptions) {
        return exchangeListAttributes(organizationId, serviceAccountId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountAttributesResponse> exchangeListAttributes(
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
    public void updateAttributes(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest) {
        updateAttributes(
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
    public void updateAttributes(
            final UUID organizationId,
            final UUID serviceAccountId,
            final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
            final RequestOptions requestOptions) {
        exchangeUpdateAttributes(
                        organizationId,
                        serviceAccountId,
                        setServiceAccountAttributesRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateAttributes(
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
    public void createAttribute(
            final UUID organizationId,
            final UUID serviceAccountId,
            final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest) {
        createAttribute(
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
    public void createAttribute(
            final UUID organizationId,
            final UUID serviceAccountId,
            final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
            final RequestOptions requestOptions) {
        exchangeCreateAttribute(
                        organizationId,
                        serviceAccountId,
                        addServiceAccountAttributeRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreateAttribute(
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
    public void deleteAttribute(
            final UUID organizationId, final UUID serviceAccountId, final String attribute) {
        deleteAttribute(organizationId, serviceAccountId, attribute, RequestOptions.none());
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
    public void deleteAttribute(
            final UUID organizationId,
            final UUID serviceAccountId,
            final String attribute,
            final RequestOptions requestOptions) {
        exchangeDeleteAttribute(organizationId, serviceAccountId, attribute, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteAttribute(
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
         * {@code POST /api/v1/organizations/{organization_id}/service-accounts/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createServiceAccountCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccount> createCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccount> createCrd(
                final UUID organizationId,
                final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeCreateCrd(
                            organizationId, createServiceAccountCrdRequestBody, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountCrdConfig> retrieveCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountCrdConfig> retrieveCrd(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeRetrieveCrd(organizationId, clientId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param updateServiceAccountCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountCrdConfig> updateCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountCrdConfig> updateCrd(
                final UUID organizationId,
                final String clientId,
                final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeUpdateCrd(
                            organizationId,
                            clientId,
                            updateServiceAccountCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final String clientId) {
            return deleteCrd(organizationId, clientId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeDeleteCrd(organizationId, clientId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountCrdConfig> rotateSecretCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountCrdConfig> rotateSecretCrd(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeRotateSecretCrd(organizationId, clientId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param serviceAccountId the {@code service_account_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountAttributesResponse> listAttributes(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountAttributesResponse> listAttributes(
                final UUID organizationId,
                final UUID serviceAccountId,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeListAttributes(organizationId, serviceAccountId, requestOptions)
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
        public ApiResponse<Void> updateAttributes(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateAttributes(
                final UUID organizationId,
                final UUID serviceAccountId,
                final SetServiceAccountAttributesRequest setServiceAccountAttributesRequest,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeUpdateAttributes(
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
        public ApiResponse<Void> createAttribute(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> createAttribute(
                final UUID organizationId,
                final UUID serviceAccountId,
                final AddServiceAccountAttributeRequest addServiceAccountAttributeRequest,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeCreateAttribute(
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
        public ApiResponse<Void> deleteAttribute(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteAttribute(
                final UUID organizationId,
                final UUID serviceAccountId,
                final String attribute,
                final RequestOptions requestOptions) {
            return ServiceAccounts.this
                    .exchangeDeleteAttribute(
                            organizationId, serviceAccountId, attribute, requestOptions)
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
