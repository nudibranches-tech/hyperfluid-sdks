// this file is @generated

import {
  type HarborStorageBindingView,
  HarborStorageBindingViewSerializer,
} from "../models/harborStorageBindingView.js";
import {
  type PatchHarborStorageBindingRequest,
  PatchHarborStorageBindingRequestSerializer,
} from "../models/patchHarborStorageBindingRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { OrgStorageHarborsZones } from "./orgStorageHarborsZones.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The org storage harbors operations, reached through the client's `orgStorage.harbors`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OrgStorageHarbors {
  private _zones?: OrgStorageHarborsZones;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The zones operations. */
  public get zones(): OrgStorageHarborsZones {
    this._zones ??= new OrgStorageHarborsZones(this.requestCtx);
    return this._zones;
  }

  /** `GET /api/v1/organizations/{organization_id}/storage/harbors`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HarborStorageBindingView[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/storage/harbors"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          HarborStorageBindingViewSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}`. */
  public update(
    organizationId: string,
    harborSlug: string,
    patchHarborStorageBindingRequest: PatchHarborStorageBindingRequest,
    requestOptions?: RequestOptions
  ): APIPromise<HarborStorageBindingView> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("harbor_slug", harborSlug);
    request.setBody(
      PatchHarborStorageBindingRequestSerializer.serialize(
        patchHarborStorageBindingRequest
      )
    );
    return request.send(
      this.requestCtx,
      HarborStorageBindingViewSerializer.parse,
      requestOptions
    );
  }
}
