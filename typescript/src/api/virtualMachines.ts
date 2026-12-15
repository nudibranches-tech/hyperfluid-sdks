// this file is @generated

import {
  type CreateVirtualMachineCrdRequestBody,
  CreateVirtualMachineCrdRequestBodySerializer,
} from "../models/createVirtualMachineCrdRequestBody.js";
import {
  type PatchVirtualMachineCrdRequestBody,
  PatchVirtualMachineCrdRequestBodySerializer,
} from "../models/patchVirtualMachineCrdRequestBody.js";
import {
  type ReleaseRootDiskRequestBody,
  ReleaseRootDiskRequestBodySerializer,
} from "../models/releaseRootDiskRequestBody.js";
import {
  type ReleaseRootDiskResponse,
  ReleaseRootDiskResponseSerializer,
} from "../models/releaseRootDiskResponse.js";
import {
  type RestartVirtualMachineResponse,
  RestartVirtualMachineResponseSerializer,
} from "../models/restartVirtualMachineResponse.js";
import type { SortDir } from "../models/sortDir.js";
import { type TagOptions, TagOptionsSerializer } from "../models/tagOptions.js";
import {
  type VirtualMachineImageCatalog,
  VirtualMachineImageCatalogSerializer,
} from "../models/virtualMachineImageCatalog.js";
import {
  type VirtualMachineResponse,
  VirtualMachineResponseSerializer,
} from "../models/virtualMachineResponse.js";
import type { VirtualMachineSort } from "../models/virtualMachineSort.js";
import {
  type VirtualMachinesPage,
  VirtualMachinesPageSerializer,
} from "../models/virtualMachinesPage.js";
import { VirtualMachinesDisks } from "./virtualMachinesDisks.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface VirtualMachinesListOptions {
  /** Zero-based page index. Absent or omitted defaults to the first page. */
  page?: number | undefined;
  /** Page size, clamped to `[1, 200]`. Absent defaults to 50. */
  limit?: number | undefined;
  /**
   * Case-insensitive substring match on the virtual machine name. Absent
   * matches every name.
   */
  search?: string | undefined;
  /**
   * Column to order by. Absent keeps the default, newest machine first
   * (`created_at` descending).
   */
  sort?: VirtualMachineSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
  /**
   * Keep only the rows carrying at least one of these tags. Repeat the
   * parameter for several (`?tags=a&tags=b`). Absent, or only empty
   * values: no tag filter.
   */
  tags?: string[] | undefined;
}

/**
 * The virtual machines operations, reached through the client's `virtualMachines`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class VirtualMachines {
  private _disks?: VirtualMachinesDisks;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The disks operations. */
  public get disks(): VirtualMachinesDisks {
    this._disks ??= new VirtualMachinesDisks(this.requestCtx);
    return this._disks;
  }

  /**
   * `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    organizationId: string,
    harborId: string,
    options?: VirtualMachinesListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<VirtualMachinesPage, VirtualMachineResponse> {
    return new PagePromise<VirtualMachinesPage, VirtualMachineResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#list(
            organizationId,
            harborId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #list(
    organizationId: string,
    harborId: string,
    options?: VirtualMachinesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachinesPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    request.setExplodedQueryParam("tags", options?.tags);
    return request.send(
      this.requestCtx,
      VirtualMachinesPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createVirtualMachineCrdRequestBody: CreateVirtualMachineCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateVirtualMachineCrdRequestBodySerializer.serialize(
        createVirtualMachineCrdRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      VirtualMachineResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog`. */
  public retrieveImageCatalog(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineImageCatalog> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      VirtualMachineImageCatalogSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags`. */
  public listTags(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<TagOptions> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, TagOptionsSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}`. */
  public retrieve(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      VirtualMachineResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd`. */
  public updateCrd(
    organizationId: string,
    instanceId: string,
    patchVirtualMachineCrdRequestBody: PatchVirtualMachineCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      PatchVirtualMachineCrdRequestBodySerializer.serialize(
        patchVirtualMachineCrdRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog`. */
  public retrieveMediaCatalog(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineImageCatalog> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      VirtualMachineImageCatalogSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes`. */
  public deletePendingChanges(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart`. */
  public restart(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RestartVirtualMachineResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      RestartVirtualMachineResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release`. */
  public rootDiskRelease(
    organizationId: string,
    instanceId: string,
    releaseRootDiskRequestBody: ReleaseRootDiskRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ReleaseRootDiskResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      ReleaseRootDiskRequestBodySerializer.serialize(releaseRootDiskRequestBody)
    );
    return request.send(
      this.requestCtx,
      ReleaseRootDiskResponseSerializer.parse,
      requestOptions
    );
  }
}
