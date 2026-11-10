// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AtlasArticle;
import cloud.hyperfluid.models.AtlasAssistantRequest;
import cloud.hyperfluid.models.AtlasAssistantResponse;
import cloud.hyperfluid.models.AtlasManifest;
import cloud.hyperfluid.models.AtlasSearchRequest;
import cloud.hyperfluid.models.AtlasSearchResponse;
import cloud.hyperfluid.models.AtlasWorkspace;
import cloud.hyperfluid.streaming.BinaryResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code atlas} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class AtlasAsync {
    private final Atlas sync;
    private final WithRawResponse withRawResponse;

    private final AtlasEntriesAsync entries;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AtlasAsync(Atlas sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.entries = new AtlasEntriesAsync(sync.entries());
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
    public AtlasEntriesAsync entries() {
        return entries;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param docId the {@code doc_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AtlasArticle> retrieveOrganizationDocArticle(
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
     * @return the response body, once received
     */
    public CompletableFuture<AtlasArticle> retrieveOrganizationDocArticle(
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
     * @return the response body, once received
     */
    public CompletableFuture<AtlasArticle> retrieveOrganizationDocArticle(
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
     * @return the response body, once received
     */
    public CompletableFuture<AtlasArticle> retrieveOrganizationDocArticle(
            final UUID organizationId,
            final String docId,
            final AtlasRetrieveOrganizationDocArticleOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationDocArticle(
                        organizationId, docId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param assetId the {@code asset_id} path parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> retrieveOrganizationDocAsset(
            final UUID organizationId, final String assetId) {
        return retrieveOrganizationDocAsset(organizationId, assetId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param assetId the {@code asset_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> retrieveOrganizationDocAsset(
            final UUID organizationId, final String assetId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationDocAsset(organizationId, assetId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/docs/assistant}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param atlasAssistantRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<AtlasAssistantResponse> docsAssistantOrganization(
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
     * @return the response body, once received
     */
    public CompletableFuture<AtlasAssistantResponse> docsAssistantOrganization(
            final UUID organizationId,
            final AtlasAssistantRequest atlasAssistantRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDocsAssistantOrganization(
                        organizationId, atlasAssistantRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AtlasManifest> retrieveOrganizationDocsManifest(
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
     * @return the response body, once received
     */
    public CompletableFuture<AtlasManifest> retrieveOrganizationDocsManifest(
            final UUID organizationId, final AtlasRetrieveOrganizationDocsManifestOptions options) {
        return retrieveOrganizationDocsManifest(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AtlasManifest> retrieveOrganizationDocsManifest(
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
     * @return the response body, once received
     */
    public CompletableFuture<AtlasManifest> retrieveOrganizationDocsManifest(
            final UUID organizationId,
            final AtlasRetrieveOrganizationDocsManifestOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationDocsManifest(
                        organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/me}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AtlasWorkspace> listOrganizationDocs(final UUID organizationId) {
        return listOrganizationDocs(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/me}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AtlasWorkspace> listOrganizationDocs(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationDocs(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/docs/search}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param atlasSearchRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<AtlasSearchResponse> docsSearchOrganization(
            final UUID organizationId, final AtlasSearchRequest atlasSearchRequest) {
        return docsSearchOrganization(organizationId, atlasSearchRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/docs/search}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param atlasSearchRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AtlasSearchResponse> docsSearchOrganization(
            final UUID organizationId,
            final AtlasSearchRequest atlasSearchRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDocsSearchOrganization(
                        organizationId, atlasSearchRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code entries} operations.
         *
         * @return the operations
         */
        public AtlasEntriesAsync.WithRawResponse entries() {
            return AtlasAsync.this.entries.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param docId the {@code doc_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasArticle>> retrieveOrganizationDocArticle(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasArticle>> retrieveOrganizationDocArticle(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasArticle>> retrieveOrganizationDocArticle(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasArticle>> retrieveOrganizationDocArticle(
                final UUID organizationId,
                final String docId,
                final AtlasRetrieveOrganizationDocArticleOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationDocArticle(
                            organizationId, docId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param assetId the {@code asset_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> retrieveOrganizationDocAsset(
                final UUID organizationId, final String assetId) {
            return retrieveOrganizationDocAsset(organizationId, assetId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param assetId the {@code asset_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> retrieveOrganizationDocAsset(
                final UUID organizationId,
                final String assetId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationDocAsset(
                            organizationId, assetId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/docs/assistant}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param atlasAssistantRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasAssistantResponse>> docsAssistantOrganization(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasAssistantResponse>> docsAssistantOrganization(
                final UUID organizationId,
                final AtlasAssistantRequest atlasAssistantRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDocsAssistantOrganization(
                            organizationId, atlasAssistantRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasManifest>> retrieveOrganizationDocsManifest(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasManifest>> retrieveOrganizationDocsManifest(
                final UUID organizationId,
                final AtlasRetrieveOrganizationDocsManifestOptions options) {
            return retrieveOrganizationDocsManifest(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/manifest}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasManifest>> retrieveOrganizationDocsManifest(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasManifest>> retrieveOrganizationDocsManifest(
                final UUID organizationId,
                final AtlasRetrieveOrganizationDocsManifestOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationDocsManifest(
                            organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/me}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasWorkspace>> listOrganizationDocs(
                final UUID organizationId) {
            return listOrganizationDocs(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/me}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasWorkspace>> listOrganizationDocs(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationDocs(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/docs/search}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param atlasSearchRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasSearchResponse>> docsSearchOrganization(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasSearchResponse>> docsSearchOrganization(
                final UUID organizationId,
                final AtlasSearchRequest atlasSearchRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDocsSearchOrganization(
                            organizationId, atlasSearchRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
