// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CatalogResponse;
import cloud.hyperfluid.models.GcStatusResponse;
import cloud.hyperfluid.models.RegistryUsageResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code registry_views} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegistryViewsAsync {
    private final RegistryViews sync;
    private final WithRawResponse withRawResponse;

    private final RegistryViewsProjectsAsync projects;

    private final RegistryViewsProxiesAsync proxies;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegistryViewsAsync(RegistryViews sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.projects = new RegistryViewsProjectsAsync(sync.projects());

        this.proxies = new RegistryViewsProxiesAsync(sync.proxies());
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
     * The {@code projects} operations.
     *
     * @return the operations
     */
    public RegistryViewsProjectsAsync projects() {
        return projects;
    }

    /**
     * The {@code proxies} operations.
     *
     * @return the operations
     */
    public RegistryViewsProxiesAsync proxies() {
        return proxies;
    }

    /**
     * List the repositories of the harbor's registry, every project included. Requires <code>
     * registry:read</code> on the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CatalogResponse> retrieveOrganizationHarborRegistryCatalog(
            final UUID organizationId, final UUID harborId) {
        return retrieveOrganizationHarborRegistryCatalog(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the repositories of the harbor's registry, every project included. Requires <code>
     * registry:read</code> on the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CatalogResponse> retrieveOrganizationHarborRegistryCatalog(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborRegistryCatalog(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * Get the GC schedule and last-run status for the harbor's registry. Requires <code>
     * registry:read</code> on the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<GcStatusResponse> retrieveOrganizationHarborRegistry(
            final UUID organizationId, final UUID harborId) {
        return retrieveOrganizationHarborRegistry(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Get the GC schedule and last-run status for the harbor's registry. Requires <code>
     * registry:read</code> on the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GcStatusResponse> retrieveOrganizationHarborRegistry(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborRegistry(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * Trigger a manual GC run on the harbor's registry. Requires <code>registry:manage</code> on
     * the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> registryOrganizationHarbor(
            final UUID organizationId, final UUID harborId) {
        return registryOrganizationHarbor(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Trigger a manual GC run on the harbor's registry. Requires <code>registry:manage</code> on
     * the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> registryOrganizationHarbor(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRegistryOrganizationHarbor(organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * The usage / quota read view for the harbor's registry.
     *
     * <p>Covers every project. Requires <code>registry:read</code> on the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RegistryUsageResponse> retrieveOrganizationHarborRegistryUsage(
            final UUID organizationId, final UUID harborId) {
        return retrieveOrganizationHarborRegistryUsage(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * The usage / quota read view for the harbor's registry.
     *
     * <p>Covers every project. Requires <code>registry:read</code> on the harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryUsageResponse> retrieveOrganizationHarborRegistryUsage(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborRegistryUsage(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code projects} operations.
         *
         * @return the operations
         */
        public RegistryViewsProjectsAsync.WithRawResponse projects() {
            return RegistryViewsAsync.this.projects.withRawResponse();
        }

        /**
         * The {@code proxies} operations.
         *
         * @return the operations
         */
        public RegistryViewsProxiesAsync.WithRawResponse proxies() {
            return RegistryViewsAsync.this.proxies.withRawResponse();
        }

        /**
         * List the repositories of the harbor's registry, every project included. Requires <code>
         * registry:read</code> on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogResponse>>
                retrieveOrganizationHarborRegistryCatalog(
                        final UUID organizationId, final UUID harborId) {
            return retrieveOrganizationHarborRegistryCatalog(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the repositories of the harbor's registry, every project included. Requires <code>
         * registry:read</code> on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogResponse>>
                retrieveOrganizationHarborRegistryCatalog(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborRegistryCatalog(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get the GC schedule and last-run status for the harbor's registry. Requires <code>
         * registry:read</code> on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GcStatusResponse>> retrieveOrganizationHarborRegistry(
                final UUID organizationId, final UUID harborId) {
            return retrieveOrganizationHarborRegistry(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * Get the GC schedule and last-run status for the harbor's registry. Requires <code>
         * registry:read</code> on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GcStatusResponse>> retrieveOrganizationHarborRegistry(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborRegistry(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Trigger a manual GC run on the harbor's registry. Requires <code>registry:manage</code>
         * on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> registryOrganizationHarbor(
                final UUID organizationId, final UUID harborId) {
            return registryOrganizationHarbor(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Trigger a manual GC run on the harbor's registry. Requires <code>registry:manage</code>
         * on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> registryOrganizationHarbor(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRegistryOrganizationHarbor(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The usage / quota read view for the harbor's registry.
         *
         * <p>Covers every project. Requires <code>registry:read</code> on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryUsageResponse>>
                retrieveOrganizationHarborRegistryUsage(
                        final UUID organizationId, final UUID harborId) {
            return retrieveOrganizationHarborRegistryUsage(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * The usage / quota read view for the harbor's registry.
         *
         * <p>Covers every project. Requires <code>registry:read</code> on the harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryUsageResponse>>
                retrieveOrganizationHarborRegistryUsage(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborRegistryUsage(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }
    }
}
