// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateModelServingRequest;
import cloud.hyperfluid.models.GpuAvailabilityResponse;
import cloud.hyperfluid.models.ModelServingResponse;
import cloud.hyperfluid.models.PatchModelServingRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code model_serving} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ModelServing {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ModelServing(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/model-servings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<ModelServingResponse> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/model-servings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ModelServingResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ModelServingResponse>> exchangeList(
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
                        .addPathSegments("model-servings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ModelServingResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/model-servings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createModelServingRequest the request body
     * @return the response body
     */
    public ModelServingResponse create(
            final UUID organizationId, final CreateModelServingRequest createModelServingRequest) {
        return create(organizationId, createModelServingRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/model-servings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createModelServingRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ModelServingResponse create(
            final UUID organizationId,
            final CreateModelServingRequest createModelServingRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createModelServingRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ModelServingResponse> exchangeCreate(
            final UUID organizationId,
            final CreateModelServingRequest createModelServingRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createModelServingRequest, "body");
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
                        .addPathSegments("model-servings")
                        .build();
        return client.call("POST", url)
                .json(createModelServingRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(ModelServingResponse.class);
    }

    /**
     * The three admission inputs, read once, for the console's deploy surface.
     *
     * <p>Deliberately open with the entitlement OFF and the budget at 0 — an org that may not
     * deploy still gets a 200 here describing exactly that, so the surface can explain itself
     * instead of rendering a dead form. Nothing here leaks another tenant's data: it is this org's
     * own grant plus the fleet aggregates the Resources tab already shows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public GpuAvailabilityResponse retrieveGpuAvailability(final UUID organizationId) {
        return retrieveGpuAvailability(organizationId, RequestOptions.none());
    }

    /**
     * The three admission inputs, read once, for the console's deploy surface.
     *
     * <p>Deliberately open with the entitlement OFF and the budget at 0 — an org that may not
     * deploy still gets a 200 here describing exactly that, so the surface can explain itself
     * instead of rendering a dead form. Nothing here leaks another tenant's data: it is this org's
     * own grant plus the fleet aggregates the Resources tab already shows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public GpuAvailabilityResponse retrieveGpuAvailability(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveGpuAvailability(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<GpuAvailabilityResponse> exchangeRetrieveGpuAvailability(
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
                        .addPathSegments("model-servings/gpu-availability")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(GpuAvailabilityResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public ModelServingResponse retrieve(final UUID organizationId, final String name) {
        return retrieve(organizationId, name, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ModelServingResponse retrieve(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ModelServingResponse> exchangeRetrieve(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("model-servings")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(ModelServingResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     */
    public void delete(final UUID organizationId, final String name) {
        delete(organizationId, name, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("model-servings")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param patchModelServingRequest the request body
     * @return the response body
     */
    public ModelServingResponse update(
            final UUID organizationId,
            final String name,
            final PatchModelServingRequest patchModelServingRequest) {
        return update(organizationId, name, patchModelServingRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param patchModelServingRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ModelServingResponse update(
            final UUID organizationId,
            final String name,
            final PatchModelServingRequest patchModelServingRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, name, patchModelServingRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ModelServingResponse> exchangeUpdate(
            final UUID organizationId,
            final String name,
            final PatchModelServingRequest patchModelServingRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(patchModelServingRequest, "body");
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
                        .addPathSegments("model-servings")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("PATCH", url)
                .json(patchModelServingRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(ModelServingResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/model-servings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelServingResponse>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/model-servings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelServingResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return ModelServing.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/model-servings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createModelServingRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ModelServingResponse> create(
                final UUID organizationId,
                final CreateModelServingRequest createModelServingRequest) {
            return create(organizationId, createModelServingRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/model-servings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createModelServingRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ModelServingResponse> create(
                final UUID organizationId,
                final CreateModelServingRequest createModelServingRequest,
                final RequestOptions requestOptions) {
            return ModelServing.this
                    .exchangeCreate(organizationId, createModelServingRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * The three admission inputs, read once, for the console's deploy surface.
         *
         * <p>Deliberately open with the entitlement OFF and the budget at 0 — an org that may not
         * deploy still gets a 200 here describing exactly that, so the surface can explain itself
         * instead of rendering a dead form. Nothing here leaks another tenant's data: it is this
         * org's own grant plus the fleet aggregates the Resources tab already shows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<GpuAvailabilityResponse> retrieveGpuAvailability(
                final UUID organizationId) {
            return retrieveGpuAvailability(organizationId, RequestOptions.none());
        }

        /**
         * The three admission inputs, read once, for the console's deploy surface.
         *
         * <p>Deliberately open with the entitlement OFF and the budget at 0 — an org that may not
         * deploy still gets a 200 here describing exactly that, so the surface can explain itself
         * instead of rendering a dead form. Nothing here leaks another tenant's data: it is this
         * org's own grant plus the fleet aggregates the Resources tab already shows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<GpuAvailabilityResponse> retrieveGpuAvailability(
                final UUID organizationId, final RequestOptions requestOptions) {
            return ModelServing.this
                    .exchangeRetrieveGpuAvailability(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ModelServingResponse> retrieve(
                final UUID organizationId, final String name) {
            return retrieve(organizationId, name, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ModelServingResponse> retrieve(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return ModelServing.this
                    .exchangeRetrieve(organizationId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final String name) {
            return delete(organizationId, name, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return ModelServing.this.exchangeDelete(organizationId, name, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param patchModelServingRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ModelServingResponse> update(
                final UUID organizationId,
                final String name,
                final PatchModelServingRequest patchModelServingRequest) {
            return update(organizationId, name, patchModelServingRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param patchModelServingRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ModelServingResponse> update(
                final UUID organizationId,
                final String name,
                final PatchModelServingRequest patchModelServingRequest,
                final RequestOptions requestOptions) {
            return ModelServing.this
                    .exchangeUpdate(organizationId, name, patchModelServingRequest, requestOptions)
                    .sendRaw();
        }
    }
}
