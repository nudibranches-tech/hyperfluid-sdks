// this file is @generated

import {
  type OrgStorageView,
  OrgStorageViewSerializer,
} from "../models/orgStorageView.js";
import {
  type PatchOrgStorageRequest,
  PatchOrgStorageRequestSerializer,
} from "../models/patchOrgStorageRequest.js";
import {
  type StorageZoneView,
  StorageZoneViewSerializer,
} from "../models/storageZoneView.js";
import { decodeList, decodePath } from "../decode.js";
import { OrgStorageHarbors } from "./orgStorageHarbors.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The org storage operations, reached through the client's `orgStorage`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OrgStorage {
  private _harbors?: OrgStorageHarbors;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The harbors operations. */
  public get harbors(): OrgStorageHarbors {
    this._harbors ??= new OrgStorageHarbors(this.requestCtx);
    return this._harbors;
  }

  /** `GET /api/v1/organizations/{organization_id}/storage`. */
  public retrieveOrganizationStorage(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrgStorageView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/storage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(this.requestCtx, OrgStorageViewSerializer.parse, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/storage`. */
  public updateOrganizationStorage(
    organizationId: string,
    patchOrgStorageRequest: PatchOrgStorageRequest,
    requestOptions?: RequestOptions
  ): APIPromise<OrgStorageView> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/storage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(PatchOrgStorageRequestSerializer.serialize(patchOrgStorageRequest));
    return request.send(this.requestCtx, OrgStorageViewSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/storage/zones`. */
  public listOrganizationStorageZones(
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
}
