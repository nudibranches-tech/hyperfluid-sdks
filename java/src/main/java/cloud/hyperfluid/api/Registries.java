// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RegistryResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code registries} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Registries {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Registries(HyperfluidHttpClient client) {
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
     * List the harbor's registries (zero or one in v1 — one-per-harbor). Reads from the console DB;
     * status fields (<code>is_ready</code>, <code>external_endpoint</code>) are operator-synced via
     * the internal <code>update_registry_status</code> endpoint.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<RegistryResponse> list(final UUID organizationId, final UUID harborId) {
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
     * @return the response body
     */
    public List<RegistryResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RegistryResponse>> exchangeList(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("registries")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<RegistryResponse>>() {});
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
     * @return the response body
     */
    public RegistryResponse createCrd(final UUID organizationId, final UUID harborId) {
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
     * @return the response body
     */
    public RegistryResponse createCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeCreateCrd(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RegistryResponse> exchangeCreateCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("registries/crd")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(RegistryResponse.class);
    }

    /**
     * Delete the harbor's <code>Registry</code> CR. The operator's finalizer cascades the
     * in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and <code>registries
     * </code> row CASCADEs away with the harbor-scoped FK; the harbor's Ceph RGW tenant + data are
     * intentionally retained (the tenant outlives the registry).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID harborId) {
        deleteCrd(organizationId, harborId, RequestOptions.none());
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
     */
    public void deleteCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("registries/crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Get the harbor's single registry. Reads from the console DB; status fields (<code>is_ready
     * </code>, <code>external_endpoint</code>) are operator-synced via the internal <code>
     * update_registry_status</code> endpoint.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public RegistryResponse retrieve(final UUID organizationId, final UUID harborId) {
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
     * @return the response body
     */
    public RegistryResponse retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RegistryResponse> exchangeRetrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("registry")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(RegistryResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RegistryResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RegistryResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Registries.this.exchangeList(organizationId, harborId, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RegistryResponse> createCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<RegistryResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Registries.this
                    .exchangeCreateCrd(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete the harbor's <code>Registry</code> CR. The operator's finalizer cascades the
         * in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and <code>
         * registries</code> row CASCADEs away with the harbor-scoped FK; the harbor's Ceph RGW
         * tenant + data are intentionally retained (the tenant outlives the registry).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID harborId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Registries.this
                    .exchangeDeleteCrd(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Get the harbor's single registry. Reads from the console DB; status fields (<code>
         * is_ready</code>, <code>external_endpoint</code>) are operator-synced via the internal
         * <code>update_registry_status</code> endpoint.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RegistryResponse> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<RegistryResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Registries.this
                    .exchangeRetrieve(organizationId, harborId, requestOptions)
                    .sendRaw();
        }
    }
}
