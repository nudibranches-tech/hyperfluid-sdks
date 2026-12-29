// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AppInstanceResponse;
import cloud.hyperfluid.models.CreateAppInstanceCrdRequestBody;
import cloud.hyperfluid.models.PatchAppInstanceRequestBody;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code app_instances} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AppInstances {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AppInstances(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<AppInstanceResponse> list(final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, AppInstancesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<AppInstanceResponse> list(
            final UUID organizationId, final UUID harborId, final AppInstancesListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AppInstanceResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, AppInstancesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AppInstanceResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final AppInstancesListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AppInstanceResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final AppInstancesListOptions options,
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
                        .addPathSegments("app-instances");
        String value1 = options.slug().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("slug", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<AppInstanceResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createAppInstanceCrdRequestBody the request body
     * @return the response body
     */
    public AppInstanceResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAppInstanceCrdRequestBody createAppInstanceCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createAppInstanceCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createAppInstanceCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AppInstanceResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAppInstanceCrdRequestBody createAppInstanceCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId, harborId, createAppInstanceCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AppInstanceResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAppInstanceCrdRequestBody createAppInstanceCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createAppInstanceCrdRequestBody, "body");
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
                        .addPathSegments("app-instances/crd")
                        .build();
        return client.call("POST", url)
                .json(createAppInstanceCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(AppInstanceResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @return the response body
     */
    public AppInstanceResponse retrieve(
            final UUID organizationId, final UUID harborId, final String slug) {
        return retrieve(organizationId, harborId, slug, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AppInstanceResponse retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, slug, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AppInstanceResponse> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(slug, "slug");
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
                        .addPathSegments("app-instances")
                        .addPathSegment(Utils.pathSegment("slug", slug))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(AppInstanceResponse.class);
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @param patchAppInstanceRequestBody the request body
     * @return the response body
     */
    public AppInstanceResponse update(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final PatchAppInstanceRequestBody patchAppInstanceRequestBody) {
        return update(
                organizationId, harborId, slug, patchAppInstanceRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @param patchAppInstanceRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AppInstanceResponse update(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final PatchAppInstanceRequestBody patchAppInstanceRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId, harborId, slug, patchAppInstanceRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AppInstanceResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final PatchAppInstanceRequestBody patchAppInstanceRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(slug, "slug");
        Objects.requireNonNull(patchAppInstanceRequestBody, "body");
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
                        .addPathSegments("app-instances")
                        .addPathSegment(Utils.pathSegment("slug", slug))
                        .build();
        return client.call("PATCH", url)
                .json(patchAppInstanceRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(AppInstanceResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID harborId, final String slug) {
        deleteCrd(organizationId, harborId, slug, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param slug the {@code slug} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, harborId, slug, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId,
            final UUID harborId,
            final String slug,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(slug, "slug");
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
                        .addPathSegments("app-instances")
                        .addPathSegment(Utils.pathSegment("slug", slug))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AppInstanceResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    AppInstancesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<AppInstanceResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final AppInstancesListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AppInstanceResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, AppInstancesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AppInstanceResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final AppInstancesListOptions options,
                final RequestOptions requestOptions) {
            return AppInstances.this
                    .exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createAppInstanceCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AppInstanceResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateAppInstanceCrdRequestBody createAppInstanceCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createAppInstanceCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createAppInstanceCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AppInstanceResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateAppInstanceCrdRequestBody createAppInstanceCrdRequestBody,
                final RequestOptions requestOptions) {
            return AppInstances.this
                    .exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createAppInstanceCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AppInstanceResponse> retrieve(
                final UUID organizationId, final UUID harborId, final String slug) {
            return retrieve(organizationId, harborId, slug, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AppInstanceResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String slug,
                final RequestOptions requestOptions) {
            return AppInstances.this
                    .exchangeRetrieve(organizationId, harborId, slug, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @param patchAppInstanceRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AppInstanceResponse> update(
                final UUID organizationId,
                final UUID harborId,
                final String slug,
                final PatchAppInstanceRequestBody patchAppInstanceRequestBody) {
            return update(
                    organizationId,
                    harborId,
                    slug,
                    patchAppInstanceRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @param patchAppInstanceRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AppInstanceResponse> update(
                final UUID organizationId,
                final UUID harborId,
                final String slug,
                final PatchAppInstanceRequestBody patchAppInstanceRequestBody,
                final RequestOptions requestOptions) {
            return AppInstances.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            slug,
                            patchAppInstanceRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId, final UUID harborId, final String slug) {
            return deleteCrd(organizationId, harborId, slug, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param slug the {@code slug} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID harborId,
                final String slug,
                final RequestOptions requestOptions) {
            return AppInstances.this
                    .exchangeDeleteCrd(organizationId, harborId, slug, requestOptions)
                    .sendRaw();
        }
    }
}
