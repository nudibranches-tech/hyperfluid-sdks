// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.LinkForgejoCredentialRequest;
import cloud.hyperfluid.models.LinkForgejoCredentialResponse;
import cloud.hyperfluid.models.PreviewImageSourceRequest;
import cloud.hyperfluid.models.PreviewImageSourceResponse;
import cloud.hyperfluid.models.TestGitCredentialRequest;
import cloud.hyperfluid.models.TestGitCredentialResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code container_apps_git_source.harbors.container_apps} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class ContainerAppsGitSourceHarborsContainerApps {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ContainerAppsGitSourceHarborsContainerApps(HyperfluidHttpClient client) {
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param linkForgejoCredentialRequest the request body
     * @return the response body
     */
    public LinkForgejoCredentialResponse imageSourceForgejoCredential(
            final UUID organizationId,
            final UUID harborId,
            final LinkForgejoCredentialRequest linkForgejoCredentialRequest) {
        return imageSourceForgejoCredential(
                organizationId, harborId, linkForgejoCredentialRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param linkForgejoCredentialRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LinkForgejoCredentialResponse imageSourceForgejoCredential(
            final UUID organizationId,
            final UUID harborId,
            final LinkForgejoCredentialRequest linkForgejoCredentialRequest,
            final RequestOptions requestOptions) {
        return exchangeImageSourceForgejoCredential(
                        organizationId, harborId, linkForgejoCredentialRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<LinkForgejoCredentialResponse>
            exchangeImageSourceForgejoCredential(
                    final UUID organizationId,
                    final UUID harborId,
                    final LinkForgejoCredentialRequest linkForgejoCredentialRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(linkForgejoCredentialRequest, "body");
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
                        .addPathSegments("container-apps/image-source/forgejo-credential")
                        .build();
        return client.call("POST", url)
                .json(linkForgejoCredentialRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(LinkForgejoCredentialResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param previewImageSourceRequest the request body
     * @return the response body
     */
    public PreviewImageSourceResponse previewImageSource(
            final UUID organizationId,
            final UUID harborId,
            final PreviewImageSourceRequest previewImageSourceRequest) {
        return previewImageSource(
                organizationId, harborId, previewImageSourceRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param previewImageSourceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PreviewImageSourceResponse previewImageSource(
            final UUID organizationId,
            final UUID harborId,
            final PreviewImageSourceRequest previewImageSourceRequest,
            final RequestOptions requestOptions) {
        return exchangePreviewImageSource(
                        organizationId, harborId, previewImageSourceRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PreviewImageSourceResponse> exchangePreviewImageSource(
            final UUID organizationId,
            final UUID harborId,
            final PreviewImageSourceRequest previewImageSourceRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(previewImageSourceRequest, "body");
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
                        .addPathSegments("container-apps/image-source/preview")
                        .build();
        return client.call("POST", url)
                .json(previewImageSourceRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "429")
                .options(requestOptions)
                .returning(PreviewImageSourceResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param testGitCredentialRequest the request body
     * @return the response body
     */
    public TestGitCredentialResponse testGitCredential(
            final UUID organizationId,
            final UUID harborId,
            final TestGitCredentialRequest testGitCredentialRequest) {
        return testGitCredential(
                organizationId, harborId, testGitCredentialRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param testGitCredentialRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TestGitCredentialResponse testGitCredential(
            final UUID organizationId,
            final UUID harborId,
            final TestGitCredentialRequest testGitCredentialRequest,
            final RequestOptions requestOptions) {
        return exchangeTestGitCredential(
                        organizationId, harborId, testGitCredentialRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<TestGitCredentialResponse> exchangeTestGitCredential(
            final UUID organizationId,
            final UUID harborId,
            final TestGitCredentialRequest testGitCredentialRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(testGitCredentialRequest, "body");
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
                        .addPathSegments("container-apps/image-source/test-credential")
                        .build();
        return client.call("POST", url)
                .json(testGitCredentialRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "429")
                .options(requestOptions)
                .returning(TestGitCredentialResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param linkForgejoCredentialRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<LinkForgejoCredentialResponse> imageSourceForgejoCredential(
                final UUID organizationId,
                final UUID harborId,
                final LinkForgejoCredentialRequest linkForgejoCredentialRequest) {
            return imageSourceForgejoCredential(
                    organizationId, harborId, linkForgejoCredentialRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param linkForgejoCredentialRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LinkForgejoCredentialResponse> imageSourceForgejoCredential(
                final UUID organizationId,
                final UUID harborId,
                final LinkForgejoCredentialRequest linkForgejoCredentialRequest,
                final RequestOptions requestOptions) {
            return ContainerAppsGitSourceHarborsContainerApps.this
                    .exchangeImageSourceForgejoCredential(
                            organizationId, harborId, linkForgejoCredentialRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param previewImageSourceRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PreviewImageSourceResponse> previewImageSource(
                final UUID organizationId,
                final UUID harborId,
                final PreviewImageSourceRequest previewImageSourceRequest) {
            return previewImageSource(
                    organizationId, harborId, previewImageSourceRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param previewImageSourceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PreviewImageSourceResponse> previewImageSource(
                final UUID organizationId,
                final UUID harborId,
                final PreviewImageSourceRequest previewImageSourceRequest,
                final RequestOptions requestOptions) {
            return ContainerAppsGitSourceHarborsContainerApps.this
                    .exchangePreviewImageSource(
                            organizationId, harborId, previewImageSourceRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param testGitCredentialRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<TestGitCredentialResponse> testGitCredential(
                final UUID organizationId,
                final UUID harborId,
                final TestGitCredentialRequest testGitCredentialRequest) {
            return testGitCredential(
                    organizationId, harborId, testGitCredentialRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param testGitCredentialRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TestGitCredentialResponse> testGitCredential(
                final UUID organizationId,
                final UUID harborId,
                final TestGitCredentialRequest testGitCredentialRequest,
                final RequestOptions requestOptions) {
            return ContainerAppsGitSourceHarborsContainerApps.this
                    .exchangeTestGitCredential(
                            organizationId, harborId, testGitCredentialRequest, requestOptions)
                    .sendRaw();
        }
    }
}
