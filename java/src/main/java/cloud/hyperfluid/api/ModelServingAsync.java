// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateModelServingRequest;
import cloud.hyperfluid.models.GpuAvailabilityResponse;
import cloud.hyperfluid.models.ModelServingResponse;
import cloud.hyperfluid.models.PatchModelServingRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code model_serving} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ModelServingAsync {
    private final ModelServing sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ModelServingAsync(ModelServing sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/model-servings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelServingResponse>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/model-servings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelServingResponse>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/model-servings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createModelServingRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ModelServingResponse> create(
            final UUID organizationId, final CreateModelServingRequest createModelServingRequest) {
        return create(organizationId, createModelServingRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/model-servings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createModelServingRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ModelServingResponse> create(
            final UUID organizationId,
            final CreateModelServingRequest createModelServingRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createModelServingRequest, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<GpuAvailabilityResponse> retrieveGpuAvailability(
            final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<GpuAvailabilityResponse> retrieveGpuAvailability(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveGpuAvailability(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ModelServingResponse> retrieve(
            final UUID organizationId, final String name) {
        return retrieve(organizationId, name, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ModelServingResponse> retrieve(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, name, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final String name) {
        return delete(organizationId, name, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, name, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/model-servings/{name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param patchModelServingRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ModelServingResponse> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<ModelServingResponse> update(
            final UUID organizationId,
            final String name,
            final PatchModelServingRequest patchModelServingRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, name, patchModelServingRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/model-servings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelServingResponse>>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/model-servings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelServingResponse>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/model-servings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createModelServingRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelServingResponse>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelServingResponse>> create(
                final UUID organizationId,
                final CreateModelServingRequest createModelServingRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createModelServingRequest, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GpuAvailabilityResponse>> retrieveGpuAvailability(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GpuAvailabilityResponse>> retrieveGpuAvailability(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveGpuAvailability(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelServingResponse>> retrieve(
                final UUID organizationId, final String name) {
            return retrieve(organizationId, name, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelServingResponse>> retrieve(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, name, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final String name) {
            return delete(organizationId, name, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, name, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/model-servings/{name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param patchModelServingRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelServingResponse>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelServingResponse>> update(
                final UUID organizationId,
                final String name,
                final PatchModelServingRequest patchModelServingRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, name, patchModelServingRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
