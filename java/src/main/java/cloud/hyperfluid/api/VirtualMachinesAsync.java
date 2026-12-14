// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateVirtualMachineCrdRequestBody;
import cloud.hyperfluid.models.PatchVirtualMachineCrdRequestBody;
import cloud.hyperfluid.models.ReleaseRootDiskRequestBody;
import cloud.hyperfluid.models.ReleaseRootDiskResponse;
import cloud.hyperfluid.models.RestartVirtualMachineResponse;
import cloud.hyperfluid.models.TagOptions;
import cloud.hyperfluid.models.VirtualMachineImageCatalog;
import cloud.hyperfluid.models.VirtualMachineResponse;
import cloud.hyperfluid.models.VirtualMachinesPage;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code virtual_machines} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VirtualMachinesAsync {
    private final VirtualMachines sync;
    private final WithRawResponse withRawResponse;

    private final VirtualMachinesDisksAsync disks;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VirtualMachinesAsync(VirtualMachines sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.disks = new VirtualMachinesDisksAsync(sync.disks());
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
     * The {@code disks} operations.
     *
     * @return the operations
     */
    public VirtualMachinesDisksAsync disks() {
        return disks;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<VirtualMachinesListAsyncPage> list(
            final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, VirtualMachinesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<VirtualMachinesListAsyncPage> list(
            final UUID organizationId,
            final UUID harborId,
            final VirtualMachinesListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<VirtualMachinesListAsyncPage> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, VirtualMachinesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<VirtualMachinesListAsyncPage> list(
            final UUID organizationId,
            final UUID harborId,
            final VirtualMachinesListOptions options,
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

    private VirtualMachinesListAsyncPage pageOfList(
            VirtualMachinesPage response,
            final UUID organizationId,
            final UUID harborId,
            final VirtualMachinesListOptions options,
            final RequestOptions requestOptions) {
        List<VirtualMachineResponse> items = VirtualMachines.itemsOfList(response);
        Long next = VirtualMachines.nextOfList(response, items, options.page().orElse(0L));
        return new VirtualMachinesListAsyncPage(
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVirtualMachineCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateVirtualMachineCrdRequestBody createVirtualMachineCrdRequestBody) {
        return createCrd(
                organizationId,
                harborId,
                createVirtualMachineCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVirtualMachineCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateVirtualMachineCrdRequestBody createVirtualMachineCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId,
                        harborId,
                        createVirtualMachineCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineImageCatalog> retrieveImageCatalog(
            final UUID organizationId, final UUID harborId) {
        return retrieveImageCatalog(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineImageCatalog> retrieveImageCatalog(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveImageCatalog(organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<TagOptions> listTags(final UUID organizationId, final UUID harborId) {
        return listTags(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TagOptions> listTags(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListTags(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> retrieve(
            final UUID organizationId, final UUID instanceId) {
        return retrieve(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> retrieve(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID instanceId) {
        return deleteCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchVirtualMachineCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchVirtualMachineCrdRequestBody patchVirtualMachineCrdRequestBody) {
        return updateCrd(
                organizationId,
                instanceId,
                patchVirtualMachineCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchVirtualMachineCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchVirtualMachineCrdRequestBody patchVirtualMachineCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId,
                        instanceId,
                        patchVirtualMachineCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineImageCatalog> retrieveMediaCatalog(
            final UUID organizationId, final UUID instanceId) {
        return retrieveMediaCatalog(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineImageCatalog> retrieveMediaCatalog(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveMediaCatalog(organizationId, instanceId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deletePendingChanges(
            final UUID organizationId, final UUID instanceId) {
        return deletePendingChanges(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deletePendingChanges(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeDeletePendingChanges(organizationId, instanceId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RestartVirtualMachineResponse> restart(
            final UUID organizationId, final UUID instanceId) {
        return restart(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RestartVirtualMachineResponse> restart(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRestart(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param releaseRootDiskRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseRootDiskResponse> rootDiskRelease(
            final UUID organizationId,
            final UUID instanceId,
            final ReleaseRootDiskRequestBody releaseRootDiskRequestBody) {
        return rootDiskRelease(
                organizationId, instanceId, releaseRootDiskRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param releaseRootDiskRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseRootDiskResponse> rootDiskRelease(
            final UUID organizationId,
            final UUID instanceId,
            final ReleaseRootDiskRequestBody releaseRootDiskRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeRootDiskRelease(
                        organizationId, instanceId, releaseRootDiskRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code disks} operations.
         *
         * @return the operations
         */
        public VirtualMachinesDisksAsync.WithRawResponse disks() {
            return VirtualMachinesAsync.this.disks.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachinesListAsyncPage>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    VirtualMachinesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachinesListAsyncPage>> list(
                final UUID organizationId,
                final UUID harborId,
                final VirtualMachinesListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachinesListAsyncPage>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId, harborId, VirtualMachinesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachinesListAsyncPage>> list(
                final UUID organizationId,
                final UUID harborId,
                final VirtualMachinesListOptions options,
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
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVirtualMachineCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateVirtualMachineCrdRequestBody createVirtualMachineCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createVirtualMachineCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVirtualMachineCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateVirtualMachineCrdRequestBody createVirtualMachineCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createVirtualMachineCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineImageCatalog>> retrieveImageCatalog(
                final UUID organizationId, final UUID harborId) {
            return retrieveImageCatalog(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineImageCatalog>> retrieveImageCatalog(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveImageCatalog(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagOptions>> listTags(
                final UUID organizationId, final UUID harborId) {
            return listTags(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagOptions>> listTags(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListTags(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> retrieve(
                final UUID organizationId, final UUID instanceId) {
            return retrieve(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> retrieve(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, instanceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID instanceId) {
            return deleteCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchVirtualMachineCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchVirtualMachineCrdRequestBody patchVirtualMachineCrdRequestBody) {
            return updateCrd(
                    organizationId,
                    instanceId,
                    patchVirtualMachineCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchVirtualMachineCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchVirtualMachineCrdRequestBody patchVirtualMachineCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId,
                            instanceId,
                            patchVirtualMachineCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineImageCatalog>> retrieveMediaCatalog(
                final UUID organizationId, final UUID instanceId) {
            return retrieveMediaCatalog(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineImageCatalog>> retrieveMediaCatalog(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveMediaCatalog(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deletePendingChanges(
                final UUID organizationId, final UUID instanceId) {
            return deletePendingChanges(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deletePendingChanges(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeletePendingChanges(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RestartVirtualMachineResponse>> restart(
                final UUID organizationId, final UUID instanceId) {
            return restart(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RestartVirtualMachineResponse>> restart(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRestart(organizationId, instanceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param releaseRootDiskRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseRootDiskResponse>> rootDiskRelease(
                final UUID organizationId,
                final UUID instanceId,
                final ReleaseRootDiskRequestBody releaseRootDiskRequestBody) {
            return rootDiskRelease(
                    organizationId, instanceId, releaseRootDiskRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param releaseRootDiskRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseRootDiskResponse>> rootDiskRelease(
                final UUID organizationId,
                final UUID instanceId,
                final ReleaseRootDiskRequestBody releaseRootDiskRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeRootDiskRelease(
                            organizationId, instanceId, releaseRootDiskRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
