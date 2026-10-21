// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ImageScan;
import cloud.hyperfluid.models.TagsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code registry_views.projects.images} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegistryViewsProjectsImagesAsync {
    private final RegistryViewsProjectsImages sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegistryViewsProjectsImagesAsync(RegistryViewsProjectsImages sync) {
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
     * Delete a whole image: resolve every tag's digest and delete each manifest. Editor role.
     * Idempotent in spirit — an image with no tags is a no-op <code>204</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image) {
        return delete(organizationId, harborId, projectId, image, RequestOptions.none());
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
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, projectId, image, requestOptions)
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
    public CompletableFuture<Void> deleteManifest(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final String digest) {
        return deleteManifest(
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
    public CompletableFuture<Void> deleteManifest(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final String digest,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteManifest(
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
    public CompletableFuture<ImageScan> retrieveScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image) {
        return retrieveScan(
                organizationId,
                harborId,
                projectId,
                image,
                RegistryViewsProjectsImagesRetrieveScanOptions.none(),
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
    public CompletableFuture<ImageScan> retrieveScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsProjectsImagesRetrieveScanOptions options) {
        return retrieveScan(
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
    public CompletableFuture<ImageScan> retrieveScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return retrieveScan(
                organizationId,
                harborId,
                projectId,
                image,
                RegistryViewsProjectsImagesRetrieveScanOptions.none(),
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
    public CompletableFuture<ImageScan> retrieveScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsProjectsImagesRetrieveScanOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveScan(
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
    public CompletableFuture<ImageScan> scan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image) {
        return scan(
                organizationId,
                harborId,
                projectId,
                image,
                RegistryViewsProjectsImagesScanOptions.none(),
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
    public CompletableFuture<ImageScan> scan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsProjectsImagesScanOptions options) {
        return scan(organizationId, harborId, projectId, image, options, RequestOptions.none());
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
    public CompletableFuture<ImageScan> scan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return scan(
                organizationId,
                harborId,
                projectId,
                image,
                RegistryViewsProjectsImagesScanOptions.none(),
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
    public CompletableFuture<ImageScan> scan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsProjectsImagesScanOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeScan(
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
    public CompletableFuture<TagsResponse> listTags(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image) {
        return listTags(organizationId, harborId, projectId, image, RequestOptions.none());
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
    public CompletableFuture<TagsResponse> listTags(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return sync.exchangeListTags(organizationId, harborId, projectId, image, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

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
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image) {
            return delete(organizationId, harborId, projectId, image, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, projectId, image, requestOptions)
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
        public CompletableFuture<ApiResponse<Void>> deleteManifest(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final String digest) {
            return deleteManifest(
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
        public CompletableFuture<ApiResponse<Void>> deleteManifest(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final String digest,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteManifest(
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
        public CompletableFuture<ApiResponse<ImageScan>> retrieveScan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image) {
            return retrieveScan(
                    organizationId,
                    harborId,
                    projectId,
                    image,
                    RegistryViewsProjectsImagesRetrieveScanOptions.none(),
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
        public CompletableFuture<ApiResponse<ImageScan>> retrieveScan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsProjectsImagesRetrieveScanOptions options) {
            return retrieveScan(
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
        public CompletableFuture<ApiResponse<ImageScan>> retrieveScan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return retrieveScan(
                    organizationId,
                    harborId,
                    projectId,
                    image,
                    RegistryViewsProjectsImagesRetrieveScanOptions.none(),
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
        public CompletableFuture<ApiResponse<ImageScan>> retrieveScan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsProjectsImagesRetrieveScanOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveScan(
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
        public CompletableFuture<ApiResponse<ImageScan>> scan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image) {
            return scan(
                    organizationId,
                    harborId,
                    projectId,
                    image,
                    RegistryViewsProjectsImagesScanOptions.none(),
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
        public CompletableFuture<ApiResponse<ImageScan>> scan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsProjectsImagesScanOptions options) {
            return scan(organizationId, harborId, projectId, image, options, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<ImageScan>> scan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return scan(
                    organizationId,
                    harborId,
                    projectId,
                    image,
                    RegistryViewsProjectsImagesScanOptions.none(),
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
        public CompletableFuture<ApiResponse<ImageScan>> scan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsProjectsImagesScanOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeScan(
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
        public CompletableFuture<ApiResponse<TagsResponse>> listTags(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image) {
            return listTags(organizationId, harborId, projectId, image, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<TagsResponse>> listTags(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return sync.exchangeListTags(organizationId, harborId, projectId, image, requestOptions)
                    .sendRawAsync();
        }
    }
}
