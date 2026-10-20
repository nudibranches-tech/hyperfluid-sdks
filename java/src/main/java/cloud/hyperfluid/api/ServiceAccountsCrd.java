// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateServiceAccountCrdRequestBody;
import cloud.hyperfluid.models.ServiceAccount;
import cloud.hyperfluid.models.ServiceAccountCrdConfig;
import cloud.hyperfluid.models.UpdateServiceAccountCrdRequestBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code service_accounts.crd} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ServiceAccountsCrd {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ServiceAccountsCrd(HyperfluidHttpClient client) {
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
    public ServiceAccount create(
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
     * @return the response body
     */
    public ServiceAccount create(
            final UUID organizationId,
            final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createServiceAccountCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccount> exchangeCreate(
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
    public ServiceAccountCrdConfig retrieve(final UUID organizationId, final String clientId) {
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
     * @return the response body
     */
    public ServiceAccountCrdConfig retrieve(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountCrdConfig> exchangeRetrieve(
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
    public ServiceAccountCrdConfig update(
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
     * @return the response body
     */
    public ServiceAccountCrdConfig update(
            final UUID organizationId,
            final String clientId,
            final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId,
                        clientId,
                        updateServiceAccountCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountCrdConfig> exchangeUpdate(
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
    public void delete(final UUID organizationId, final String clientId) {
        delete(organizationId, clientId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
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
    public ServiceAccountCrdConfig rotateSecret(final UUID organizationId, final String clientId) {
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
     * @return the response body
     */
    public ServiceAccountCrdConfig rotateSecret(
            final UUID organizationId, final String clientId, final RequestOptions requestOptions) {
        return exchangeRotateSecret(organizationId, clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ServiceAccountCrdConfig> exchangeRotateSecret(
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
        public ApiResponse<ServiceAccount> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccount> create(
                final UUID organizationId,
                final CreateServiceAccountCrdRequestBody createServiceAccountCrdRequestBody,
                final RequestOptions requestOptions) {
            return ServiceAccountsCrd.this
                    .exchangeCreate(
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
        public ApiResponse<ServiceAccountCrdConfig> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountCrdConfig> retrieve(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return ServiceAccountsCrd.this
                    .exchangeRetrieve(organizationId, clientId, requestOptions)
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
        public ApiResponse<ServiceAccountCrdConfig> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountCrdConfig> update(
                final UUID organizationId,
                final String clientId,
                final UpdateServiceAccountCrdRequestBody updateServiceAccountCrdRequestBody,
                final RequestOptions requestOptions) {
            return ServiceAccountsCrd.this
                    .exchangeUpdate(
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
        public ApiResponse<Void> delete(final UUID organizationId, final String clientId) {
            return delete(organizationId, clientId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return ServiceAccountsCrd.this
                    .exchangeDelete(organizationId, clientId, requestOptions)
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
        public ApiResponse<ServiceAccountCrdConfig> rotateSecret(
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
         * @return the status, headers and body
         */
        public ApiResponse<ServiceAccountCrdConfig> rotateSecret(
                final UUID organizationId,
                final String clientId,
                final RequestOptions requestOptions) {
            return ServiceAccountsCrd.this
                    .exchangeRotateSecret(organizationId, clientId, requestOptions)
                    .sendRaw();
        }
    }
}
