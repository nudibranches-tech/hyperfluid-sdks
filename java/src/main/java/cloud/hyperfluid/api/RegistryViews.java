// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CatalogResponse;
import cloud.hyperfluid.models.GcStatusResponse;
import cloud.hyperfluid.models.RegistryUsageResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code registry_views} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class RegistryViews {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final RegistryViewsProjects projects;

    private final RegistryViewsProxies proxies;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RegistryViews(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.projects = new RegistryViewsProjects(client);

        this.proxies = new RegistryViewsProxies(client);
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
    public RegistryViewsProjects projects() {
        return projects;
    }

    /**
     * The {@code proxies} operations.
     *
     * @return the operations
     */
    public RegistryViewsProxies proxies() {
        return proxies;
    }

    /**
     * List the repositories under the harbor's registry, **filtered by the caller's Hyperfluid org
     * role**.
     *
     * <p>Any org member (viewer / editor / owner) can see ALL projects in the org's registry
     * (access is now determined solely by org role, not per-project membership). A caller with no
     * org role sees an empty list. This mirrors how caas / dbaas / buckets are gated — a single
     * org-level role, no per-project membership table.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public CatalogResponse retrieveOrganizationHarborRegistryCatalog(
            final UUID organizationId, final UUID harborId) {
        return retrieveOrganizationHarborRegistryCatalog(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * List the repositories under the harbor's registry, **filtered by the caller's Hyperfluid org
     * role**.
     *
     * <p>Any org member (viewer / editor / owner) can see ALL projects in the org's registry
     * (access is now determined solely by org role, not per-project membership). A caller with no
     * org role sees an empty list. This mirrors how caas / dbaas / buckets are gated — a single
     * org-level role, no per-project membership table.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CatalogResponse retrieveOrganizationHarborRegistryCatalog(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationHarborRegistryCatalog(
                        organizationId, harborId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CatalogResponse>
            exchangeRetrieveOrganizationHarborRegistryCatalog(
                    final UUID organizationId,
                    final UUID harborId,
                    final RequestOptions requestOptions) {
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
                        .addPathSegments("registry/catalog")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(CatalogResponse.class);
    }

    /**
     * Get the GC schedule and last-run status for the harbor's registry. Reads the Registry CR
     * directly (no DB). Member role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public GcStatusResponse retrieveOrganizationHarborRegistry(
            final UUID organizationId, final UUID harborId) {
        return retrieveOrganizationHarborRegistry(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Get the GC schedule and last-run status for the harbor's registry. Reads the Registry CR
     * directly (no DB). Member role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public GcStatusResponse retrieveOrganizationHarborRegistry(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationHarborRegistry(organizationId, harborId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<GcStatusResponse> exchangeRetrieveOrganizationHarborRegistry(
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
                        .addPathSegments("registry/gc")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(GcStatusResponse.class);
    }

    /**
     * Trigger a manual GC run on the harbor's registry. Patches the Registry CR annotation <code>
     * hyperfluid.nudibranches.tech/gc-requested-at</code> to the current RFC3339 time; the operator
     * reconciler creates a one-shot Job. Editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     */
    public void registryOrganizationHarbor(final UUID organizationId, final UUID harborId) {
        registryOrganizationHarbor(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Trigger a manual GC run on the harbor's registry. Patches the Registry CR annotation <code>
     * hyperfluid.nudibranches.tech/gc-requested-at</code> to the current RFC3339 time; the operator
     * reconciler creates a one-shot Job. Editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void registryOrganizationHarbor(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        exchangeRegistryOrganizationHarbor(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRegistryOrganizationHarbor(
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
                        .addPathSegments("registry/gc")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * The usage / quota read view for the harbor's registry.
     *
     * <p>Any org member (viewer / editor / owner) can see all project usage. A caller with no org
     * role receives an empty usage response. This mirrors how caas / dbaas / buckets are gated — a
     * single org-level role, no per-project membership table.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public RegistryUsageResponse retrieveOrganizationHarborRegistryUsage(
            final UUID organizationId, final UUID harborId) {
        return retrieveOrganizationHarborRegistryUsage(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * The usage / quota read view for the harbor's registry.
     *
     * <p>Any org member (viewer / editor / owner) can see all project usage. A caller with no org
     * role receives an empty usage response. This mirrors how caas / dbaas / buckets are gated — a
     * single org-level role, no per-project membership table.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegistryUsageResponse retrieveOrganizationHarborRegistryUsage(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationHarborRegistryUsage(
                        organizationId, harborId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RegistryUsageResponse>
            exchangeRetrieveOrganizationHarborRegistryUsage(
                    final UUID organizationId,
                    final UUID harborId,
                    final RequestOptions requestOptions) {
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
                        .addPathSegments("registry/usage")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(RegistryUsageResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code projects} operations.
         *
         * @return the operations
         */
        public RegistryViewsProjects.WithRawResponse projects() {
            return RegistryViews.this.projects.withRawResponse();
        }

        /**
         * The {@code proxies} operations.
         *
         * @return the operations
         */
        public RegistryViewsProxies.WithRawResponse proxies() {
            return RegistryViews.this.proxies.withRawResponse();
        }

        /**
         * List the repositories under the harbor's registry, **filtered by the caller's Hyperfluid
         * org role**.
         *
         * <p>Any org member (viewer / editor / owner) can see ALL projects in the org's registry
         * (access is now determined solely by org role, not per-project membership). A caller with
         * no org role sees an empty list. This mirrors how caas / dbaas / buckets are gated — a
         * single org-level role, no per-project membership table.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CatalogResponse> retrieveOrganizationHarborRegistryCatalog(
                final UUID organizationId, final UUID harborId) {
            return retrieveOrganizationHarborRegistryCatalog(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * List the repositories under the harbor's registry, **filtered by the caller's Hyperfluid
         * org role**.
         *
         * <p>Any org member (viewer / editor / owner) can see ALL projects in the org's registry
         * (access is now determined solely by org role, not per-project membership). A caller with
         * no org role sees an empty list. This mirrors how caas / dbaas / buckets are gated — a
         * single org-level role, no per-project membership table.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CatalogResponse> retrieveOrganizationHarborRegistryCatalog(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return RegistryViews.this
                    .exchangeRetrieveOrganizationHarborRegistryCatalog(
                            organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Get the GC schedule and last-run status for the harbor's registry. Reads the Registry CR
         * directly (no DB). Member role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<GcStatusResponse> retrieveOrganizationHarborRegistry(
                final UUID organizationId, final UUID harborId) {
            return retrieveOrganizationHarborRegistry(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * Get the GC schedule and last-run status for the harbor's registry. Reads the Registry CR
         * directly (no DB). Member role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<GcStatusResponse> retrieveOrganizationHarborRegistry(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return RegistryViews.this
                    .exchangeRetrieveOrganizationHarborRegistry(
                            organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Trigger a manual GC run on the harbor's registry. Patches the Registry CR annotation
         * <code>hyperfluid.nudibranches.tech/gc-requested-at</code> to the current RFC3339 time;
         * the operator reconciler creates a one-shot Job. Editor role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> registryOrganizationHarbor(
                final UUID organizationId, final UUID harborId) {
            return registryOrganizationHarbor(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Trigger a manual GC run on the harbor's registry. Patches the Registry CR annotation
         * <code>hyperfluid.nudibranches.tech/gc-requested-at</code> to the current RFC3339 time;
         * the operator reconciler creates a one-shot Job. Editor role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> registryOrganizationHarbor(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return RegistryViews.this
                    .exchangeRegistryOrganizationHarbor(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * The usage / quota read view for the harbor's registry.
         *
         * <p>Any org member (viewer / editor / owner) can see all project usage. A caller with no
         * org role receives an empty usage response. This mirrors how caas / dbaas / buckets are
         * gated — a single org-level role, no per-project membership table.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RegistryUsageResponse> retrieveOrganizationHarborRegistryUsage(
                final UUID organizationId, final UUID harborId) {
            return retrieveOrganizationHarborRegistryUsage(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * The usage / quota read view for the harbor's registry.
         *
         * <p>Any org member (viewer / editor / owner) can see all project usage. A caller with no
         * org role receives an empty usage response. This mirrors how caas / dbaas / buckets are
         * gated — a single org-level role, no per-project membership table.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegistryUsageResponse> retrieveOrganizationHarborRegistryUsage(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return RegistryViews.this
                    .exchangeRetrieveOrganizationHarborRegistryUsage(
                            organizationId, harborId, requestOptions)
                    .sendRaw();
        }
    }
}
