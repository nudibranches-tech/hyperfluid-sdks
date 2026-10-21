// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ImageScan;
import cloud.hyperfluid.models.TagsResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code registry_views.projects.images} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class RegistryViewsProjectsImages {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RegistryViewsProjectsImages(HyperfluidHttpClient client) {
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
     * Delete a whole image: resolve every tag's digest and delete each manifest. Editor role.
     * Idempotent in spirit — an image with no tags is a no-op <code>204</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param projectId the {@code project_id} path parameter
     * @param image the {@code image} path parameter
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image) {
        delete(organizationId, harborId, projectId, image, RequestOptions.none());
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
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, projectId, image, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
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
    public void deleteManifest(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final String digest) {
        deleteManifest(organizationId, harborId, projectId, image, digest, RequestOptions.none());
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
    public void deleteManifest(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final String digest,
            final RequestOptions requestOptions) {
        exchangeDeleteManifest(organizationId, harborId, projectId, image, digest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteManifest(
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
    public ImageScan retrieveScan(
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
     * @return the response body
     */
    public ImageScan retrieveScan(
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
     * @return the response body
     */
    public ImageScan retrieveScan(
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
     * @return the response body
     */
    public ImageScan retrieveScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsProjectsImagesRetrieveScanOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveScan(
                        organizationId, harborId, projectId, image, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ImageScan> exchangeRetrieveScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsProjectsImagesRetrieveScanOptions options,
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
    public ImageScan scan(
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
     * @return the response body
     */
    public ImageScan scan(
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
     * @return the response body
     */
    public ImageScan scan(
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
     * @return the response body
     */
    public ImageScan scan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsProjectsImagesScanOptions options,
            final RequestOptions requestOptions) {
        return exchangeScan(organizationId, harborId, projectId, image, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ImageScan> exchangeScan(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RegistryViewsProjectsImagesScanOptions options,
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
    public TagsResponse listTags(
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
     * @return the response body
     */
    public TagsResponse listTags(
            final UUID organizationId,
            final UUID harborId,
            final UUID projectId,
            final String image,
            final RequestOptions requestOptions) {
        return exchangeListTags(organizationId, harborId, projectId, image, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TagsResponse> exchangeListTags(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return RegistryViewsProjectsImages.this
                    .exchangeDelete(organizationId, harborId, projectId, image, requestOptions)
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
        public ApiResponse<Void> deleteManifest(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteManifest(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final String digest,
                final RequestOptions requestOptions) {
            return RegistryViewsProjectsImages.this
                    .exchangeDeleteManifest(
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
        public ApiResponse<ImageScan> retrieveScan(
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
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> retrieveScan(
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
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> retrieveScan(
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
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> retrieveScan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsProjectsImagesRetrieveScanOptions options,
                final RequestOptions requestOptions) {
            return RegistryViewsProjectsImages.this
                    .exchangeRetrieveScan(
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
        public ApiResponse<ImageScan> scan(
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
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> scan(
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
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> scan(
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
         * @return the status, headers and body
         */
        public ApiResponse<ImageScan> scan(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RegistryViewsProjectsImagesScanOptions options,
                final RequestOptions requestOptions) {
            return RegistryViewsProjectsImages.this
                    .exchangeScan(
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
        public ApiResponse<TagsResponse> listTags(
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
         * @return the status, headers and body
         */
        public ApiResponse<TagsResponse> listTags(
                final UUID organizationId,
                final UUID harborId,
                final UUID projectId,
                final String image,
                final RequestOptions requestOptions) {
            return RegistryViewsProjectsImages.this
                    .exchangeListTags(organizationId, harborId, projectId, image, requestOptions)
                    .sendRaw();
        }
    }
}
