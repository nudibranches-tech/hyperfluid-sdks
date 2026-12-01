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

/** The query and header parameters of `detach`. */
export interface VirtualMachinesDisksDetachOptions {
  /**
   * Why the disk of a desktop that is not yours is detached (1 to 500
   * characters). Required when the virtual machine is a desktop and the
   * caller is not its owner, where the change is break-glass (ADR-0078,
   * C-BG-1) and is audited with it; ignored otherwise.
   */
  reason?: string | undefined;
}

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
    options?: VirtualMachinesDisksDetachOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineResponse> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/disks/{volume_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setPathParam("volume_name", volumeName);
    request.setQueryParam("reason", options?.reason);
    return request.send(
      this.requestCtx,
      VirtualMachineResponseSerializer.parse,
      requestOptions
    );
  }
}
