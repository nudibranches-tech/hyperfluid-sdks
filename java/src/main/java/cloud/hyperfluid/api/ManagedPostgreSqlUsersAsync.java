// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateManagedPostgresqlUserCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlUserCrdSpecResponse;
import cloud.hyperfluid.models.ManagedPostgresqlUserResponse;
import cloud.hyperfluid.models.PatchManagedPostgresqlUserCrdRequestBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgre_sql_users} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgreSqlUsersAsync {
    private final ManagedPostgreSqlUsers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgreSqlUsersAsync(ManagedPostgreSqlUsers sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ManagedPostgresqlUserResponse>>
            listOrganizationManagedPostgresqlUsers(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<ManagedPostgresqlUserResponse>>
            listOrganizationManagedPostgresqlUsers(
                    final UUID organizationId,
                    final UUID clusterId,
                    final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationManagedPostgresqlUsers(
                        organizationId, clusterId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param createManagedPostgresqlUserCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlUserResponse> createCrd(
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
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlUserResponse> createCrd(
            final UUID organizationId,
            final UUID clusterId,
            final CreateManagedPostgresqlUserCrdRequestBody
                    createManagedPostgresqlUserCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId,
                        clusterId,
                        createManagedPostgresqlUserCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlUserResponse>
            retrieveOrganizationManagedPostgresqlUser(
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
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlUserResponse>
            retrieveOrganizationManagedPostgresqlUser(
                    final UUID organizationId,
                    final UUID clusterId,
                    final UUID userId,
                    final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationManagedPostgresqlUser(
                        organizationId, clusterId, userId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlUserCrdSpecResponse>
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
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlUserCrdSpecResponse>
            retrieveOrganizationManagedPostgresqlUserCrd(
                    final UUID organizationId,
                    final UUID clusterId,
                    final UUID userId,
                    final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationManagedPostgresqlUserCrd(
                        organizationId, clusterId, userId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationManagedPostgresqlUserCrd(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId,
            final UUID clusterId,
            final UUID userId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationManagedPostgresqlUserCrd(
                        organizationId, clusterId, userId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param clusterId the {@code cluster_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param patchManagedPostgresqlUserCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationManagedPostgresqlUserCrd(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationManagedPostgresqlUserCrd(
            final UUID organizationId,
            final UUID clusterId,
            final UUID userId,
            final PatchManagedPostgresqlUserCrdRequestBody patchManagedPostgresqlUserCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationManagedPostgresqlUserCrd(
                        organizationId,
                        clusterId,
                        userId,
                        patchManagedPostgresqlUserCrdRequestBody,
                        requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ManagedPostgresqlUserResponse>>>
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ManagedPostgresqlUserResponse>>>
                listOrganizationManagedPostgresqlUsers(
                        final UUID organizationId,
                        final UUID clusterId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationManagedPostgresqlUsers(
                            organizationId, clusterId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param createManagedPostgresqlUserCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlUserResponse>> createCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlUserResponse>> createCrd(
                final UUID organizationId,
                final UUID clusterId,
                final CreateManagedPostgresqlUserCrdRequestBody
                        createManagedPostgresqlUserCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            clusterId,
                            createManagedPostgresqlUserCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlUserResponse>>
                retrieveOrganizationManagedPostgresqlUser(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlUserResponse>>
                retrieveOrganizationManagedPostgresqlUser(
                        final UUID organizationId,
                        final UUID clusterId,
                        final UUID userId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationManagedPostgresqlUser(
                            organizationId, clusterId, userId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlUserCrdSpecResponse>>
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlUserCrdSpecResponse>>
                retrieveOrganizationManagedPostgresqlUserCrd(
                        final UUID organizationId,
                        final UUID clusterId,
                        final UUID userId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationManagedPostgresqlUserCrd(
                            organizationId, clusterId, userId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationManagedPostgresqlUserCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationManagedPostgresqlUserCrd(
                final UUID organizationId,
                final UUID clusterId,
                final UUID userId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationManagedPostgresqlUserCrd(
                            organizationId, clusterId, userId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param clusterId the {@code cluster_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param patchManagedPostgresqlUserCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationManagedPostgresqlUserCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationManagedPostgresqlUserCrd(
                final UUID organizationId,
                final UUID clusterId,
                final UUID userId,
                final PatchManagedPostgresqlUserCrdRequestBody
                        patchManagedPostgresqlUserCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationManagedPostgresqlUserCrd(
                            organizationId,
                            clusterId,
                            userId,
                            patchManagedPostgresqlUserCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
