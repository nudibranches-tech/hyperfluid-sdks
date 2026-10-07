// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RegistryResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code registries} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegistriesAsync {
    private final Registries sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegistriesAsync(Registries sync) {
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
     * List the harbor's registries (zero or one in v1 — one-per-harbor). Reads from the console DB;
     * status fields (<code>is_ready</code>, <code>external_endpoint</code>) are operator-synced via
     * the internal <code>update_registry_status</code> endpoint.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RegistryResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the harbor's registries (zero or one in v1 — one-per-harbor). Reads from the console DB;
     * status fields (<code>is_ready</code>, <code>external_endpoint</code>) are operator-synced via
     * the internal <code>update_registry_status</code> endpoint.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RegistryResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Create the harbor's single <code>Registry</code> CR and block on the CR↔DB bridge.
     *
     * <p>Lifecycle (mirrors <code>container_apps/create_crd.rs</code>): 1. resolve the org → slug
     * (for the CR namespace <code>hf-&lt;org-slug&gt;</code>), 2. resolve the harbor → slug (for
     * the CR name <code>&lt;harbor-slug&gt;-registry</code>), 3. validate the harbor belongs to the
     * org, 4. validate the harbor slug / resulting CR name fits RFC1123 63 chars, 5. if the harbor
     * already has a registry row, return it (one-per-harbor, idempotent), 6. build the <code>
     * Registry</code> CR spec — <code>registry_base_domain</code> is templated from the console's
     * configured ingress base domain (<code>registry_base_domain</code> config, falling back to
     * <code>console_base_domain</code>), **never hardcoded**; <code>bucket_prefix</code> uses the
     * CRD's <code>registry/</code> default, 7. create the CR (the console never touches K8s infra —
     * the operator reconciles it), 8. <code>wait_for_registry_id</code> until the reconciler stamps
     * the DB-row id; on timeout, DELETE the CR so we don't leave an orphan, 9. fetch the row from
     * the DB and return it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RegistryResponse> createCrd(
            final UUID organizationId, final UUID harborId) {
        return createCrd(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Create the harbor's single <code>Registry</code> CR and block on the CR↔DB bridge.
     *
     * <p>Lifecycle (mirrors <code>container_apps/create_crd.rs</code>): 1. resolve the org → slug
     * (for the CR namespace <code>hf-&lt;org-slug&gt;</code>), 2. resolve the harbor → slug (for
     * the CR name <code>&lt;harbor-slug&gt;-registry</code>), 3. validate the harbor belongs to the
     * org, 4. validate the harbor slug / resulting CR name fits RFC1123 63 chars, 5. if the harbor
     * already has a registry row, return it (one-per-harbor, idempotent), 6. build the <code>
     * Registry</code> CR spec — <code>registry_base_domain</code> is templated from the console's
     * configured ingress base domain (<code>registry_base_domain</code> config, falling back to
     * <code>console_base_domain</code>), **never hardcoded**; <code>bucket_prefix</code> uses the
     * CRD's <code>registry/</code> default, 7. create the CR (the console never touches K8s infra —
     * the operator reconciles it), 8. <code>wait_for_registry_id</code> until the reconciler stamps
     * the DB-row id; on timeout, DELETE the CR so we don't leave an orphan, 9. fetch the row from
     * the DB and return it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryResponse> createCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Delete the harbor's <code>Registry</code> CR. The operator's finalizer cascades the
     * in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and <code>registries
     * </code> row CASCADEs away with the harbor-scoped FK; the harbor's Ceph RGW tenant + data are
     * intentionally retained (the tenant outlives the registry).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID harborId) {
        return deleteCrd(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Delete the harbor's <code>Registry</code> CR. The operator's finalizer cascades the
     * in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and <code>registries
     * </code> row CASCADEs away with the harbor-scoped FK; the harbor's Ceph RGW tenant + data are
     * intentionally retained (the tenant outlives the registry).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Get the harbor's single registry. Reads from the console DB; status fields (<code>is_ready
     * </code>, <code>external_endpoint</code>) are operator-synced via the internal <code>
     * update_registry_status</code> endpoint.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RegistryResponse> retrieve(
            final UUID organizationId, final UUID harborId) {
        return retrieve(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Get the harbor's single registry. Reads from the console DB; status fields (<code>is_ready
     * </code>, <code>external_endpoint</code>) are operator-synced via the internal <code>
     * update_registry_status</code> endpoint.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegistryResponse> retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List the harbor's registries (zero or one in v1 — one-per-harbor). Reads from the console
         * DB; status fields (<code>is_ready</code>, <code>external_endpoint</code>) are
         * operator-synced via the internal <code>update_registry_status</code> endpoint.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RegistryResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the harbor's registries (zero or one in v1 — one-per-harbor). Reads from the console
         * DB; status fields (<code>is_ready</code>, <code>external_endpoint</code>) are
         * operator-synced via the internal <code>update_registry_status</code> endpoint.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RegistryResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Create the harbor's single <code>Registry</code> CR and block on the CR↔DB bridge.
         *
         * <p>Lifecycle (mirrors <code>container_apps/create_crd.rs</code>): 1. resolve the org →
         * slug (for the CR namespace <code>hf-&lt;org-slug&gt;</code>), 2. resolve the harbor →
         * slug (for the CR name <code>&lt;harbor-slug&gt;-registry</code>), 3. validate the harbor
         * belongs to the org, 4. validate the harbor slug / resulting CR name fits RFC1123 63
         * chars, 5. if the harbor already has a registry row, return it (one-per-harbor,
         * idempotent), 6. build the <code>Registry</code> CR spec — <code>registry_base_domain
         * </code> is templated from the console's configured ingress base domain (<code>
         * registry_base_domain</code> config, falling back to <code>console_base_domain</code>),
         * **never hardcoded**; <code>bucket_prefix</code> uses the CRD's <code>registry/</code>
         * default, 7. create the CR (the console never touches K8s infra — the operator reconciles
         * it), 8. <code>wait_for_registry_id</code> until the reconciler stamps the DB-row id; on
         * timeout, DELETE the CR so we don't leave an orphan, 9. fetch the row from the DB and
         * return it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryResponse>> createCrd(
                final UUID organizationId, final UUID harborId) {
            return createCrd(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Create the harbor's single <code>Registry</code> CR and block on the CR↔DB bridge.
         *
         * <p>Lifecycle (mirrors <code>container_apps/create_crd.rs</code>): 1. resolve the org →
         * slug (for the CR namespace <code>hf-&lt;org-slug&gt;</code>), 2. resolve the harbor →
         * slug (for the CR name <code>&lt;harbor-slug&gt;-registry</code>), 3. validate the harbor
         * belongs to the org, 4. validate the harbor slug / resulting CR name fits RFC1123 63
         * chars, 5. if the harbor already has a registry row, return it (one-per-harbor,
         * idempotent), 6. build the <code>Registry</code> CR spec — <code>registry_base_domain
         * </code> is templated from the console's configured ingress base domain (<code>
         * registry_base_domain</code> config, falling back to <code>console_base_domain</code>),
         * **never hardcoded**; <code>bucket_prefix</code> uses the CRD's <code>registry/</code>
         * default, 7. create the CR (the console never touches K8s infra — the operator reconciles
         * it), 8. <code>wait_for_registry_id</code> until the reconciler stamps the DB-row id; on
         * timeout, DELETE the CR so we don't leave an orphan, 9. fetch the row from the DB and
         * return it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Delete the harbor's <code>Registry</code> CR. The operator's finalizer cascades the
         * in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and <code>
         * registries</code> row CASCADEs away with the harbor-scoped FK; the harbor's Ceph RGW
         * tenant + data are intentionally retained (the tenant outlives the registry).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID harborId) {
            return deleteCrd(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Delete the harbor's <code>Registry</code> CR. The operator's finalizer cascades the
         * in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and <code>
         * registries</code> row CASCADEs away with the harbor-scoped FK; the harbor's Ceph RGW
         * tenant + data are intentionally retained (the tenant outlives the registry).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Get the harbor's single registry. Reads from the console DB; status fields (<code>
         * is_ready</code>, <code>external_endpoint</code>) are operator-synced via the internal
         * <code>update_registry_status</code> endpoint.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryResponse>> retrieve(
                final UUID organizationId, final UUID harborId) {
            return retrieve(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Get the harbor's single registry. Reads from the console DB; status fields (<code>
         * is_ready</code>, <code>external_endpoint</code>) are operator-synced via the internal
         * <code>update_registry_status</code> endpoint.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegistryResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, requestOptions).sendRawAsync();
        }
    }
}
