// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CatalogResponse;
import cloud.hyperfluid.models.GcStatusResponse;
import cloud.hyperfluid.models.ImageScan;
import cloud.hyperfluid.models.RegistryUsageResponse;
import cloud.hyperfluid.models.TagsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code registry_views} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegistryViewsAsync {
    private final RegistryViews sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegistryViewsAsync(RegistryViews sync) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CatalogResponse> retrieveOrganizationHarborRegistryCatalog(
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
     * @return the response body, once received
     */
    public CompletableFuture<CatalogResponse> retrieveOrganizationHarborRegistryCatalog(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborRegistryCatalog(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * Get the GC schedule and last-run status for the harbor's registry. Reads the Registry CR
     * directly (no DB). Member role.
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
     * Get the GC schedule and last-run status for the harbor's registry. Reads the Registry CR
     * directly (no DB). Member role.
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
     * Trigger a manual GC run on the harbor's registry. Patches the Registry CR annotation <code>
     * hyperfluid.nudibranches.tech/gc-requested-at</code> to the current RFC3339 time; the operator
     * reconciler creates a one-shot Job. Editor role.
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
     * Trigger a manual GC run on the harbor's registry. Patches the Registry CR annotation <code>
     * hyperfluid.nudibranches.tech/gc-requested-at</code> to the current RFC3339 time; the operator
     * reconciler creates a one-shot Job. Editor role.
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
     * Delete a whole image: resolve every tag's digest and delete each manifest. Editor role.
     * Idempotent in spirit — an image with no tags is a no-op <code>204</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborRegistryProjectImage(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationHarborRegistryProjectImage(
                        organizationId, harborId, projectId, image, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborRegistryProjectImageManifest(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborRegistryProjectImageManifest(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final String digest,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationHarborRegistryProjectImageManifest(
                        organizationId, harborId, projectId, image, digest, requestOptions)
                .sendAsync();
    }

    /**
     * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
     * caller has no org role or the digest has no recorded scan.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ImageScan> retrieveOrganizationHarborRegistryProjectImageScan(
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
     * @return the response body, once received
     */
    public CompletableFuture<ImageScan> retrieveOrganizationHarborRegistryProjectImageScan(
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
     * @return the response body, once received
     */
    public CompletableFuture<ImageScan> retrieveOrganizationHarborRegistryProjectImageScan(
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
     * @return the response body, once received
     */
    public CompletableFuture<ImageScan> retrieveOrganizationHarborRegistryProjectImageScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborRegistryProjectImageScan(
                        organizationId, harborId, projectId, image, options, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ImageScan> scanOrganizationHarborRegistryProjectImage(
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
     * @return the response body, once received
     */
    public CompletableFuture<ImageScan> scanOrganizationHarborRegistryProjectImage(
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
     * @return the response body, once received
     */
    public CompletableFuture<ImageScan> scanOrganizationHarborRegistryProjectImage(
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
     * @return the response body, once received
     */
    public CompletableFuture<ImageScan> scanOrganizationHarborRegistryProjectImage(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsScanOrganizationHarborRegistryProjectImageOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeScanOrganizationHarborRegistryProjectImage(
                        organizationId, harborId, projectId, image, options, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<TagsResponse> listOrganizationHarborRegistryProjectImageTags(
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
     * @return the response body, once received
     */
    public CompletableFuture<TagsResponse> listOrganizationHarborRegistryProjectImageTags(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationHarborRegistryProjectImageTags(
                        organizationId, harborId, projectId, image, requestOptions)
                .sendAsync();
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
     * <p>Any org member (viewer / editor / owner) can see all project usage. A caller with no org
     * role receives an empty usage response. This mirrors how caas / dbaas / buckets are gated — a
     * single org-level role, no per-project membership table.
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogResponse>>
                retrieveOrganizationHarborRegistryCatalog(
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
         * Get the GC schedule and last-run status for the harbor's registry. Reads the Registry CR
         * directly (no DB). Member role.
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
         * Get the GC schedule and last-run status for the harbor's registry. Reads the Registry CR
         * directly (no DB). Member role.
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
         * Trigger a manual GC run on the harbor's registry. Patches the Registry CR annotation
         * <code>hyperfluid.nudibranches.tech/gc-requested-at</code> to the current RFC3339 time;
         * the operator reconciler creates a one-shot Job. Editor role.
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
         * Trigger a manual GC run on the harbor's registry. Patches the Registry CR annotation
         * <code>hyperfluid.nudibranches.tech/gc-requested-at</code> to the current RFC3339 time;
         * the operator reconciler creates a one-shot Job. Editor role.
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
         * Delete a whole image: resolve every tag's digest and delete each manifest. Editor role.
         * Idempotent in spirit — an image with no tags is a no-op <code>204</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationHarborRegistryProjectImage(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationHarborRegistryProjectImage(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationHarborRegistryProjectImage(
                            organizationId, harborId, projectId, image, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>>
                deleteOrganizationHarborRegistryProjectImageManifest(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>>
                deleteOrganizationHarborRegistryProjectImageManifest(
                        final UUID organizationId,
                        final UUID harborId,
                        final UUID projectId,
                        final String image,
                        final String digest,
                        final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationHarborRegistryProjectImageManifest(
                            organizationId, harborId, projectId, image, digest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Fetch the stored scan report for an image reference's digest. <code>404</code> when the
         * caller has no org role or the digest has no recorded scan.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param projectId the {@code project_id} path parameter
         * @param image the {@code image} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScan>>
                retrieveOrganizationHarborRegistryProjectImageScan(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScan>>
                retrieveOrganizationHarborRegistryProjectImageScan(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScan>>
                retrieveOrganizationHarborRegistryProjectImageScan(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScan>>
                retrieveOrganizationHarborRegistryProjectImageScan(
                        final UUID organizationId,
                        final UUID harborId,
                        final UUID projectId,
                        final String image,
                        final RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions
                                options,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborRegistryProjectImageScan(
                            organizationId, harborId, projectId, image, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScan>> scanOrganizationHarborRegistryProjectImage(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScan>> scanOrganizationHarborRegistryProjectImage(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScan>> scanOrganizationHarborRegistryProjectImage(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ImageScan>> scanOrganizationHarborRegistryProjectImage(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsScanOrganizationHarborRegistryProjectImageOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeScanOrganizationHarborRegistryProjectImage(
                            organizationId, harborId, projectId, image, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagsResponse>>
                listOrganizationHarborRegistryProjectImageTags(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagsResponse>>
                listOrganizationHarborRegistryProjectImageTags(
                        final UUID organizationId,
                        final UUID harborId,
                        final UUID projectId,
                        final String image,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationHarborRegistryProjectImageTags(
                            organizationId, harborId, projectId, image, requestOptions)
                    .sendRawAsync();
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
         * <p>Any org member (viewer / editor / owner) can see all project usage. A caller with no
         * org role receives an empty usage response. This mirrors how caas / dbaas / buckets are
         * gated — a single org-level role, no per-project membership table.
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
