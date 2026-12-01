// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AttachVirtualMachineDiskRequestBody;
import cloud.hyperfluid.models.VirtualMachineResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code virtual_machines.disks} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VirtualMachinesDisksAsync {
    private final VirtualMachinesDisks sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VirtualMachinesDisksAsync(VirtualMachinesDisks sync) {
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
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param attachVirtualMachineDiskRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> attach(
            final UUID organizationId,
            final UUID instanceId,
            final AttachVirtualMachineDiskRequestBody attachVirtualMachineDiskRequestBody) {
        return attach(
                organizationId,
                instanceId,
                attachVirtualMachineDiskRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param attachVirtualMachineDiskRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> attach(
            final UUID organizationId,
            final UUID instanceId,
            final AttachVirtualMachineDiskRequestBody attachVirtualMachineDiskRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeAttach(
                        organizationId,
                        instanceId,
                        attachVirtualMachineDiskRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param volumeName the {@code volume_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> detach(
            final UUID organizationId, final UUID instanceId, final String volumeName) {
        return detach(
                organizationId,
                instanceId,
                volumeName,
                VirtualMachinesDisksDetachOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param volumeName the {@code volume_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> detach(
            final UUID organizationId,
            final UUID instanceId,
            final String volumeName,
            final VirtualMachinesDisksDetachOptions options) {
        return detach(organizationId, instanceId, volumeName, options, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param volumeName the {@code volume_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> detach(
            final UUID organizationId,
            final UUID instanceId,
            final String volumeName,
            final RequestOptions requestOptions) {
        return detach(
                organizationId,
                instanceId,
                volumeName,
                VirtualMachinesDisksDetachOptions.none(),
                requestOptions);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param volumeName the {@code volume_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VirtualMachineResponse> detach(
            final UUID organizationId,
            final UUID instanceId,
            final String volumeName,
            final VirtualMachinesDisksDetachOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDetach(organizationId, instanceId, volumeName, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param attachVirtualMachineDiskRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> attach(
                final UUID organizationId,
                final UUID instanceId,
                final AttachVirtualMachineDiskRequestBody attachVirtualMachineDiskRequestBody) {
            return attach(
                    organizationId,
                    instanceId,
                    attachVirtualMachineDiskRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param attachVirtualMachineDiskRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> attach(
                final UUID organizationId,
                final UUID instanceId,
                final AttachVirtualMachineDiskRequestBody attachVirtualMachineDiskRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeAttach(
                            organizationId,
                            instanceId,
                            attachVirtualMachineDiskRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param volumeName the {@code volume_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> detach(
                final UUID organizationId, final UUID instanceId, final String volumeName) {
            return detach(
                    organizationId,
                    instanceId,
                    volumeName,
                    VirtualMachinesDisksDetachOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param volumeName the {@code volume_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> detach(
                final UUID organizationId,
                final UUID instanceId,
                final String volumeName,
                final VirtualMachinesDisksDetachOptions options) {
            return detach(organizationId, instanceId, volumeName, options, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param volumeName the {@code volume_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> detach(
                final UUID organizationId,
                final UUID instanceId,
                final String volumeName,
                final RequestOptions requestOptions) {
            return detach(
                    organizationId,
                    instanceId,
                    volumeName,
                    VirtualMachinesDisksDetachOptions.none(),
                    requestOptions);
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param volumeName the {@code volume_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VirtualMachineResponse>> detach(
                final UUID organizationId,
                final UUID instanceId,
                final String volumeName,
                final VirtualMachinesDisksDetachOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDetach(
                            organizationId, instanceId, volumeName, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
