// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateHfKeyValueCacheCrdRequestBody;
import cloud.hyperfluid.models.HfKeyValueCacheCrdSpecResponse;
import cloud.hyperfluid.models.HfKeyValueCacheResponse;
import cloud.hyperfluid.models.PatchHfKeyValueCacheCrdRequestBody;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code hf_key_value_caches} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class HfKeyValueCaches {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public HfKeyValueCaches(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<HfKeyValueCacheResponse> list(final UUID organizationId, final UUID harborId) {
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
     * @return the response body
     */
    public List<HfKeyValueCacheResponse> list(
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
     * @return the response body
     */
    public List<HfKeyValueCacheResponse> list(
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
     * @return the response body
     */
    public List<HfKeyValueCacheResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final HfKeyValueCachesListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<HfKeyValueCacheResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final HfKeyValueCachesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("hf-key-value-caches");
        String value1 = options.slug().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("slug", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<HfKeyValueCacheResponse>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfKeyValueCacheCrdRequestBody the request body
     * @return the response body
     */
    public HfKeyValueCacheResponse createCrd(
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
     * @return the response body
     */
    public HfKeyValueCacheResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateHfKeyValueCacheCrdRequestBody createHfKeyValueCacheCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId,
                        harborId,
                        createHfKeyValueCacheCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HfKeyValueCacheResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateHfKeyValueCacheCrdRequestBody createHfKeyValueCacheCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createHfKeyValueCacheCrdRequestBody, "body");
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
                        .addPathSegments("hf-key-value-caches/crd")
                        .build();
        return client.call("POST", url)
                .json(createHfKeyValueCacheCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(HfKeyValueCacheResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @return the response body
     */
    public HfKeyValueCacheResponse retrieve(final UUID organizationId, final UUID cacheId) {
        return retrieve(organizationId, cacheId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HfKeyValueCacheResponse retrieve(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, cacheId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HfKeyValueCacheResponse> exchangeRetrieve(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(cacheId, "cache_id");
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
                        .addPathSegments("hf-key-value-caches")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cache_id",
                                        Utils.encodePathParam(
                                                "cache_id", cacheId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(HfKeyValueCacheResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @return the response body
     */
    public HfKeyValueCacheCrdSpecResponse retrieveCrd(
            final UUID organizationId, final UUID cacheId) {
        return retrieveCrd(organizationId, cacheId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HfKeyValueCacheCrdSpecResponse retrieveCrd(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, cacheId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HfKeyValueCacheCrdSpecResponse> exchangeRetrieveCrd(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(cacheId, "cache_id");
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
                        .addPathSegments("hf-key-value-caches")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cache_id",
                                        Utils.encodePathParam(
                                                "cache_id", cacheId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(HfKeyValueCacheCrdSpecResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID cacheId) {
        deleteCrd(organizationId, cacheId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, cacheId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(cacheId, "cache_id");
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
                        .addPathSegments("hf-key-value-caches")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cache_id",
                                        Utils.encodePathParam(
                                                "cache_id", cacheId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param patchHfKeyValueCacheCrdRequestBody the request body
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID cacheId,
            final PatchHfKeyValueCacheCrdRequestBody patchHfKeyValueCacheCrdRequestBody) {
        updateCrd(
                organizationId, cacheId, patchHfKeyValueCacheCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param patchHfKeyValueCacheCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID cacheId,
            final PatchHfKeyValueCacheCrdRequestBody patchHfKeyValueCacheCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateCrd(
                        organizationId, cacheId, patchHfKeyValueCacheCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateCrd(
            final UUID organizationId,
            final UUID cacheId,
            final PatchHfKeyValueCacheCrdRequestBody patchHfKeyValueCacheCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(cacheId, "cache_id");
        Objects.requireNonNull(patchHfKeyValueCacheCrdRequestBody, "body");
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
                        .addPathSegments("hf-key-value-caches")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cache_id",
                                        Utils.encodePathParam(
                                                "cache_id", cacheId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchHfKeyValueCacheCrdRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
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
         * @return the status, headers and body
         */
        public ApiResponse<List<HfKeyValueCacheResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<HfKeyValueCacheResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<HfKeyValueCacheResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<HfKeyValueCacheResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final HfKeyValueCachesListOptions options,
                final RequestOptions requestOptions) {
            return HfKeyValueCaches.this
                    .exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfKeyValueCacheCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<HfKeyValueCacheResponse> createCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<HfKeyValueCacheResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateHfKeyValueCacheCrdRequestBody createHfKeyValueCacheCrdRequestBody,
                final RequestOptions requestOptions) {
            return HfKeyValueCaches.this
                    .exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createHfKeyValueCacheCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HfKeyValueCacheResponse> retrieve(
                final UUID organizationId, final UUID cacheId) {
            return retrieve(organizationId, cacheId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HfKeyValueCacheResponse> retrieve(
                final UUID organizationId,
                final UUID cacheId,
                final RequestOptions requestOptions) {
            return HfKeyValueCaches.this
                    .exchangeRetrieve(organizationId, cacheId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HfKeyValueCacheCrdSpecResponse> retrieveCrd(
                final UUID organizationId, final UUID cacheId) {
            return retrieveCrd(organizationId, cacheId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HfKeyValueCacheCrdSpecResponse> retrieveCrd(
                final UUID organizationId,
                final UUID cacheId,
                final RequestOptions requestOptions) {
            return HfKeyValueCaches.this
                    .exchangeRetrieveCrd(organizationId, cacheId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID cacheId) {
            return deleteCrd(organizationId, cacheId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID cacheId,
                final RequestOptions requestOptions) {
            return HfKeyValueCaches.this
                    .exchangeDeleteCrd(organizationId, cacheId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param patchHfKeyValueCacheCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID cacheId,
                final PatchHfKeyValueCacheCrdRequestBody patchHfKeyValueCacheCrdRequestBody,
                final RequestOptions requestOptions) {
            return HfKeyValueCaches.this
                    .exchangeUpdateCrd(
                            organizationId,
                            cacheId,
                            patchHfKeyValueCacheCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
