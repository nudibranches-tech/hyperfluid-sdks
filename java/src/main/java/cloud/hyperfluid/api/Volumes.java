// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateVolumeCrdRequestBody;
import cloud.hyperfluid.models.PatchVolumeCrdRequestBody;
import cloud.hyperfluid.models.SortDir;
import cloud.hyperfluid.models.VolumeResponse;
import cloud.hyperfluid.models.VolumeSort;
import cloud.hyperfluid.models.VolumesPage;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code volumes} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Volumes {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Volumes(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public VolumesListPage list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, VolumesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public VolumesListPage list(
            final UUID organizationId, final UUID harborId, final VolumesListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public VolumesListPage list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, VolumesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public VolumesListPage list(
            final UUID organizationId,
            final UUID harborId,
            final VolumesListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(organizationId, harborId, options, requestOptions).send(),
                organizationId,
                harborId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<VolumesPage> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final VolumesListOptions options,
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
                        .addPathSegments("volumes");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.search().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search", value3);
        }
        VolumeSort value4 = options.sort().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value4));
        }
        SortDir value5 = options.dir().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value5));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(VolumesPage.class);
    }

    private VolumesListPage pageOfList(
            VolumesPage response,
            final UUID organizationId,
            final UUID harborId,
            final VolumesListOptions options,
            final RequestOptions requestOptions) {
        List<VolumeResponse> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.page().orElse(0L));
        return new VolumesListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        organizationId,
                                        harborId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<VolumeResponse> itemsOfList(VolumesPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(VolumesPage response, List<VolumeResponse> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVolumeCrdRequestBody the request body
     * @return the response body
     */
    public VolumeResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeCrdRequestBody createVolumeCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createVolumeCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVolumeCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VolumeResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeCrdRequestBody createVolumeCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId, harborId, createVolumeCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VolumeResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeCrdRequestBody createVolumeCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createVolumeCrdRequestBody, "body");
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
                        .addPathSegments("volumes/crd")
                        .build();
        return client.call("POST", url)
                .json(createVolumeCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(VolumeResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/volumes/{volume_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @return the response body
     */
    public VolumeResponse retrieve(final UUID organizationId, final UUID volumeId) {
        return retrieve(organizationId, volumeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/volumes/{volume_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VolumeResponse retrieve(
            final UUID organizationId, final UUID volumeId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, volumeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VolumeResponse> exchangeRetrieve(
            final UUID organizationId, final UUID volumeId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(volumeId, "volume_id");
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
                        .addPathSegments("volumes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "volume_id",
                                        Utils.encodePathParam(
                                                "volume_id", volumeId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(VolumeResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID volumeId) {
        deleteCrd(organizationId, volumeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID volumeId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, volumeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final UUID volumeId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(volumeId, "volume_id");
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
                        .addPathSegments("volumes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "volume_id",
                                        Utils.encodePathParam(
                                                "volume_id", volumeId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @param patchVolumeCrdRequestBody the request body
     * @return the response body
     */
    public VolumeResponse updateCrd(
            final UUID organizationId,
            final UUID volumeId,
            final PatchVolumeCrdRequestBody patchVolumeCrdRequestBody) {
        return updateCrd(
                organizationId, volumeId, patchVolumeCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @param patchVolumeCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VolumeResponse updateCrd(
            final UUID organizationId,
            final UUID volumeId,
            final PatchVolumeCrdRequestBody patchVolumeCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateCrd(
                        organizationId, volumeId, patchVolumeCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VolumeResponse> exchangeUpdateCrd(
            final UUID organizationId,
            final UUID volumeId,
            final PatchVolumeCrdRequestBody patchVolumeCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(volumeId, "volume_id");
        Objects.requireNonNull(patchVolumeCrdRequestBody, "body");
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
                        .addPathSegments("volumes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "volume_id",
                                        Utils.encodePathParam(
                                                "volume_id", volumeId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchVolumeCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(VolumeResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<VolumesListPage> list(final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, VolumesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<VolumesListPage> list(
                final UUID organizationId, final UUID harborId, final VolumesListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<VolumesListPage> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, VolumesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<VolumesListPage> list(
                final UUID organizationId,
                final UUID harborId,
                final VolumesListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<VolumesPage> response =
                    exchangeList(organizationId, harborId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), organizationId, harborId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVolumeCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<VolumeResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateVolumeCrdRequestBody createVolumeCrdRequestBody) {
            return createCrd(
                    organizationId, harborId, createVolumeCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVolumeCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VolumeResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateVolumeCrdRequestBody createVolumeCrdRequestBody,
                final RequestOptions requestOptions) {
            return Volumes.this
                    .exchangeCreateCrd(
                            organizationId, harborId, createVolumeCrdRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/volumes/{volume_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VolumeResponse> retrieve(
                final UUID organizationId, final UUID volumeId) {
            return retrieve(organizationId, volumeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/volumes/{volume_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VolumeResponse> retrieve(
                final UUID organizationId,
                final UUID volumeId,
                final RequestOptions requestOptions) {
            return Volumes.this
                    .exchangeRetrieve(organizationId, volumeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID volumeId) {
            return deleteCrd(organizationId, volumeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID volumeId,
                final RequestOptions requestOptions) {
            return Volumes.this
                    .exchangeDeleteCrd(organizationId, volumeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @param patchVolumeCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<VolumeResponse> updateCrd(
                final UUID organizationId,
                final UUID volumeId,
                final PatchVolumeCrdRequestBody patchVolumeCrdRequestBody) {
            return updateCrd(
                    organizationId, volumeId, patchVolumeCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @param patchVolumeCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VolumeResponse> updateCrd(
                final UUID organizationId,
                final UUID volumeId,
                final PatchVolumeCrdRequestBody patchVolumeCrdRequestBody,
                final RequestOptions requestOptions) {
            return Volumes.this
                    .exchangeUpdateCrd(
                            organizationId, volumeId, patchVolumeCrdRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
