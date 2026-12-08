// this file is @generated

import {
  type AttachVirtualMachineDiskRequestBody,
  AttachVirtualMachineDiskRequestBodySerializer,
} from "../models/attachVirtualMachineDiskRequestBody.js";
import type { DiskApplyMode } from "../models/diskApplyMode.js";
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
  /**
   * `restart` (absent) stages the detach until the next restart; `now`
   * detaches it from a running guest at once and applies every other
   * pending data-disk change with it.
   */
  apply?: DiskApplyMode | undefined;
}

/**
 * The virtual machines disks operations, reached through the client's `virtualMachines.disks`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class VirtualMachinesDisks {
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
    request.setQueryParam("apply", options?.apply);
    return request.send(
      this.requestCtx,
      VirtualMachineResponseSerializer.parse,
      requestOptions
    );
  }
}
