// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CheckImageSourceResponse;
import cloud.hyperfluid.models.DetachImageSourceRequest;
import cloud.hyperfluid.models.ImageSourceSyncsPage;
import cloud.hyperfluid.models.SourceSyncEvent;
import cloud.hyperfluid.models.SyncImageSourceRequest;
import cloud.hyperfluid.models.SyncImageSourceResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code container_apps_git_source.container_apps.image_source} operations, without blocking:
 * each method returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ContainerAppsGitSourceContainerAppsImageSourceAsync {
    private final ContainerAppsGitSourceContainerAppsImageSource sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ContainerAppsGitSourceContainerAppsImageSourceAsync(
            ContainerAppsGitSourceContainerAppsImageSource sync) {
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
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CheckImageSourceResponse> check(
            final UUID organizationId, final UUID appId) {
        return check(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckImageSourceResponse> check(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeCheck(organizationId, appId, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param detachImageSourceRequest the request body, or null
     * @return the response body, once received
     */
    public CompletableFuture<Void> detach(
            final UUID organizationId,
            final UUID appId,
            final DetachImageSourceRequest detachImageSourceRequest) {
        return detach(organizationId, appId, detachImageSourceRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param detachImageSourceRequest the request body, or null
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> detach(
            final UUID organizationId,
            final UUID appId,
            final DetachImageSourceRequest detachImageSourceRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDetach(organizationId, appId, detachImageSourceRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param syncImageSourceRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SyncImageSourceResponse> sync(
            final UUID organizationId,
            final UUID appId,
            final SyncImageSourceRequest syncImageSourceRequest) {
        return sync(organizationId, appId, syncImageSourceRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param syncImageSourceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SyncImageSourceResponse> sync(
            final UUID organizationId,
            final UUID appId,
            final SyncImageSourceRequest syncImageSourceRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSync(organizationId, appId, syncImageSourceRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage>
            listSyncs(final UUID organizationId, final UUID appId) {
        return listSyncs(
                organizationId,
                appId,
                ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage>
            listSyncs(
                    final UUID organizationId,
                    final UUID appId,
                    final ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions options) {
        return listSyncs(organizationId, appId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage>
            listSyncs(
                    final UUID organizationId,
                    final UUID appId,
                    final RequestOptions requestOptions) {
        return listSyncs(
                organizationId,
                appId,
                ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage>
            listSyncs(
                    final UUID organizationId,
                    final UUID appId,
                    final ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListSyncs(organizationId, appId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListSyncs(
                                        response, organizationId, appId, options, requestOptions));
    }

    private ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage pageOfListSyncs(
            ImageSourceSyncsPage response,
            final UUID organizationId,
            final UUID appId,
            final ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions options,
            final RequestOptions requestOptions) {
        List<SourceSyncEvent> items =
                ContainerAppsGitSourceContainerAppsImageSource.itemsOfListSyncs(response);
        String next =
                ContainerAppsGitSourceContainerAppsImageSource.nextOfListSyncs(
                        response, items, options.cursor().orElse(null));
        return new ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listSyncs(
                                        organizationId,
                                        appId,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckImageSourceResponse>> check(
                final UUID organizationId, final UUID appId) {
            return check(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckImageSourceResponse>> check(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeCheck(organizationId, appId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param detachImageSourceRequest the request body, or null
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> detach(
                final UUID organizationId,
                final UUID appId,
                final DetachImageSourceRequest detachImageSourceRequest) {
            return detach(organizationId, appId, detachImageSourceRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param detachImageSourceRequest the request body, or null
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> detach(
                final UUID organizationId,
                final UUID appId,
                final DetachImageSourceRequest detachImageSourceRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDetach(
                            organizationId, appId, detachImageSourceRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param syncImageSourceRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SyncImageSourceResponse>> sync(
                final UUID organizationId,
                final UUID appId,
                final SyncImageSourceRequest syncImageSourceRequest) {
            return sync(organizationId, appId, syncImageSourceRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param syncImageSourceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SyncImageSourceResponse>> sync(
                final UUID organizationId,
                final UUID appId,
                final SyncImageSourceRequest syncImageSourceRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSync(organizationId, appId, syncImageSourceRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage>>
                listSyncs(final UUID organizationId, final UUID appId) {
            return listSyncs(
                    organizationId,
                    appId,
                    ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage>>
                listSyncs(
                        final UUID organizationId,
                        final UUID appId,
                        final ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions
                                options) {
            return listSyncs(organizationId, appId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage>>
                listSyncs(
                        final UUID organizationId,
                        final UUID appId,
                        final RequestOptions requestOptions) {
            return listSyncs(
                    organizationId,
                    appId,
                    ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ContainerAppsGitSourceContainerAppsImageSourceListSyncsAsyncPage>>
                listSyncs(
                        final UUID organizationId,
                        final UUID appId,
                        final ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions
                                options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListSyncs(organizationId, appId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListSyncs(
                                                    response.body(),
                                                    organizationId,
                                                    appId,
                                                    options,
                                                    requestOptions)));
        }
    }
}
