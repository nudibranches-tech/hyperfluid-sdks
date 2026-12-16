// this file is @generated

import type { InventoryKind } from "../models/inventoryKind.js";
import type { InventoryStatus } from "../models/inventoryStatus.js";
import {
  type OrgHomeResponse,
  OrgHomeResponseSerializer,
} from "../models/orgHomeResponse.js";
import {
  type OrgResourcesResponse,
  OrgResourcesResponseSerializer,
} from "../models/orgResourcesResponse.js";
import type { ResourceSort } from "../models/resourceSort.js";
import type { SortDir } from "../models/sortDir.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveOrganizationOverview`. */
export interface InventoryRetrieveOrganizationOverviewOptions {
  /**
   * Only what needs attention, what is recent and the weekly count of this
   * environment. The counts stay organization-wide.
   */
  environmentId?: string | undefined;
}

/** The query and header parameters of `listOrganizationResources`. */
export interface InventoryListOrganizationResourcesOptions {
  /** Only resources the caller owns. */
  mine?: boolean | undefined;
  /** Case-insensitive substring of the name. */
  q?: string | undefined;
  /** Zero-based page index. Absent defaults to the first page. */
  page?: number | undefined;
  /** Page size, clamped to `[1, 100]`. Absent defaults to 50. */
  perPage?: number | undefined;
  /** Column to order by. Absent keeps the default, name ascending. */
  sort?: ResourceSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
  /**
   * Keep only resources of any of these kinds. Repeat the parameter for
   * several (`?kind=a&kind=b`). Absent: every kind.
   */
  kind?: InventoryKind[] | undefined;
  /**
   * Keep only resources of any of these environments. Repeat the parameter
   * for several. Absent: every environment.
   */
  environmentId?: string[] | undefined;
  /**
   * Keep only resources in any of these statuses. Repeat the parameter for
   * several. Absent: every status.
   */
  status?: InventoryStatus[] | undefined;
}

/**
 * The inventory operations, reached through the client's `inventory`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Inventory {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * What the caller has deployed in the organization: counts per kind and
   * environment, what needs attention and what was created lately. Read from the
   * database only, and limited to what the caller's own list pages would show.
   */
  public retrieveOrganizationOverview(
    organizationId: string,
    options?: InventoryRetrieveOrganizationOverviewOptions,
    requestOptions?: RequestOptions
  ): APIPromise<OrgHomeResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/overview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("environment_id", options?.environmentId);
    return request.send(this.requestCtx, OrgHomeResponseSerializer.parse, requestOptions);
  }

  /** The resources the caller may see, with the filters of the home page. */
  public listOrganizationResources(
    organizationId: string,
    options?: InventoryListOrganizationResourcesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<OrgResourcesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/resources"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("mine", options?.mine);
    request.setQueryParam("q", options?.q);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("per_page", options?.perPage);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    request.setExplodedQueryParam("kind", options?.kind);
    request.setExplodedQueryParam("environment_id", options?.environmentId);
    request.setExplodedQueryParam("status", options?.status);
    return request.send(
      this.requestCtx,
      OrgResourcesResponseSerializer.parse,
      requestOptions
    );
  }
}
