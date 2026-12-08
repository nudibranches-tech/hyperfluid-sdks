// this file is @generated

import { type DataDock, DataDockSerializer } from "../models/dataDock.js";
import {
  type RefreshDataDocksResponse,
  RefreshDataDocksResponseSerializer,
} from "../models/refreshDataDocksResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface OrgsDataDocksListOptions {
  /** Filter by exact data dock slug (slugs are unique within a harbor). */
  slug?: string | undefined;
}

/**
 * The orgs data docks operations, reached through the client's `orgs.dataDocks`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OrgsDataDocks {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/orgs/{organization_id}/data-docks`. */
  public list(
    organizationId: string,
    options?: OrgsDataDocksListOptions,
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DataDockSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/orgs/{organization_id}/data-docks/refresh`. */
  public refresh(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RefreshDataDocksResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/data-docks/refresh"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      RefreshDataDocksResponseSerializer.parse,
      requestOptions
    );
  }
}
