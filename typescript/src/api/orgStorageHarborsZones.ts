// this file is @generated

import {
  type HarborStorageBindingView,
  HarborStorageBindingViewSerializer,
} from "../models/harborStorageBindingView.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The org storage harbors zones operations, reached through the client's `orgStorage.harbors.zones`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OrgStorageHarborsZones {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}`. */
  public enableStorage(
    organizationId: string,
    harborSlug: string,
    zoneId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HarborStorageBindingView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("harbor_slug", harborSlug);
    request.setPathParam("zone_id", zoneId);
    return request.send(
      this.requestCtx,
      HarborStorageBindingViewSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}`. */
  public disableStorage(
    organizationId: string,
    harborSlug: string,
    zoneId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("harbor_slug", harborSlug);
    request.setPathParam("zone_id", zoneId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
