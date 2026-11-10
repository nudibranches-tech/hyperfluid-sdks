// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AtlasArticle;
import cloud.hyperfluid.models.AtlasAssistantRequest;
import cloud.hyperfluid.models.AtlasAssistantResponse;
import cloud.hyperfluid.models.AtlasManifest;
import cloud.hyperfluid.models.AtlasSearchRequest;
import cloud.hyperfluid.models.AtlasSearchResponse;
import cloud.hyperfluid.models.AtlasWorkspace;
import cloud.hyperfluid.streaming.BinaryResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code atlas} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Atlas {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final AtlasEntries entries;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Atlas(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.entries = new AtlasEntries(client);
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
     * The {@code entries} operations.
     *
     * @return the operations
     */
    public AtlasEntries entries() {
        return entries;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param docId the {@code doc_id} path parameter
     * @return the response body
     */
    public AtlasArticle retrieveOrganizationDocArticle(
            final UUID organizationId, final String docId) {
        return retrieveOrganizationDocArticle(
                organizationId,
                docId,
                AtlasRetrieveOrganizationDocArticleOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param docId the {@code doc_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public AtlasArticle retrieveOrganizationDocArticle(
            final UUID organizationId,
            final String docId,
            final AtlasRetrieveOrganizationDocArticleOptions options) {
        return retrieveOrganizationDocArticle(
                organizationId, docId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param docId the {@code doc_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AtlasArticle retrieveOrganizationDocArticle(
            final UUID organizationId, final String docId, final RequestOptions requestOptions) {
        return retrieveOrganizationDocArticle(
                organizationId,
                docId,
                AtlasRetrieveOrganizationDocArticleOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param docId the {@code doc_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AtlasArticle retrieveOrganizationDocArticle(
            final UUID organizationId,
            final String docId,
            final AtlasRetrieveOrganizationDocArticleOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationDocArticle(
                        organizationId, docId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AtlasArticle> exchangeRetrieveOrganizationDocArticle(
            final UUID organizationId,
            final String docId,
            final AtlasRetrieveOrganizationDocArticleOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(docId, "doc_id");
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
                        .addPathSegments("docs/articles")
                        .addPathSegment(Utils.pathSegment("doc_id", docId));
        String value1 = options.locale().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("locale", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AtlasArticle.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param assetId the {@code asset_id} path parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveOrganizationDocAsset(
            final UUID organizationId, final String assetId) {
        return retrieveOrganizationDocAsset(organizationId, assetId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param assetId the {@code asset_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveOrganizationDocAsset(
            final UUID organizationId, final String assetId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationDocAsset(organizationId, assetId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BinaryResponse> exchangeRetrieveOrganizationDocAsset(
            final UUID organizationId, final String assetId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(assetId, "asset_id");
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
                        .addPathSegments("docs/assets")
                        .addPathSegment(Utils.pathSegment("asset_id", assetId))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningBinary();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/docs/assistant}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param atlasAssistantRequest the request body
     * @return the response body
     */
    public AtlasAssistantResponse docsAssistantOrganization(
            final UUID organizationId, final AtlasAssistantRequest atlasAssistantRequest) {
        return docsAssistantOrganization(
                organizationId, atlasAssistantRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/docs/assistant}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param atlasAssistantRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AtlasAssistantResponse docsAssistantOrganization(
            final UUID organizationId,
            final AtlasAssistantRequest atlasAssistantRequest,
            final RequestOptions requestOptions) {
        return exchangeDocsAssistantOrganization(
                        organizationId, atlasAssistantRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AtlasAssistantResponse> exchangeDocsAssistantOrganization(
            final UUID organizationId,
            final AtlasAssistantRequest atlasAssistantRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(atlasAssistantRequest, "body");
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
                        .addPathSegments("docs/assistant")
                        .build();
        return client.call("POST", url)
                .json(atlasAssistantRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "429")
                .options(requestOptions)
                .returning(AtlasAssistantResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public AtlasManifest retrieveOrganizationDocsManifest(final UUID organizationId) {
        return retrieveOrganizationDocsManifest(
                organizationId,
                AtlasRetrieveOrganizationDocsManifestOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public AtlasManifest retrieveOrganizationDocsManifest(
            final UUID organizationId, final AtlasRetrieveOrganizationDocsManifestOptions options) {
        return retrieveOrganizationDocsManifest(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AtlasManifest retrieveOrganizationDocsManifest(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOrganizationDocsManifest(
                organizationId,
                AtlasRetrieveOrganizationDocsManifestOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AtlasManifest retrieveOrganizationDocsManifest(
            final UUID organizationId,
            final AtlasRetrieveOrganizationDocsManifestOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationDocsManifest(organizationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AtlasManifest> exchangeRetrieveOrganizationDocsManifest(
            final UUID organizationId,
            final AtlasRetrieveOrganizationDocsManifestOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("docs/manifest");
        String value1 = options.locale().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("locale", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(AtlasManifest.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/me}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public AtlasWorkspace listOrganizationDocs(final UUID organizationId) {
        return listOrganizationDocs(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/me}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AtlasWorkspace listOrganizationDocs(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationDocs(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AtlasWorkspace> exchangeListOrganizationDocs(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("docs/me")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(AtlasWorkspace.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/docs/search}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param atlasSearchRequest the request body
     * @return the response body
     */
    public AtlasSearchResponse docsSearchOrganization(
            final UUID organizationId, final AtlasSearchRequest atlasSearchRequest) {
        return docsSearchOrganization(organizationId, atlasSearchRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/docs/search}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param atlasSearchRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AtlasSearchResponse docsSearchOrganization(
            final UUID organizationId,
            final AtlasSearchRequest atlasSearchRequest,
            final RequestOptions requestOptions) {
        return exchangeDocsSearchOrganization(organizationId, atlasSearchRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AtlasSearchResponse> exchangeDocsSearchOrganization(
            final UUID organizationId,
            final AtlasSearchRequest atlasSearchRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(atlasSearchRequest, "body");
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
                        .addPathSegments("docs/search")
                        .build();
        return client.call("POST", url)
                .json(atlasSearchRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(AtlasSearchResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code entries} operations.
         *
         * @return the operations
         */
        public AtlasEntries.WithRawResponse entries() {
            return Atlas.this.entries.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param docId the {@code doc_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AtlasArticle> retrieveOrganizationDocArticle(
                final UUID organizationId, final String docId) {
            return retrieveOrganizationDocArticle(
                    organizationId,
                    docId,
                    AtlasRetrieveOrganizationDocArticleOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param docId the {@code doc_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AtlasArticle> retrieveOrganizationDocArticle(
                final UUID organizationId,
                final String docId,
                final AtlasRetrieveOrganizationDocArticleOptions options) {
            return retrieveOrganizationDocArticle(
                    organizationId, docId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param docId the {@code doc_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AtlasArticle> retrieveOrganizationDocArticle(
                final UUID organizationId,
                final String docId,
                final RequestOptions requestOptions) {
            return retrieveOrganizationDocArticle(
                    organizationId,
                    docId,
                    AtlasRetrieveOrganizationDocArticleOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param docId the {@code doc_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AtlasArticle> retrieveOrganizationDocArticle(
                final UUID organizationId,
                final String docId,
                final AtlasRetrieveOrganizationDocArticleOptions options,
                final RequestOptions requestOptions) {
            return Atlas.this
                    .exchangeRetrieveOrganizationDocArticle(
                            organizationId, docId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param assetId the {@code asset_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrieveOrganizationDocAsset(
                final UUID organizationId, final String assetId) {
            return retrieveOrganizationDocAsset(organizationId, assetId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param assetId the {@code asset_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrieveOrganizationDocAsset(
                final UUID organizationId,
                final String assetId,
                final RequestOptions requestOptions) {
            return Atlas.this
                    .exchangeRetrieveOrganizationDocAsset(organizationId, assetId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/docs/assistant}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param atlasAssistantRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<AtlasAssistantResponse> docsAssistantOrganization(
                final UUID organizationId, final AtlasAssistantRequest atlasAssistantRequest) {
            return docsAssistantOrganization(
                    organizationId, atlasAssistantRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/docs/assistant}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param atlasAssistantRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AtlasAssistantResponse> docsAssistantOrganization(
                final UUID organizationId,
                final AtlasAssistantRequest atlasAssistantRequest,
                final RequestOptions requestOptions) {
            return Atlas.this
                    .exchangeDocsAssistantOrganization(
                            organizationId, atlasAssistantRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AtlasManifest> retrieveOrganizationDocsManifest(
                final UUID organizationId) {
            return retrieveOrganizationDocsManifest(
                    organizationId,
                    AtlasRetrieveOrganizationDocsManifestOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AtlasManifest> retrieveOrganizationDocsManifest(
                final UUID organizationId,
                final AtlasRetrieveOrganizationDocsManifestOptions options) {
            return retrieveOrganizationDocsManifest(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AtlasManifest> retrieveOrganizationDocsManifest(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveOrganizationDocsManifest(
                    organizationId,
                    AtlasRetrieveOrganizationDocsManifestOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AtlasManifest> retrieveOrganizationDocsManifest(
                final UUID organizationId,
                final AtlasRetrieveOrganizationDocsManifestOptions options,
                final RequestOptions requestOptions) {
            return Atlas.this
                    .exchangeRetrieveOrganizationDocsManifest(
                            organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/me}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AtlasWorkspace> listOrganizationDocs(final UUID organizationId) {
            return listOrganizationDocs(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/me}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AtlasWorkspace> listOrganizationDocs(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Atlas.this
                    .exchangeListOrganizationDocs(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/docs/search}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param atlasSearchRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<AtlasSearchResponse> docsSearchOrganization(
                final UUID organizationId, final AtlasSearchRequest atlasSearchRequest) {
            return docsSearchOrganization(
                    organizationId, atlasSearchRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/docs/search}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param atlasSearchRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AtlasSearchResponse> docsSearchOrganization(
                final UUID organizationId,
                final AtlasSearchRequest atlasSearchRequest,
                final RequestOptions requestOptions) {
            return Atlas.this
                    .exchangeDocsSearchOrganization(
                            organizationId, atlasSearchRequest, requestOptions)
                    .sendRaw();
        }
    }
}
