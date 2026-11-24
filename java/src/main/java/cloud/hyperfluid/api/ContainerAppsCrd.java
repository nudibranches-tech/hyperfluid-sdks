// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ContainerAppCrdSpecResponse;
import cloud.hyperfluid.models.CreateContainerAppCrdRequestBody;
import cloud.hyperfluid.models.PatchContainerAppCrdRequestBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code container_apps.crd} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ContainerAppsCrd {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ContainerAppsCrd(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public ContainerAppCrdSpecResponse retrieve(final UUID organizationId, final UUID appId) {
        return retrieve(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContainerAppCrdSpecResponse retrieve(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ContainerAppCrdSpecResponse> exchangeRetrieve(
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
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ContainerAppCrdSpecResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID appId) {
        delete(organizationId, appId, ContainerAppsCrdDeleteOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     */
    public void delete(
            final UUID organizationId,
            final UUID appId,
            final ContainerAppsCrdDeleteOptions options) {
        delete(organizationId, appId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        delete(organizationId, appId, ContainerAppsCrdDeleteOptions.none(), requestOptions);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID appId,
            final ContainerAppsCrdDeleteOptions options,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, appId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID appId,
            final ContainerAppsCrdDeleteOptions options,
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
                        .addPathSegments("crd");
        Boolean value1 = options.skipFinalBackup().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("skip_final_backup", Utils.serializeQueryParam(value1));
        }
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param patchContainerAppCrdRequestBody the request body
     */
    public void update(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody) {
        update(organizationId, appId, patchContainerAppCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param patchContainerAppCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void update(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdate(organizationId, appId, patchContainerAppCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdate(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
        Objects.requireNonNull(patchContainerAppCrdRequestBody, "body");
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
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchContainerAppCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     */
    public void restart(final UUID organizationId, final UUID appId) {
        restart(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void restart(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        exchangeRestart(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRestart(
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
                        .addPathSegments("crd/restart")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createContainerAppCrdRequestBody the request body
     */
    public void create(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody) {
        create(organizationId, harborId, createContainerAppCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createContainerAppCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void create(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeCreate(organizationId, harborId, createContainerAppCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createContainerAppCrdRequestBody, "body");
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
                        .addPathSegments("container-apps/crd")
                        .build();
        return client.call("POST", url)
                .json(createContainerAppCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppCrdSpecResponse> retrieve(
                final UUID organizationId, final UUID appId) {
            return retrieve(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppCrdSpecResponse> retrieve(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerAppsCrd.this
                    .exchangeRetrieve(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID appId) {
            return delete(
                    organizationId,
                    appId,
                    ContainerAppsCrdDeleteOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID appId,
                final ContainerAppsCrdDeleteOptions options) {
            return delete(organizationId, appId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return delete(
                    organizationId, appId, ContainerAppsCrdDeleteOptions.none(), requestOptions);
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID appId,
                final ContainerAppsCrdDeleteOptions options,
                final RequestOptions requestOptions) {
            return ContainerAppsCrd.this
                    .exchangeDelete(organizationId, appId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param patchContainerAppCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID appId,
                final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody) {
            return update(
                    organizationId, appId, patchContainerAppCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param patchContainerAppCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID appId,
                final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
                final RequestOptions requestOptions) {
            return ContainerAppsCrd.this
                    .exchangeUpdate(
                            organizationId, appId, patchContainerAppCrdRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> restart(final UUID organizationId, final UUID appId) {
            return restart(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> restart(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return ContainerAppsCrd.this
                    .exchangeRestart(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createContainerAppCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody) {
            return create(
                    organizationId,
                    harborId,
                    createContainerAppCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createContainerAppCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
                final RequestOptions requestOptions) {
            return ContainerAppsCrd.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            createContainerAppCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
