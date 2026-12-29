// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateHfKeyValueCacheCrdRequestBody;
import cloud.hyperfluid.models.HfKeyValueCacheCrdSpecResponse;
import cloud.hyperfluid.models.HfKeyValueCacheResponse;
import cloud.hyperfluid.models.PatchHfKeyValueCacheCrdRequestBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code hf_key_value_caches} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class HfKeyValueCachesAsync {
    private final HfKeyValueCaches sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public HfKeyValueCachesAsync(HfKeyValueCaches sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<HfKeyValueCacheResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(
                organizationId,
                harborId,
                HfKeyValueCachesListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<HfKeyValueCacheResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final HfKeyValueCachesListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<HfKeyValueCacheResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, HfKeyValueCachesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<HfKeyValueCacheResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final HfKeyValueCachesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfKeyValueCacheCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<HfKeyValueCacheResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateHfKeyValueCacheCrdRequestBody createHfKeyValueCacheCrdRequestBody) {
        return createCrd(
                organizationId,
                harborId,
                createHfKeyValueCacheCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfKeyValueCacheCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HfKeyValueCacheResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateHfKeyValueCacheCrdRequestBody createHfKeyValueCacheCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId,
                        harborId,
                        createHfKeyValueCacheCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HfKeyValueCacheResponse> retrieve(
            final UUID organizationId, final UUID cacheId) {
        return retrieve(organizationId, cacheId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HfKeyValueCacheResponse> retrieve(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, cacheId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HfKeyValueCacheCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID cacheId) {
        return retrieveCrd(organizationId, cacheId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HfKeyValueCacheCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, cacheId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID cacheId) {
        return deleteCrd(organizationId, cacheId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, cacheId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param patchHfKeyValueCacheCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID cacheId,
            final PatchHfKeyValueCacheCrdRequestBody patchHfKeyValueCacheCrdRequestBody) {
        return updateCrd(
                organizationId, cacheId, patchHfKeyValueCacheCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param patchHfKeyValueCacheCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID cacheId,
            final PatchHfKeyValueCacheCrdRequestBody patchHfKeyValueCacheCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId, cacheId, patchHfKeyValueCacheCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfKeyValueCacheResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    HfKeyValueCachesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfKeyValueCacheResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final HfKeyValueCachesListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfKeyValueCacheResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId, harborId, HfKeyValueCachesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfKeyValueCacheResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final HfKeyValueCachesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfKeyValueCacheCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfKeyValueCacheResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateHfKeyValueCacheCrdRequestBody createHfKeyValueCacheCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createHfKeyValueCacheCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfKeyValueCacheCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfKeyValueCacheResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateHfKeyValueCacheCrdRequestBody createHfKeyValueCacheCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createHfKeyValueCacheCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfKeyValueCacheResponse>> retrieve(
                final UUID organizationId, final UUID cacheId) {
            return retrieve(organizationId, cacheId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfKeyValueCacheResponse>> retrieve(
                final UUID organizationId,
                final UUID cacheId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, cacheId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfKeyValueCacheCrdSpecResponse>> retrieveCrd(
                final UUID organizationId, final UUID cacheId) {
            return retrieveCrd(organizationId, cacheId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfKeyValueCacheCrdSpecResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID cacheId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, cacheId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID cacheId) {
            return deleteCrd(organizationId, cacheId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID cacheId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, cacheId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param patchHfKeyValueCacheCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID cacheId,
                final PatchHfKeyValueCacheCrdRequestBody patchHfKeyValueCacheCrdRequestBody) {
            return updateCrd(
                    organizationId,
                    cacheId,
                    patchHfKeyValueCacheCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param patchHfKeyValueCacheCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID cacheId,
                final PatchHfKeyValueCacheCrdRequestBody patchHfKeyValueCacheCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId,
                            cacheId,
                            patchHfKeyValueCacheCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
