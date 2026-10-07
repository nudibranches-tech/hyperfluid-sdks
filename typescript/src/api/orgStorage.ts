// this file is @generated

import {
  type HarborStorageBindingView,
  HarborStorageBindingViewSerializer,
} from "../models/harborStorageBindingView.js";
import {
  type OrgStorageView,
  OrgStorageViewSerializer,
} from "../models/orgStorageView.js";
import {
  type PatchHarborStorageBindingRequest,
  PatchHarborStorageBindingRequestSerializer,
} from "../models/patchHarborStorageBindingRequest.js";
import {
  type PatchOrgStorageRequest,
  PatchOrgStorageRequestSerializer,
} from "../models/patchOrgStorageRequest.js";
import {
  type StorageZoneView,
  StorageZoneViewSerializer,
} from "../models/storageZoneView.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The org storage operations, reached through the client's `orgStorage`. */
export class OrgStorage {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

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

  /** `GET /api/v1/organizations/{organization_id}/storage/harbors`. */
  public listOrganizationStorageHarbors(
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
      (json: any[]) => json.map((item) => HarborStorageBindingViewSerializer.parse(item)),
      requestOptions
    );
  }

  /** `PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}`. */
  public updateOrganizationStorageHarbor(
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
      (json: any[]) => json.map((item) => StorageZoneViewSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}`. */
  public enableZone(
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
