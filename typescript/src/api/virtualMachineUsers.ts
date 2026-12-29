// this file is @generated

import {
  type CreateVirtualMachineUserCrdRequestBody,
  CreateVirtualMachineUserCrdRequestBodySerializer,
} from "../models/createVirtualMachineUserCrdRequestBody.js";
import {
  type PatchVirtualMachineUserRequestBody,
  PatchVirtualMachineUserRequestBodySerializer,
} from "../models/patchVirtualMachineUserRequestBody.js";
import type { SortDir } from "../models/sortDir.js";
import { type TagOptions, TagOptionsSerializer } from "../models/tagOptions.js";
import {
  type VirtualMachineUserResponse,
  VirtualMachineUserResponseSerializer,
} from "../models/virtualMachineUserResponse.js";
import type { VirtualMachineUserSort } from "../models/virtualMachineUserSort.js";
import {
  type VirtualMachineUsersPage,
  VirtualMachineUsersPageSerializer,
} from "../models/virtualMachineUsersPage.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listOrganizationVirtualMachineUsers`. */
export interface VirtualMachineUsersListOrganizationVirtualMachineUsersOptions {
  /** Zero-based page index. Absent or omitted defaults to the first page. */
  page?: number | undefined;
  /** Page size, clamped to `[1, 200]`. Absent defaults to 50. */
  limit?: number | undefined;
  /**
   * Case-insensitive substring match on the username. Absent matches every
   * username.
   */
  search?: string | undefined;
  /**
   * Column to order by. Absent keeps the default, newest user first
   * (`created_at` descending).
   */
  sort?: VirtualMachineUserSort | undefined;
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
 * The virtual machine users operations, reached through the client's `virtualMachineUsers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class VirtualMachineUsers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * `GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listOrganizationVirtualMachineUsers(
    organizationId: string,
    vmId: string,
    options?: VirtualMachineUsersListOrganizationVirtualMachineUsersOptions,
    requestOptions?: RequestOptions
  ): PagePromise<VirtualMachineUsersPage, VirtualMachineUserResponse> {
    return new PagePromise<VirtualMachineUsersPage, VirtualMachineUserResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listOrganizationVirtualMachineUsers(
            organizationId,
            vmId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listOrganizationVirtualMachineUsers(
    organizationId: string,
    vmId: string,
    options?: VirtualMachineUsersListOrganizationVirtualMachineUsersOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineUsersPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("vm_id", vmId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    request.setExplodedQueryParam("tags", options?.tags);
    return request.send(
      this.requestCtx,
      VirtualMachineUsersPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd`. */
  public createCrd(
    organizationId: string,
    vmId: string,
    createVirtualMachineUserCrdRequestBody: CreateVirtualMachineUserCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineUserResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("vm_id", vmId, "simple", false);
    request.setBody(
      CreateVirtualMachineUserCrdRequestBodySerializer.serialize(
        createVirtualMachineUserCrdRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      VirtualMachineUserResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags`. */
  public listOrganizationVirtualMachineUsersTags(
    organizationId: string,
    vmId: string,
    requestOptions?: RequestOptions
  ): APIPromise<TagOptions> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("vm_id", vmId, "simple", false);
    return request.send(this.requestCtx, TagOptionsSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}`. */
  public retrieveOrganizationVirtualMachineUser(
    organizationId: string,
    vmId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineUserResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("vm_id", vmId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    return request.send(
      this.requestCtx,
      VirtualMachineUserResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PATCH /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}`. */
  public updateOrganizationVirtualMachineUser(
    organizationId: string,
    vmId: string,
    userId: string,
    patchVirtualMachineUserRequestBody: PatchVirtualMachineUserRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineUserResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("vm_id", vmId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setBody(
      PatchVirtualMachineUserRequestBodySerializer.serialize(
        patchVirtualMachineUserRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      VirtualMachineUserResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd`. */
  public deleteOrganizationVirtualMachineUserCrd(
    organizationId: string,
    vmId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("vm_id", vmId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
