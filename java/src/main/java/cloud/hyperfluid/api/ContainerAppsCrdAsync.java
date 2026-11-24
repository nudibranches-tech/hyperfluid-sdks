// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ContainerAppCrdSpecResponse;
import cloud.hyperfluid.models.CreateContainerAppCrdRequestBody;
import cloud.hyperfluid.models.PatchContainerAppCrdRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code container_apps.crd} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ContainerAppsCrdAsync {
    private final ContainerAppsCrd sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ContainerAppsCrdAsync(ContainerAppsCrd sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppCrdSpecResponse> retrieve(
            final UUID organizationId, final UUID appId) {
        return retrieve(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppCrdSpecResponse> retrieve(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, appId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID appId) {
        return delete(
                organizationId, appId, ContainerAppsCrdDeleteOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return delete(organizationId, appId, ContainerAppsCrdDeleteOptions.none(), requestOptions);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID appId,
            final ContainerAppsCrdDeleteOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, appId, options, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param patchContainerAppCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final UUID appId,
            final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, appId, patchContainerAppCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> restart(final UUID organizationId, final UUID appId) {
        return restart(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> restart(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeRestart(organizationId, appId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createContainerAppCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody) {
        return create(
                organizationId, harborId, createContainerAppCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createContainerAppCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, createContainerAppCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppCrdSpecResponse>> retrieve(
                final UUID organizationId, final UUID appId) {
            return retrieve(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppCrdSpecResponse>> retrieve(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, appId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID appId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID appId,
                final ContainerAppsCrdDeleteOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, appId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param patchContainerAppCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final UUID appId,
                final PatchContainerAppCrdRequestBody patchContainerAppCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, appId, patchContainerAppCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> restart(
                final UUID organizationId, final UUID appId) {
            return restart(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> restart(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeRestart(organizationId, appId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createContainerAppCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateContainerAppCrdRequestBody createContainerAppCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            harborId,
                            createContainerAppCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
