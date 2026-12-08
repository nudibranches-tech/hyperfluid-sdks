// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AttachVirtualMachineDiskRequestBody;
import cloud.hyperfluid.models.DiskApplyMode;
import cloud.hyperfluid.models.VirtualMachineResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code virtual_machines.disks} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class VirtualMachinesDisks {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public VirtualMachinesDisks(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param attachVirtualMachineDiskRequestBody the request body
     * @return the response body
     */
    public VirtualMachineResponse attach(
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
     * @return the response body
     */
    public VirtualMachineResponse attach(
            final UUID organizationId,
            final UUID instanceId,
            final AttachVirtualMachineDiskRequestBody attachVirtualMachineDiskRequestBody,
            final RequestOptions requestOptions) {
        return exchangeAttach(
                        organizationId,
                        instanceId,
                        attachVirtualMachineDiskRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineResponse> exchangeAttach(
            final UUID organizationId,
            final UUID instanceId,
            final AttachVirtualMachineDiskRequestBody attachVirtualMachineDiskRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(attachVirtualMachineDiskRequestBody, "body");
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("disks")
                        .build();
        return client.call("POST", url)
                .json(attachVirtualMachineDiskRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(VirtualMachineResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param volumeName the {@code volume_name} path parameter
     * @return the response body
     */
    public VirtualMachineResponse detach(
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
     * @return the response body
     */
    public VirtualMachineResponse detach(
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
     * @return the response body
     */
    public VirtualMachineResponse detach(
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
     * @return the response body
     */
    public VirtualMachineResponse detach(
            final UUID organizationId,
            final UUID instanceId,
            final String volumeName,
            final VirtualMachinesDisksDetachOptions options,
            final RequestOptions requestOptions) {
        return exchangeDetach(organizationId, instanceId, volumeName, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineResponse> exchangeDetach(
            final UUID organizationId,
            final UUID instanceId,
            final String volumeName,
            final VirtualMachinesDisksDetachOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(volumeName, "volume_name");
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("disks")
                        .addPathSegment(Utils.pathSegment("volume_name", volumeName));
        String value1 = options.reason().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("reason", value1);
        }
        DiskApplyMode value2 = options.apply().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("apply", Utils.serializeQueryParam(value2));
        }
        return client.call("DELETE", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(VirtualMachineResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> attach(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> attach(
                final UUID organizationId,
                final UUID instanceId,
                final AttachVirtualMachineDiskRequestBody attachVirtualMachineDiskRequestBody,
                final RequestOptions requestOptions) {
            return VirtualMachinesDisks.this
                    .exchangeAttach(
                            organizationId,
                            instanceId,
                            attachVirtualMachineDiskRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param volumeName the {@code volume_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> detach(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> detach(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> detach(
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
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> detach(
                final UUID organizationId,
                final UUID instanceId,
                final String volumeName,
                final VirtualMachinesDisksDetachOptions options,
                final RequestOptions requestOptions) {
            return VirtualMachinesDisks.this
                    .exchangeDetach(organizationId, instanceId, volumeName, options, requestOptions)
                    .sendRaw();
        }
    }
}
