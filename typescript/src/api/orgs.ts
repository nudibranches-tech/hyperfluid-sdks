// this file is @generated

import { type DataDock, DataDockSerializer } from "../models/dataDock.js";
import {
  type RefreshDataDocksResponse,
  RefreshDataDocksResponseSerializer,
} from "../models/refreshDataDocksResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDataDocks`. */
export interface OrgsListDataDocksOptions {
  /** Filter by exact data dock slug (slugs are unique within a harbor). */
  slug?: string | undefined;
}

/** The orgs operations, reached through the client's `orgs`. */
export class Orgs {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/orgs/{organization_id}/data-docks`. */
  public listDataDocks(
    organizationId: string,
    options?: OrgsListDataDocksOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DataDock[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/data-docks"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => DataDockSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/orgs/{organization_id}/data-docks/refresh`. */
  public refreshDataDocks(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RefreshDataDocksResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/data-docks/refresh"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setSecurity([["api_key"]]);
    return request.send(
      this.requestCtx,
      RefreshDataDocksResponseSerializer.parse,
      requestOptions
    );
  }
}
