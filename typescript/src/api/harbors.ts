// this file is @generated

import {
  type DataDockExternalResponseData,
  DataDockExternalResponseDataSerializer,
} from "../models/dataDockExternalResponseData.js";
import {
  type EnableSqlEngineRequest,
  EnableSqlEngineRequestSerializer,
} from "../models/enableSqlEngineRequest.js";
import {
  type EnableSqlEngineResponse,
  EnableSqlEngineResponseSerializer,
} from "../models/enableSqlEngineResponse.js";
import {
  type EnvironmentDirectoryEntry,
  EnvironmentDirectoryEntrySerializer,
} from "../models/environmentDirectoryEntry.js";
import {
  type EnvironmentGovernance,
  EnvironmentGovernanceSerializer,
} from "../models/environmentGovernance.js";
import { type Harbor, HarborSerializer } from "../models/harbor.js";
import {
  type HarborNetworkIsolationResponse,
  HarborNetworkIsolationResponseSerializer,
} from "../models/harborNetworkIsolationResponse.js";
import {
  type SetHarborNetworkIsolationRequest,
  SetHarborNetworkIsolationRequestSerializer,
} from "../models/setHarborNetworkIsolationRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { HarborsCrd } from "./harborsCrd.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDataDocks`. */
export interface HarborsListDataDocksOptions {
  /** Filter by exact data dock slug (slugs are unique within a harbor). */
  slug?: string | undefined;
}

/** The query and header parameters of `list`. */
export interface HarborsListOptions {
  /** Exact name. */
  name?: string | undefined;
  /** Exact slug. */
  slug?: string | undefined;
  /** A substring of the name or the slug, case-insensitive. Combines with the exact filters. */
  q?: string | undefined;
  limit?: number | undefined;
  offset?: number | undefined;
}

/**
 * The harbors operations, reached through the client's `harbors`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Harbors {
  private _crd?: HarborsCrd;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The crd operations. */
  public get crd(): HarborsCrd {
    this._crd ??= new HarborsCrd(this.requestCtx);
    return this._crd;
  }

  /** `GET /api/v1/harbors/{harbor_id}/data-docks`. */
  public listDataDocks(
    harborId: string,
    options?: HarborsListDataDocksOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockExternalResponseData[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/data-docks"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DataDockExternalResponseDataSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`. */
  public enableSqlEngine(
    harborId: string,
    enableSqlEngineRequest: EnableSqlEngineRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EnableSqlEngineResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/sql-engine/enable"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(EnableSqlEngineRequestSerializer.serialize(enableSqlEngineRequest));
    return request.send(
      this.requestCtx,
      EnableSqlEngineResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/environments/directory`. */
  public listOrganizationEnvironmentsDirectory(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EnvironmentDirectoryEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/environments/directory"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          EnvironmentDirectoryEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Lists the harbors the caller may read: all of them with an org-wide
   * `harbor:read`, otherwise only those a harbor-scoped grant reaches.
   */
  public list(
    organizationId: string,
    options?: HarborsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<Harbor[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("name", options?.name);
    request.setQueryParam("slug", options?.slug);
    request.setQueryParam("q", options?.q);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          HarborSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance`. */
  public retrieveGovernance(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EnvironmentGovernance> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      EnvironmentGovernanceSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance`. */
  public updateGovernance(
    organizationId: string,
    harborId: string,
    environmentGovernance: EnvironmentGovernance,
    requestOptions?: RequestOptions
  ): APIPromise<EnvironmentGovernance> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(EnvironmentGovernanceSerializer.serialize(environmentGovernance));
    return request.send(
      this.requestCtx,
      EnvironmentGovernanceSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation`. */
  public retrieveNetworkIsolation(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HarborNetworkIsolationResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      HarborNetworkIsolationResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Switch a harbor between `lenient` and `strict` east-west isolation.
   *
   * Writes `spec.networkIsolation` on the Harbor CR; the operator re-renders
   * the network policies of the harbor's workloads on its next reconcile.
   */
  public updateNetworkIsolation(
    organizationId: string,
    harborId: string,
    setHarborNetworkIsolationRequest: SetHarborNetworkIsolationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<HarborNetworkIsolationResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      SetHarborNetworkIsolationRequestSerializer.serialize(
        setHarborNetworkIsolationRequest
      )
    );
    return request.send(
      this.requestCtx,
      HarborNetworkIsolationResponseSerializer.parse,
      requestOptions
    );
  }
}
