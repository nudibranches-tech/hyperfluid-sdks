// this file is @generated

import {
  type PlacementDefaults,
  PlacementDefaultsSerializer,
} from "../models/placementDefaults.js";
import {
  type SetPlacementDefaultRequest,
  SetPlacementDefaultRequestSerializer,
} from "../models/setPlacementDefaultRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The placement groups defaults operations, reached through the client's `placementGroups.defaults`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class PlacementGroupsDefaults {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The defaults the organization has set itself, per product, at
   * organization level and per harbor.
   */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PlacementDefaults> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/placement-groups/defaults"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      PlacementDefaultsSerializer.parse,
      requestOptions
    );
  }

  /**
   * Set, or clear, the organization's default placement for one product at
   * organization level or in one harbor.
   *
   * The group must already be usable by the organization: a default never
   * gives access. The default applies to the next workload created without a
   * choice; nothing running moves or restarts.
   */
  public update(
    organizationId: string,
    setPlacementDefaultRequest: SetPlacementDefaultRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/placement-groups/defaults"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      SetPlacementDefaultRequestSerializer.serialize(setPlacementDefaultRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
