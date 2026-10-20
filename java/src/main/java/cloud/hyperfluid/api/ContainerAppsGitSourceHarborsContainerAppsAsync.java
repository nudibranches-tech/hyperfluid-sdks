// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.LinkForgejoCredentialRequest;
import cloud.hyperfluid.models.LinkForgejoCredentialResponse;
import cloud.hyperfluid.models.PreviewImageSourceRequest;
import cloud.hyperfluid.models.PreviewImageSourceResponse;
import cloud.hyperfluid.models.TestGitCredentialRequest;
import cloud.hyperfluid.models.TestGitCredentialResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code container_apps_git_source.harbors.container_apps} operations, without blocking: each
 * method returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ContainerAppsGitSourceHarborsContainerAppsAsync {
    private final ContainerAppsGitSourceHarborsContainerApps sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ContainerAppsGitSourceHarborsContainerAppsAsync(
            ContainerAppsGitSourceHarborsContainerApps sync) {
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param linkForgejoCredentialRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<LinkForgejoCredentialResponse> imageSourceForgejoCredential(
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
     * @return the response body, once received
     */
    public CompletableFuture<LinkForgejoCredentialResponse> imageSourceForgejoCredential(
            final UUID organizationId,
            final UUID harborId,
            final LinkForgejoCredentialRequest linkForgejoCredentialRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeImageSourceForgejoCredential(
                        organizationId, harborId, linkForgejoCredentialRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param previewImageSourceRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PreviewImageSourceResponse> previewImageSource(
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
     * @return the response body, once received
     */
    public CompletableFuture<PreviewImageSourceResponse> previewImageSource(
            final UUID organizationId,
            final UUID harborId,
            final PreviewImageSourceRequest previewImageSourceRequest,
            final RequestOptions requestOptions) {
        return sync.exchangePreviewImageSource(
                        organizationId, harborId, previewImageSourceRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param testGitCredentialRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<TestGitCredentialResponse> testGitCredential(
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
     * @return the response body, once received
     */
    public CompletableFuture<TestGitCredentialResponse> testGitCredential(
            final UUID organizationId,
            final UUID harborId,
            final TestGitCredentialRequest testGitCredentialRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeTestGitCredential(
                        organizationId, harborId, testGitCredentialRequest, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkForgejoCredentialResponse>>
                imageSourceForgejoCredential(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkForgejoCredentialResponse>>
                imageSourceForgejoCredential(
                        final UUID organizationId,
                        final UUID harborId,
                        final LinkForgejoCredentialRequest linkForgejoCredentialRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeImageSourceForgejoCredential(
                            organizationId, harborId, linkForgejoCredentialRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param previewImageSourceRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewImageSourceResponse>> previewImageSource(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewImageSourceResponse>> previewImageSource(
                final UUID organizationId,
                final UUID harborId,
                final PreviewImageSourceRequest previewImageSourceRequest,
                final RequestOptions requestOptions) {
            return sync.exchangePreviewImageSource(
                            organizationId, harborId, previewImageSourceRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param testGitCredentialRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestGitCredentialResponse>> testGitCredential(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestGitCredentialResponse>> testGitCredential(
                final UUID organizationId,
                final UUID harborId,
                final TestGitCredentialRequest testGitCredentialRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeTestGitCredential(
                            organizationId, harborId, testGitCredentialRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
