// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CheckImageSourceResponse;
import cloud.hyperfluid.models.DetachImageSourceRequest;
import cloud.hyperfluid.models.ImageSourceSyncsPage;
import cloud.hyperfluid.models.SourceSyncEvent;
import cloud.hyperfluid.models.SyncImageSourceRequest;
import cloud.hyperfluid.models.SyncImageSourceResponse;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code container_apps_git_source.container_apps.image_source} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class ContainerAppsGitSourceContainerAppsImageSource {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ContainerAppsGitSourceContainerAppsImageSource(HyperfluidHttpClient client) {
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
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public CheckImageSourceResponse check(final UUID organizationId, final UUID appId) {
        return check(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CheckImageSourceResponse check(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeCheck(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CheckImageSourceResponse> exchangeCheck(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("image-source/check")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "429")
                .options(requestOptions)
                .returning(CheckImageSourceResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param detachImageSourceRequest the request body, or null
     */
    public void detach(
            final UUID organizationId,
            final UUID appId,
            final DetachImageSourceRequest detachImageSourceRequest) {
        detach(organizationId, appId, detachImageSourceRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param detachImageSourceRequest the request body, or null
     * @param requestOptions headers, timeout and retries of this call
     */
    public void detach(
            final UUID organizationId,
            final UUID appId,
            final DetachImageSourceRequest detachImageSourceRequest,
            final RequestOptions requestOptions) {
        exchangeDetach(organizationId, appId, detachImageSourceRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDetach(
            final UUID organizationId,
            final UUID appId,
            final DetachImageSourceRequest detachImageSourceRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("image-source/detach")
                        .build();
        return client.call("POST", url)
                .json(detachImageSourceRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param syncImageSourceRequest the request body
     * @return the response body
     */
    public SyncImageSourceResponse sync(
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
     * @return the response body
     */
    public SyncImageSourceResponse sync(
            final UUID organizationId,
            final UUID appId,
            final SyncImageSourceRequest syncImageSourceRequest,
            final RequestOptions requestOptions) {
        return exchangeSync(organizationId, appId, syncImageSourceRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SyncImageSourceResponse> exchangeSync(
            final UUID organizationId,
            final UUID appId,
            final SyncImageSourceRequest syncImageSourceRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
        Objects.requireNonNull(syncImageSourceRequest, "body");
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
                        .addPathSegments("container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("image-source/sync")
                        .build();
        return client.call("POST", url)
                .json(syncImageSourceRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "429")
                .options(requestOptions)
                .returning(SyncImageSourceResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage listSyncs(
            final UUID organizationId, final UUID appId) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage listSyncs(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage listSyncs(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage listSyncs(
            final UUID organizationId,
            final UUID appId,
            final ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions options,
            final RequestOptions requestOptions) {
        return pageOfListSyncs(
                exchangeListSyncs(organizationId, appId, options, requestOptions).send(),
                organizationId,
                appId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<ImageSourceSyncsPage> exchangeListSyncs(
            final UUID organizationId,
            final UUID appId,
            final ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("image-source/syncs");
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        String value2 = options.cursor().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("cursor", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ImageSourceSyncsPage.class);
    }

    private ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage pageOfListSyncs(
            ImageSourceSyncsPage response,
            final UUID organizationId,
            final UUID appId,
            final ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions options,
            final RequestOptions requestOptions) {
        List<SourceSyncEvent> items = itemsOfListSyncs(response);
        String next = nextOfListSyncs(response, items, options.cursor().orElse(null));
        return new ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage(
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

    static List<SourceSyncEvent> itemsOfListSyncs(ImageSourceSyncsPage response) {
        return Utils.optional(response.items()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListSyncs(
            ImageSourceSyncsPage response, List<SourceSyncEvent> items, String current) {
        if (items.isEmpty()) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckImageSourceResponse> check(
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckImageSourceResponse> check(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerAppsGitSourceContainerAppsImageSource.this
                    .exchangeCheck(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param detachImageSourceRequest the request body, or null
         * @return the status, headers and body
         */
        public ApiResponse<Void> detach(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> detach(
                final UUID organizationId,
                final UUID appId,
                final DetachImageSourceRequest detachImageSourceRequest,
                final RequestOptions requestOptions) {
            return ContainerAppsGitSourceContainerAppsImageSource.this
                    .exchangeDetach(organizationId, appId, detachImageSourceRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param syncImageSourceRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SyncImageSourceResponse> sync(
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
         * @return the status, headers and body
         */
        public ApiResponse<SyncImageSourceResponse> sync(
                final UUID organizationId,
                final UUID appId,
                final SyncImageSourceRequest syncImageSourceRequest,
                final RequestOptions requestOptions) {
            return ContainerAppsGitSourceContainerAppsImageSource.this
                    .exchangeSync(organizationId, appId, syncImageSourceRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage> listSyncs(
                final UUID organizationId, final UUID appId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage> listSyncs(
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
         * @return the status, headers and page
         */
        public ApiResponse<ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage> listSyncs(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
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
         * @return the status, headers and page
         */
        public ApiResponse<ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage> listSyncs(
                final UUID organizationId,
                final UUID appId,
                final ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<ImageSourceSyncsPage> response =
                    exchangeListSyncs(organizationId, appId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListSyncs(
                            response.body(), organizationId, appId, options, requestOptions));
        }
    }
}
