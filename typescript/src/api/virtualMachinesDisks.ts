// this file is @generated

import {
  type AttachVirtualMachineDiskRequestBody,
  AttachVirtualMachineDiskRequestBodySerializer,
} from "../models/attachVirtualMachineDiskRequestBody.js";
import {
  type VirtualMachineResponse,
  VirtualMachineResponseSerializer,
} from "../models/virtualMachineResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The virtual machines disks operations, reached through the client's `virtualMachines.disks`. */
export class VirtualMachinesDisks {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks`. */
  public attach(
    organizationId: string,
    instanceId: string,
    attachVirtualMachineDiskRequestBody: AttachVirtualMachineDiskRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      AttachVirtualMachineDiskRequestBodySerializer.serialize(
        attachVirtualMachineDiskRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      VirtualMachineResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}`. */
  public detach(
    organizationId: string,
    instanceId: string,
    volumeName: string,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineResponse> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setPathParam("volume_name", volumeName);
    return request.send(
      this.requestCtx,
      VirtualMachineResponseSerializer.parse,
      requestOptions
    );
  }
}
