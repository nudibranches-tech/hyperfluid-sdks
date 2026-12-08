// this file is @generated

import {
  type PlacementGroupListing,
  PlacementGroupListingSerializer,
} from "../models/placementGroupListing.js";
import type { PlacementProduct } from "../models/placementProduct.js";
import { PlacementGroupsDefaults } from "./placementGroupsDefaults.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface PlacementGroupsListOptions {
  /**
   * Harbor id: its harbor-level defaults apply. Absent: the
   * organization's (a grant is never narrowed per harbor).
   */
  harbor?: string | undefined;
  /** Report this product's default and whether it takes a tenant choice. */
  product?: PlacementProduct | undefined;
}

/**
 * The placement groups operations, reached through the client's `placementGroups`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class PlacementGroups {
  private _defaults?: PlacementGroupsDefaults;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The defaults operations. */
  public get defaults(): PlacementGroupsDefaults {
    this._defaults ??= new PlacementGroupsDefaults(this.requestCtx);
    return this._defaults;
  }

  /**
   * The placements the organization may choose.
   *
   * The shared pool is always first. Each option carries its machine and zone
   * counts, never a machine name. A create or an edit naming any other group
   * is refused with 422 `PLACEMENT_GROUP_NOT_USABLE`.
   */
  public list(
    organizationId: string,
    options?: PlacementGroupsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PlacementGroupListing> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/placement-groups"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("harbor", options?.harbor);
    request.setQueryParam("product", options?.product);
    return request.send(
      this.requestCtx,
      PlacementGroupListingSerializer.parse,
      requestOptions
    );
  }
}
