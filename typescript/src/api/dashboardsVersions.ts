// this file is @generated

import { type Dashboard, DashboardSerializer } from "../models/dashboard.js";
import {
  type DashboardVersionSummary,
  DashboardVersionSummarySerializer,
} from "../models/dashboardVersionSummary.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dashboards versions operations, reached through the client's `dashboards.versions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DashboardsVersions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions`. */
  public list(
    harborId: string,
    dashboardId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DashboardVersionSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("dashboard_id", dashboardId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DashboardVersionSummarySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore`. */
  public restore(
    harborId: string,
    dashboardId: string,
    versionNo: number,
    requestOptions?: RequestOptions
  ): APIPromise<Dashboard> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("dashboard_id", dashboardId, "simple", false);
    request.setStyledPathParam("version_no", versionNo, "simple", false);
    return request.send(this.requestCtx, DashboardSerializer.parse, requestOptions);
  }
}
