// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CatalogResponse;
import cloud.hyperfluid.models.GcStatusResponse;
import cloud.hyperfluid.models.ImageScan;
import cloud.hyperfluid.models.RegistryUsageResponse;
import cloud.hyperfluid.models.TagsResponse;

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

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RegistryViews(HyperfluidHttpClient client) {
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
     * Delete a whole image: resolve every tag's digest and delete each manifest. Editor role.
     * Idempotent in spirit — an image with no tags is a no-op <code>204</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     */
    public void deleteOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image) {
        deleteOrganizationHarborRegistryProjectImage(
                organizationId, harborId, projectId, image, RequestOptions.none());
    }

    /**
     * Delete a whole image: resolve every tag's digest and delete each manifest. Editor role.
     * Idempotent in spirit — an image with no tags is a no-op <code>204</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationHarborRegistryProjectImage(
                        organizationId, harborId, projectId, image, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(projectId, "project_id");
        Objects.requireNonNull(image, "image");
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
                        .addPathSegments("registry/projects")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "project_id",
                                        Utils.encodePathParam(
                                                "project_id", projectId, "simple", false)))
                        .addPathSegments("images")
                        .addPathSegment(Utils.pathSegment("image", image))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Delete a single manifest by digest. Every tag pointing at this digest is removed with it
     * (registry v2 deletes by digest). Editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param digest the {@code digest} path parameter
     */
    public void deleteOrganizationHarborRegistryProjectImageManifest(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final String digest) {
        deleteOrganizationHarborRegistryProjectImageManifest(
                organizationId, harborId, projectId, image, digest, RequestOptions.none());
    }

    /**
     * Delete a single manifest by digest. Every tag pointing at this digest is removed with it
     * (registry v2 deletes by digest). Editor role.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param digest the {@code digest} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationHarborRegistryProjectImageManifest(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final String digest,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationHarborRegistryProjectImageManifest(
                        organizationId, harborId, projectId, image, digest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void>
            exchangeDeleteOrganizationHarborRegistryProjectImageManifest(
                    final UUID organizationId,
                    final UUID harborId,
                    final UUID projectId,
                    final String image,
                    final String digest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(projectId, "project_id");
        Objects.requireNonNull(image, "image");
        Objects.requireNonNull(digest, "digest");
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
                        .addPathSegments("registry/projects")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "project_id",
                                        Utils.encodePathParam(
                                                "project_id", projectId, "simple", false)))
                        .addPathSegments("images")
                        .addPathSegment(Utils.pathSegment("image", image))
                        .addPathSegments("manifests")
                        .addPathSegment(Utils.pathSegment("digest", digest))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
     * caller has no org role or the digest has no recorded scan.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @return the response body
     */
    public ImageScan retrieveOrganizationHarborRegistryProjectImageScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image) {
        return retrieveOrganizationHarborRegistryProjectImageScan(
                organizationId,
                harborId,
                projectId,
                image,
                RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions.none(),
                RequestOptions.none());
    }

    /**
     * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
     * caller has no org role or the digest has no recorded scan.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ImageScan retrieveOrganizationHarborRegistryProjectImageScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions options) {
        return retrieveOrganizationHarborRegistryProjectImageScan(
                organizationId, harborId, projectId, image, options, RequestOptions.none());
    }

    /**
     * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
     * caller has no org role or the digest has no recorded scan.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ImageScan retrieveOrganizationHarborRegistryProjectImageScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return retrieveOrganizationHarborRegistryProjectImageScan(
                organizationId,
                harborId,
                projectId,
                image,
                RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions.none(),
                requestOptions);
    }

    /**
     * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
     * caller has no org role or the digest has no recorded scan.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ImageScan retrieveOrganizationHarborRegistryProjectImageScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationHarborRegistryProjectImageScan(
                        organizationId, harborId, projectId, image, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ImageScan>
            exchangeRetrieveOrganizationHarborRegistryProjectImageScan(
                    final UUID organizationId,
                    final UUID harborId,
                    final UUID projectId,
                    final String image,
                    final RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions
                            options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(projectId, "project_id");
        Objects.requireNonNull(image, "image");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("registry/projects")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "project_id",
                                        Utils.encodePathParam(
                                                "project_id", projectId, "simple", false)))
                        .addPathSegments("images")
                        .addPathSegment(Utils.pathSegment("image", image))
                        .addPathSegments("scan");
        String value1 = options.reference().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("reference", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ImageScan.class);
    }

    /**
     * Request a manual scan of an image reference. Records a <code>pending</code> row and creates a
     * <code>RegistryScan</code> CR (operator → Trivy Job → report). Editor role. Idempotent:
     * re-requesting the same digest resets the row to <code>pending</code> and the CR create is a
     * no-op on the deterministic name.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @return the response body
     */
    public ImageScan scanOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image) {
        return scanOrganizationHarborRegistryProjectImage(
                organizationId,
                harborId,
                projectId,
                image,
                RegistryViewsScanOrganizationHarborRegistryProjectImageOptions.none(),
                RequestOptions.none());
    }

    /**
     * Request a manual scan of an image reference. Records a <code>pending</code> row and creates a
     * <code>RegistryScan</code> CR (operator → Trivy Job → report). Editor role. Idempotent:
     * re-requesting the same digest resets the row to <code>pending</code> and the CR create is a
     * no-op on the deterministic name.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ImageScan scanOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsScanOrganizationHarborRegistryProjectImageOptions options) {
        return scanOrganizationHarborRegistryProjectImage(
                organizationId, harborId, projectId, image, options, RequestOptions.none());
    }

    /**
     * Request a manual scan of an image reference. Records a <code>pending</code> row and creates a
     * <code>RegistryScan</code> CR (operator → Trivy Job → report). Editor role. Idempotent:
     * re-requesting the same digest resets the row to <code>pending</code> and the CR create is a
     * no-op on the deterministic name.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ImageScan scanOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return scanOrganizationHarborRegistryProjectImage(
                organizationId,
                harborId,
                projectId,
                image,
                RegistryViewsScanOrganizationHarborRegistryProjectImageOptions.none(),
                requestOptions);
    }

    /**
     * Request a manual scan of an image reference. Records a <code>pending</code> row and creates a
     * <code>RegistryScan</code> CR (operator → Trivy Job → report). Editor role. Idempotent:
     * re-requesting the same digest resets the row to <code>pending</code> and the CR create is a
     * no-op on the deterministic name.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ImageScan scanOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsScanOrganizationHarborRegistryProjectImageOptions options,
            final RequestOptions requestOptions) {
        return exchangeScanOrganizationHarborRegistryProjectImage(
                        organizationId, harborId, projectId, image, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ImageScan> exchangeScanOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsScanOrganizationHarborRegistryProjectImageOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(projectId, "project_id");
        Objects.requireNonNull(image, "image");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("registry/projects")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "project_id",
                                        Utils.encodePathParam(
                                                "project_id", projectId, "simple", false)))
                        .addPathSegments("images")
                        .addPathSegment(Utils.pathSegment("image", image))
                        .addPathSegments("scan");
        String value1 = options.reference().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("reference", value1);
        }
        return client.call("POST", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ImageScan.class);
    }

    /**
     * List tags for <code>&lt;harbor&gt;/&lt;project&gt;/&lt;image&gt;</code>, with each tag's
     * manifest digest and best-effort size, **gated on the caller's Hyperfluid org role**.
     *
     * <p>Any org member (viewer / editor / owner) can read tags for any project in the harbor's
     * registry. A caller with no org role gets <code>404</code> (indistinguishable from "no such
     * project" — no existence leak). This mirrors how caas / dbaas / buckets are gated — a single
     * org-level role, no per-project membership table.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @return the response body
     */
    public TagsResponse listOrganizationHarborRegistryProjectImageTags(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image) {
        return listOrganizationHarborRegistryProjectImageTags(
                organizationId, harborId, projectId, image, RequestOptions.none());
    }

    /**
     * List tags for <code>&lt;harbor&gt;/&lt;project&gt;/&lt;image&gt;</code>, with each tag's
     * manifest digest and best-effort size, **gated on the caller's Hyperfluid org role**.
     *
     * <p>Any org member (viewer / editor / owner) can read tags for any project in the harbor's
     * registry. A caller with no org role gets <code>404</code> (indistinguishable from "no such
     * project" — no existence leak). This mirrors how caas / dbaas / buckets are gated — a single
     * org-level role, no per-project membership table.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TagsResponse listOrganizationHarborRegistryProjectImageTags(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationHarborRegistryProjectImageTags(
                        organizationId, harborId, projectId, image, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<TagsResponse>
            exchangeListOrganizationHarborRegistryProjectImageTags(
                    final UUID organizationId,
                    final UUID harborId,
                    final UUID projectId,
                    final String image,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(projectId, "project_id");
        Objects.requireNonNull(image, "image");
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
                        .addPathSegments("registry/projects")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "project_id",
                                        Utils.encodePathParam(
                                                "project_id", projectId, "simple", false)))
                        .addPathSegments("images")
                        .addPathSegment(Utils.pathSegment("image", image))
                        .addPathSegments("tags")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(TagsResponse.class);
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
         * Delete a whole image: resolve every tag's digest and delete each manifest. Editor role.
         * Idempotent in spirit — an image with no tags is a no-op <code>204</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborRegistryProjectImage(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image) {
            return deleteOrganizationHarborRegistryProjectImage(
                    organizationId, harborId, projectId, image, RequestOptions.none());
        }

        /**
         * Delete a whole image: resolve every tag's digest and delete each manifest. Editor role.
         * Idempotent in spirit — an image with no tags is a no-op <code>204</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborRegistryProjectImage(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return RegistryViews.this
                    .exchangeDeleteOrganizationHarborRegistryProjectImage(
                            organizationId, harborId, projectId, image, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a single manifest by digest. Every tag pointing at this digest is removed with it
         * (registry v2 deletes by digest). Editor role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param digest the {@code digest} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborRegistryProjectImageManifest(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final String digest) {
            return deleteOrganizationHarborRegistryProjectImageManifest(
                    organizationId, harborId, projectId, image, digest, RequestOptions.none());
        }

        /**
         * Delete a single manifest by digest. Every tag pointing at this digest is removed with it
         * (registry v2 deletes by digest). Editor role.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param digest the {@code digest} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborRegistryProjectImageManifest(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final String digest,
                final RequestOptions requestOptions) {
            return RegistryViews.this
                    .exchangeDeleteOrganizationHarborRegistryProjectImageManifest(
                            organizationId, harborId, projectId, image, digest, requestOptions)
                    .sendRaw();
        }

        /**
         * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
         * caller has no org role or the digest has no recorded scan.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> retrieveOrganizationHarborRegistryProjectImageScan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image) {
            return retrieveOrganizationHarborRegistryProjectImageScan(
                    organizationId,
                    harborId,
                    projectId,
                    image,
                    RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
         * caller has no org role or the digest has no recorded scan.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> retrieveOrganizationHarborRegistryProjectImageScan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions
                        options) {
            return retrieveOrganizationHarborRegistryProjectImageScan(
                    organizationId, harborId, projectId, image, options, RequestOptions.none());
        }

        /**
         * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
         * caller has no org role or the digest has no recorded scan.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> retrieveOrganizationHarborRegistryProjectImageScan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return retrieveOrganizationHarborRegistryProjectImageScan(
                    organizationId,
                    harborId,
                    projectId,
                    image,
                    RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions.none(),
                    requestOptions);
        }

        /**
         * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
         * caller has no org role or the digest has no recorded scan.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> retrieveOrganizationHarborRegistryProjectImageScan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions
                        options,
                final RequestOptions requestOptions) {
            return RegistryViews.this
                    .exchangeRetrieveOrganizationHarborRegistryProjectImageScan(
                            organizationId, harborId, projectId, image, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Request a manual scan of an image reference. Records a <code>pending</code> row and
         * creates a <code>RegistryScan</code> CR (operator → Trivy Job → report). Editor role.
         * Idempotent: re-requesting the same digest resets the row to <code>pending</code> and the
         * CR create is a no-op on the deterministic name.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> scanOrganizationHarborRegistryProjectImage(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image) {
            return scanOrganizationHarborRegistryProjectImage(
                    organizationId,
                    harborId,
                    projectId,
                    image,
                    RegistryViewsScanOrganizationHarborRegistryProjectImageOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Request a manual scan of an image reference. Records a <code>pending</code> row and
         * creates a <code>RegistryScan</code> CR (operator → Trivy Job → report). Editor role.
         * Idempotent: re-requesting the same digest resets the row to <code>pending</code> and the
         * CR create is a no-op on the deterministic name.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> scanOrganizationHarborRegistryProjectImage(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsScanOrganizationHarborRegistryProjectImageOptions options) {
            return scanOrganizationHarborRegistryProjectImage(
                    organizationId, harborId, projectId, image, options, RequestOptions.none());
        }

        /**
         * Request a manual scan of an image reference. Records a <code>pending</code> row and
         * creates a <code>RegistryScan</code> CR (operator → Trivy Job → report). Editor role.
         * Idempotent: re-requesting the same digest resets the row to <code>pending</code> and the
         * CR create is a no-op on the deterministic name.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> scanOrganizationHarborRegistryProjectImage(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return scanOrganizationHarborRegistryProjectImage(
                    organizationId,
                    harborId,
                    projectId,
                    image,
                    RegistryViewsScanOrganizationHarborRegistryProjectImageOptions.none(),
                    requestOptions);
        }

        /**
         * Request a manual scan of an image reference. Records a <code>pending</code> row and
         * creates a <code>RegistryScan</code> CR (operator → Trivy Job → report). Editor role.
         * Idempotent: re-requesting the same digest resets the row to <code>pending</code> and the
         * CR create is a no-op on the deterministic name.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> scanOrganizationHarborRegistryProjectImage(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsScanOrganizationHarborRegistryProjectImageOptions options,
                final RequestOptions requestOptions) {
            return RegistryViews.this
                    .exchangeScanOrganizationHarborRegistryProjectImage(
                            organizationId, harborId, projectId, image, options, requestOptions)
                    .sendRaw();
        }

        /**
         * List tags for <code>&lt;harbor&gt;/&lt;project&gt;/&lt;image&gt;</code>, with each tag's
         * manifest digest and best-effort size, **gated on the caller's Hyperfluid org role**.
         *
         * <p>Any org member (viewer / editor / owner) can read tags for any project in the harbor's
         * registry. A caller with no org role gets <code>404</code> (indistinguishable from "no
         * such project" — no existence leak). This mirrors how caas / dbaas / buckets are gated — a
         * single org-level role, no per-project membership table.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TagsResponse> listOrganizationHarborRegistryProjectImageTags(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image) {
            return listOrganizationHarborRegistryProjectImageTags(
                    organizationId, harborId, projectId, image, RequestOptions.none());
        }

        /**
         * List tags for <code>&lt;harbor&gt;/&lt;project&gt;/&lt;image&gt;</code>, with each tag's
         * manifest digest and best-effort size, **gated on the caller's Hyperfluid org role**.
         *
         * <p>Any org member (viewer / editor / owner) can read tags for any project in the harbor's
         * registry. A caller with no org role gets <code>404</code> (indistinguishable from "no
         * such project" — no existence leak). This mirrors how caas / dbaas / buckets are gated — a
         * single org-level role, no per-project membership table.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TagsResponse> listOrganizationHarborRegistryProjectImageTags(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return RegistryViews.this
                    .exchangeListOrganizationHarborRegistryProjectImageTags(
                            organizationId, harborId, projectId, image, requestOptions)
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
