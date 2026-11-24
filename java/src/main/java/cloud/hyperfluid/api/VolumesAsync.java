// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateVolumeCrdRequestBody;
import cloud.hyperfluid.models.PatchVolumeCrdRequestBody;
import cloud.hyperfluid.models.VolumeResponse;
import cloud.hyperfluid.models.VolumesPage;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code volumes} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VolumesAsync {
    private final Volumes sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VolumesAsync(Volumes sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<VolumesListAsyncPage> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, VolumesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<VolumesListAsyncPage> list(
            final UUID organizationId, final UUID harborId, final VolumesListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<VolumesListAsyncPage> list(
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
     * @return the page, once received
     */
    public CompletableFuture<VolumesListAsyncPage> list(
            final UUID organizationId,
            final UUID harborId,
            final VolumesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfList(
                                        response,
                                        organizationId,
                                        harborId,
                                        options,
                                        requestOptions));
    }

    private VolumesListAsyncPage pageOfList(
            VolumesPage response,
            final UUID organizationId,
            final UUID harborId,
            final VolumesListOptions options,
            final RequestOptions requestOptions) {
        List<VolumeResponse> items = Volumes.itemsOfList(response);
        Long next = Volumes.nextOfList(response, items, options.page().orElse(0L));
        return new VolumesListAsyncPage(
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

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVolumeCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<VolumeResponse> createCrd(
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
     * @return the response body, once received
     */
    public CompletableFuture<VolumeResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeCrdRequestBody createVolumeCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId, harborId, createVolumeCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/volumes/{volume_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VolumeResponse> retrieve(
            final UUID organizationId, final UUID volumeId) {
        return retrieve(organizationId, volumeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/volumes/{volume_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VolumeResponse> retrieve(
            final UUID organizationId, final UUID volumeId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, volumeId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID volumeId) {
        return deleteCrd(organizationId, volumeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID volumeId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, volumeId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param volumeId the {@code volume_id} path parameter
     * @param patchVolumeCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<VolumeResponse> updateCrd(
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
     * @return the response body, once received
     */
    public CompletableFuture<VolumeResponse> updateCrd(
            final UUID organizationId,
            final UUID volumeId,
            final PatchVolumeCrdRequestBody patchVolumeCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId, volumeId, patchVolumeCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<VolumesListAsyncPage>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, VolumesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<VolumesListAsyncPage>> list(
                final UUID organizationId, final UUID harborId, final VolumesListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<VolumesListAsyncPage>> list(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<VolumesListAsyncPage>> list(
                final UUID organizationId,
                final UUID harborId,
                final VolumesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    organizationId,
                                                    harborId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVolumeCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeResponse>> createCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateVolumeCrdRequestBody createVolumeCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId, harborId, createVolumeCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/volumes/{volume_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeResponse>> retrieve(
                final UUID organizationId, final UUID volumeId) {
            return retrieve(organizationId, volumeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/volumes/{volume_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeResponse>> retrieve(
                final UUID organizationId,
                final UUID volumeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, volumeId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID volumeId) {
            return deleteCrd(organizationId, volumeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID volumeId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, volumeId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param volumeId the {@code volume_id} path parameter
         * @param patchVolumeCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeResponse>> updateCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeResponse>> updateCrd(
                final UUID organizationId,
                final UUID volumeId,
                final PatchVolumeCrdRequestBody patchVolumeCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId, volumeId, patchVolumeCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
