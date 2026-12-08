// this file is @generated

import {
  type OrgStorageView,
  OrgStorageViewSerializer,
} from "../models/orgStorageView.js";
import {
  type StorageZoneView,
  StorageZoneViewSerializer,
} from "../models/storageZoneView.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The org storage zones operations, reached through the client's `orgStorage.zones`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OrgStorageZones {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/storage/zones`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<StorageZoneView[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/storage/zones"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          StorageZoneViewSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}`. */
  public enable(
    organizationId: string,
    zoneId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrgStorageView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/storage/zones/{zone_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("zone_id", zoneId);
    return request.send(this.requestCtx, OrgStorageViewSerializer.parse, requestOptions);
  }
}
