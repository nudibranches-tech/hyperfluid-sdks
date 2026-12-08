// this file is @generated

import {
  type OrgStorageView,
  OrgStorageViewSerializer,
} from "../models/orgStorageView.js";
import {
  type PatchOrgStorageRequest,
  PatchOrgStorageRequestSerializer,
} from "../models/patchOrgStorageRequest.js";
import { OrgStorageHarbors } from "./orgStorageHarbors.js";
import { OrgStorageZones } from "./orgStorageZones.js";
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
  private _zones?: OrgStorageZones;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The harbors operations. */
  public get harbors(): OrgStorageHarbors {
    this._harbors ??= new OrgStorageHarbors(this.requestCtx);
    return this._harbors;
  }

  /** The zones operations. */
  public get zones(): OrgStorageZones {
    this._zones ??= new OrgStorageZones(this.requestCtx);
    return this._zones;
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
}
