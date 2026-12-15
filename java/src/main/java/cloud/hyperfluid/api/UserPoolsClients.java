// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateUserPoolClientRequest;
import cloud.hyperfluid.models.UpdateUserPoolClientRequest;
import cloud.hyperfluid.models.UserPoolClientCredentials;
import cloud.hyperfluid.models.UserPoolClientView;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code user_pools.clients} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class UserPoolsClients {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UserPoolsClients(HyperfluidHttpClient client) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @return the response body
     */
    public List<UserPoolClientView> list(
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
     * @return the response body
     */
    public List<UserPoolClientView> list(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, poolName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<UserPoolClientView>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("clients")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<UserPoolClientView>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param createUserPoolClientRequest the request body
     * @return the response body
     */
    public UserPoolClientView create(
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
     * @return the response body
     */
    public UserPoolClientView create(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final CreateUserPoolClientRequest createUserPoolClientRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId,
                        harborId,
                        poolName,
                        createUserPoolClientRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<UserPoolClientView> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final CreateUserPoolClientRequest createUserPoolClientRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(createUserPoolClientRequest, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("clients")
                        .build();
        return client.call("POST", url)
                .json(createUserPoolClientRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returning(UserPoolClientView.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName) {
        delete(organizationId, harborId, poolName, clientName, RequestOptions.none());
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
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, poolName, clientName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(clientName, "client_name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("clients")
                        .addPathSegment(Utils.pathSegment("client_name", clientName))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returningNothing();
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
     * @return the response body
     */
    public UserPoolClientView update(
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
     * @return the response body
     */
    public UserPoolClientView update(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final UpdateUserPoolClientRequest updateUserPoolClientRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId,
                        harborId,
                        poolName,
                        clientName,
                        updateUserPoolClientRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<UserPoolClientView> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final UpdateUserPoolClientRequest updateUserPoolClientRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(clientName, "client_name");
        Objects.requireNonNull(updateUserPoolClientRequest, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("clients")
                        .addPathSegment(Utils.pathSegment("client_name", clientName))
                        .build();
        return client.call("PATCH", url)
                .json(updateUserPoolClientRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returning(UserPoolClientView.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     * @return the response body
     */
    public UserPoolClientCredentials listCredentials(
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
     * @return the response body
     */
    public UserPoolClientCredentials listCredentials(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final RequestOptions requestOptions) {
        return exchangeListCredentials(
                        organizationId, harborId, poolName, clientName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<UserPoolClientCredentials> exchangeListCredentials(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(clientName, "client_name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("clients")
                        .addPathSegment(Utils.pathSegment("client_name", clientName))
                        .addPathSegments("credentials")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returning(UserPoolClientCredentials.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param poolName the {@code pool_name} path parameter
     * @param clientName the {@code client_name} path parameter
     */
    public void rotateSecret(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName) {
        rotateSecret(organizationId, harborId, poolName, clientName, RequestOptions.none());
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
     */
    public void rotateSecret(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final RequestOptions requestOptions) {
        exchangeRotateSecret(organizationId, harborId, poolName, clientName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRotateSecret(
            final UUID organizationId,
            final UUID harborId,
            final String poolName,
            final String clientName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(poolName, "pool_name");
        Objects.requireNonNull(clientName, "client_name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("user-pools")
                        .addPathSegment(Utils.pathSegment("pool_name", poolName))
                        .addPathSegments("clients")
                        .addPathSegment(Utils.pathSegment("client_name", clientName))
                        .addPathSegments("rotate-secret")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returningNothing();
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
         * @return the status, headers and body
         */
        public ApiResponse<List<UserPoolClientView>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<UserPoolClientView>> list(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final RequestOptions requestOptions) {
            return UserPoolsClients.this
                    .exchangeList(organizationId, harborId, poolName, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param createUserPoolClientRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<UserPoolClientView> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<UserPoolClientView> create(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final CreateUserPoolClientRequest createUserPoolClientRequest,
                final RequestOptions requestOptions) {
            return UserPoolsClients.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            poolName,
                            createUserPoolClientRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName,
                final RequestOptions requestOptions) {
            return UserPoolsClients.this
                    .exchangeDelete(organizationId, harborId, poolName, clientName, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<UserPoolClientView> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<UserPoolClientView> update(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName,
                final UpdateUserPoolClientRequest updateUserPoolClientRequest,
                final RequestOptions requestOptions) {
            return UserPoolsClients.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            poolName,
                            clientName,
                            updateUserPoolClientRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<UserPoolClientCredentials> listCredentials(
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
         * @return the status, headers and body
         */
        public ApiResponse<UserPoolClientCredentials> listCredentials(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName,
                final RequestOptions requestOptions) {
            return UserPoolsClients.this
                    .exchangeListCredentials(
                            organizationId, harborId, poolName, clientName, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param poolName the {@code pool_name} path parameter
         * @param clientName the {@code client_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> rotateSecret(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> rotateSecret(
                final UUID organizationId,
                final UUID harborId,
                final String poolName,
                final String clientName,
                final RequestOptions requestOptions) {
            return UserPoolsClients.this
                    .exchangeRotateSecret(
                            organizationId, harborId, poolName, clientName, requestOptions)
                    .sendRaw();
        }
    }
}
