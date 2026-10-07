// this file is @generated

import {
  type CreateHarborCrdRequestBody,
  CreateHarborCrdRequestBodySerializer,
} from "../models/createHarborCrdRequestBody.js";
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
import { type Harbor, HarborSerializer } from "../models/harbor.js";
import {
  type HarborNetworkIsolationResponse,
  HarborNetworkIsolationResponseSerializer,
} from "../models/harborNetworkIsolationResponse.js";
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
  name?: string | undefined;
  slug?: string | undefined;
  limit?: number | undefined;
  offset?: number | undefined;
}

/** The harbors operations, reached through the client's `harbors`. */
export class Harbors {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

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
      (json: any[]) =>
        json.map((item) => DataDockExternalResponseDataSerializer.parse(item)),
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

  /** `GET /api/v1/organizations/{organization_id}/harbors`. */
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
    request.setSecurity([["shared_secret"]]);
    request.setQueryParam("name", options?.name);
    request.setQueryParam("slug", options?.slug);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => HarborSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/crd`. */
  public createCrd(
    organizationId: string,
    createHarborCrdRequestBody: CreateHarborCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Harbor> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateHarborCrdRequestBodySerializer.serialize(createHarborCrdRequestBody)
    );
    return request.send(this.requestCtx, HarborSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}`. */
  public deleteCrd(
    organizationId: string,
    harborSlug: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("harbor_slug", harborSlug);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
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
}
