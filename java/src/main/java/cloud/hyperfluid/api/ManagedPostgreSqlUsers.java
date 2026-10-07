// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateManagedPostgresqlUserCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlUserCrdSpecResponse;
import cloud.hyperfluid.models.ManagedPostgresqlUserResponse;
import cloud.hyperfluid.models.PatchManagedPostgresqlUserCrdRequestBody;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code managed_postgre_sql_users} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class ManagedPostgreSqlUsers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedPostgreSqlUsers(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @return the response body
     */
    public List<ManagedPostgresqlUserResponse> listOrganizationManagedPostgresqlUsers(
            final UUID organizationId, final UUID clusterId) {
        return listOrganizationManagedPostgresqlUsers(
                organizationId, clusterId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ManagedPostgresqlUserResponse> listOrganizationManagedPostgresqlUsers(
            final UUID organizationId, final UUID clusterId, final RequestOptions requestOptions) {
        return exchangeListOrganizationManagedPostgresqlUsers(
                        organizationId, clusterId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<ManagedPostgresqlUserResponse>>
            exchangeListOrganizationManagedPostgresqlUsers(
                    final UUID organizationId,
                    final UUID clusterId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clusterId, "cluster_id");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cluster_id",
                                        Utils.encodePathParam(
                                                "cluster_id", clusterId, "simple", false)))
                        .addPathSegments("users")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ManagedPostgresqlUserResponse>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param createManagedPostgresqlUserCrdRequestBody the request body
     * @return the response body
     */
    public ManagedPostgresqlUserResponse createCrd(
            final UUID organizationId,
            final UUID clusterId,
            final CreateManagedPostgresqlUserCrdRequestBody
                    createManagedPostgresqlUserCrdRequestBody) {
        return createCrd(
                organizationId,
                clusterId,
                createManagedPostgresqlUserCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param createManagedPostgresqlUserCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlUserResponse createCrd(
            final UUID organizationId,
            final UUID clusterId,
            final CreateManagedPostgresqlUserCrdRequestBody
                    createManagedPostgresqlUserCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId,
                        clusterId,
                        createManagedPostgresqlUserCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlUserResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID clusterId,
            final CreateManagedPostgresqlUserCrdRequestBody
                    createManagedPostgresqlUserCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clusterId, "cluster_id");
        Objects.requireNonNull(createManagedPostgresqlUserCrdRequestBody, "body");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cluster_id",
                                        Utils.encodePathParam(
                                                "cluster_id", clusterId, "simple", false)))
                        .addPathSegments("users/crd")
                        .build();
        return client.call("POST", url)
                .json(createManagedPostgresqlUserCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlUserResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlUserResponse retrieveOrganizationManagedPostgresqlUser(
            final UUID organizationId, final UUID clusterId, final UUID userId) {
        return retrieveOrganizationManagedPostgresqlUser(
                organizationId, clusterId, userId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlUserResponse retrieveOrganizationManagedPostgresqlUser(
            final UUID organizationId,
            final UUID clusterId,
            final UUID userId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationManagedPostgresqlUser(
                        organizationId, clusterId, userId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlUserResponse>
            exchangeRetrieveOrganizationManagedPostgresqlUser(
                    final UUID organizationId,
                    final UUID clusterId,
                    final UUID userId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clusterId, "cluster_id");
        Objects.requireNonNull(userId, "user_id");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cluster_id",
                                        Utils.encodePathParam(
                                                "cluster_id", clusterId, "simple", false)))
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlUserResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlUserCrdSpecResponse retrieveOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId, final UUID clusterId, final UUID userId) {
        return retrieveOrganizationManagedPostgresqlUserCrd(
                organizationId, clusterId, userId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlUserCrdSpecResponse retrieveOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId,
            final UUID clusterId,
            final UUID userId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationManagedPostgresqlUserCrd(
                        organizationId, clusterId, userId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlUserCrdSpecResponse>
            exchangeRetrieveOrganizationManagedPostgresqlUserCrd(
                    final UUID organizationId,
                    final UUID clusterId,
                    final UUID userId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clusterId, "cluster_id");
        Objects.requireNonNull(userId, "user_id");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cluster_id",
                                        Utils.encodePathParam(
                                                "cluster_id", clusterId, "simple", false)))
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlUserCrdSpecResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     */
    public void deleteOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId, final UUID clusterId, final UUID userId) {
        deleteOrganizationManagedPostgresqlUserCrd(
                organizationId, clusterId, userId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId,
            final UUID clusterId,
            final UUID userId,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationManagedPostgresqlUserCrd(
                        organizationId, clusterId, userId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId,
            final UUID clusterId,
            final UUID userId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clusterId, "cluster_id");
        Objects.requireNonNull(userId, "user_id");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cluster_id",
                                        Utils.encodePathParam(
                                                "cluster_id", clusterId, "simple", false)))
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param patchManagedPostgresqlUserCrdRequestBody the request body
     */
    public void updateOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId,
            final UUID clusterId,
            final UUID userId,
            final PatchManagedPostgresqlUserCrdRequestBody
                    patchManagedPostgresqlUserCrdRequestBody) {
        updateOrganizationManagedPostgresqlUserCrd(
                organizationId,
                clusterId,
                userId,
                patchManagedPostgresqlUserCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param patchManagedPostgresqlUserCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId,
            final UUID clusterId,
            final UUID userId,
            final PatchManagedPostgresqlUserCrdRequestBody patchManagedPostgresqlUserCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateOrganizationManagedPostgresqlUserCrd(
                        organizationId,
                        clusterId,
                        userId,
                        patchManagedPostgresqlUserCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId,
            final UUID clusterId,
            final UUID userId,
            final PatchManagedPostgresqlUserCrdRequestBody patchManagedPostgresqlUserCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(clusterId, "cluster_id");
        Objects.requireNonNull(userId, "user_id");
        Objects.requireNonNull(patchManagedPostgresqlUserCrdRequestBody, "body");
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
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cluster_id",
                                        Utils.encodePathParam(
                                                "cluster_id", clusterId, "simple", false)))
                        .addPathSegments("users")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "user_id",
                                        Utils.encodePathParam("user_id", userId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchManagedPostgresqlUserCrdRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ManagedPostgresqlUserResponse>>
                listOrganizationManagedPostgresqlUsers(
                        final UUID organizationId, final UUID clusterId) {
            return listOrganizationManagedPostgresqlUsers(
                    organizationId, clusterId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ManagedPostgresqlUserResponse>>
                listOrganizationManagedPostgresqlUsers(
                        final UUID organizationId,
                        final UUID clusterId,
                        final RequestOptions requestOptions) {
            return ManagedPostgreSqlUsers.this
                    .exchangeListOrganizationManagedPostgresqlUsers(
                            organizationId, clusterId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param createManagedPostgresqlUserCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlUserResponse> createCrd(
                final UUID organizationId,
                final UUID clusterId,
                final CreateManagedPostgresqlUserCrdRequestBody
                        createManagedPostgresqlUserCrdRequestBody) {
            return createCrd(
                    organizationId,
                    clusterId,
                    createManagedPostgresqlUserCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param createManagedPostgresqlUserCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlUserResponse> createCrd(
                final UUID organizationId,
                final UUID clusterId,
                final CreateManagedPostgresqlUserCrdRequestBody
                        createManagedPostgresqlUserCrdRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqlUsers.this
                    .exchangeCreateCrd(
                            organizationId,
                            clusterId,
                            createManagedPostgresqlUserCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlUserResponse> retrieveOrganizationManagedPostgresqlUser(
                final UUID organizationId, final UUID clusterId, final UUID userId) {
            return retrieveOrganizationManagedPostgresqlUser(
                    organizationId, clusterId, userId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlUserResponse> retrieveOrganizationManagedPostgresqlUser(
                final UUID organizationId,
                final UUID clusterId,
                final UUID userId,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqlUsers.this
                    .exchangeRetrieveOrganizationManagedPostgresqlUser(
                            organizationId, clusterId, userId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlUserCrdSpecResponse>
                retrieveOrganizationManagedPostgresqlUserCrd(
                        final UUID organizationId, final UUID clusterId, final UUID userId) {
            return retrieveOrganizationManagedPostgresqlUserCrd(
                    organizationId, clusterId, userId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlUserCrdSpecResponse>
                retrieveOrganizationManagedPostgresqlUserCrd(
                        final UUID organizationId,
                        final UUID clusterId,
                        final UUID userId,
                        final RequestOptions requestOptions) {
            return ManagedPostgreSqlUsers.this
                    .exchangeRetrieveOrganizationManagedPostgresqlUserCrd(
                            organizationId, clusterId, userId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationManagedPostgresqlUserCrd(
                final UUID organizationId, final UUID clusterId, final UUID userId) {
            return deleteOrganizationManagedPostgresqlUserCrd(
                    organizationId, clusterId, userId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationManagedPostgresqlUserCrd(
                final UUID organizationId,
                final UUID clusterId,
                final UUID userId,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqlUsers.this
                    .exchangeDeleteOrganizationManagedPostgresqlUserCrd(
                            organizationId, clusterId, userId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param patchManagedPostgresqlUserCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationManagedPostgresqlUserCrd(
                final UUID organizationId,
                final UUID clusterId,
                final UUID userId,
                final PatchManagedPostgresqlUserCrdRequestBody
                        patchManagedPostgresqlUserCrdRequestBody) {
            return updateOrganizationManagedPostgresqlUserCrd(
                    organizationId,
                    clusterId,
                    userId,
                    patchManagedPostgresqlUserCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param patchManagedPostgresqlUserCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationManagedPostgresqlUserCrd(
                final UUID organizationId,
                final UUID clusterId,
                final UUID userId,
                final PatchManagedPostgresqlUserCrdRequestBody
                        patchManagedPostgresqlUserCrdRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqlUsers.this
                    .exchangeUpdateOrganizationManagedPostgresqlUserCrd(
                            organizationId,
                            clusterId,
                            userId,
                            patchManagedPostgresqlUserCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
