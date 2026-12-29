// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateManagedPostgresqlCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgre_sq_ls.harbors.managed_postgresqls} operations, without blocking: each
 * method returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgreSqLsHarborsManagedPostgresqlsAsync {
    private final ManagedPostgreSqLsHarborsManagedPostgresqls sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgreSqLsHarborsManagedPostgresqlsAsync(
            ManagedPostgreSqLsHarborsManagedPostgresqls sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ManagedPostgresqlResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(
                organizationId,
                harborId,
                ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<ManagedPostgresqlResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ManagedPostgresqlResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(
                organizationId,
                harborId,
                ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ManagedPostgresqlResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createManagedPostgresqlCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody) {
        return createCrd(
                organizationId,
                harborId,
                createManagedPostgresqlCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createManagedPostgresqlCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId,
                        harborId,
                        createManagedPostgresqlCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ManagedPostgresqlResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ManagedPostgresqlResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ManagedPostgresqlResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    harborId,
                    ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ManagedPostgresqlResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createManagedPostgresqlCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createManagedPostgresqlCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createManagedPostgresqlCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createManagedPostgresqlCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
