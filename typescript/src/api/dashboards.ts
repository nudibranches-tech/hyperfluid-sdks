// this file is @generated

import {
  type CopilotGenerateRequest,
  CopilotGenerateRequestSerializer,
} from "../models/copilotGenerateRequest.js";
import {
  type CopilotGenerateResponse,
  CopilotGenerateResponseSerializer,
} from "../models/copilotGenerateResponse.js";
import {
  type CreateDashboardRequest,
  CreateDashboardRequestSerializer,
} from "../models/createDashboardRequest.js";
import { type Dashboard, DashboardSerializer } from "../models/dashboard.js";
import {
  type DashboardSummary,
  DashboardSummarySerializer,
} from "../models/dashboardSummary.js";
import {
  type DashboardVersionSummary,
  DashboardVersionSummarySerializer,
} from "../models/dashboardVersionSummary.js";
import {
  type DuplicateDashboardRequest,
  DuplicateDashboardRequestSerializer,
} from "../models/duplicateDashboardRequest.js";
import {
  type TransferDashboardRequest,
  TransferDashboardRequestSerializer,
} from "../models/transferDashboardRequest.js";
import {
  type UpdateDashboardRequest,
  UpdateDashboardRequestSerializer,
} from "../models/updateDashboardRequest.js";
import { type WidgetHealth, WidgetHealthSerializer } from "../models/widgetHealth.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface DashboardsListOptions {
  /** Only dashboards attached to this Container App (issue #4727). */
  containerAppId?: string | undefined;
}

/** The dashboards operations, reached through the client's `dashboards`. */
export class Dashboards {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/harbors/{harbor_id}/dashboards`. */
  public list(
    harborId: string,
    options?: DashboardsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DashboardSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/dashboards"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("container_app_id", options?.containerAppId);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => DashboardSummarySerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/dashboards`. */
  public create(
    harborId: string,
    createDashboardRequest: CreateDashboardRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Dashboard> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/dashboards"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(CreateDashboardRequestSerializer.serialize(createDashboardRequest));
    return request.send(this.requestCtx, DashboardSerializer.parse, requestOptions);
  }

  /**
   * NL → widget spec. The schema grounding is fetched with the *author's* JWT
   * (same trust boundary as the SQL editor); proposals are validated
   * SELECT-only before they ever reach the client.
   */
  public copilot(
    harborId: string,
    copilotGenerateRequest: CopilotGenerateRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CopilotGenerateResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/dashboards/copilot"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(CopilotGenerateRequestSerializer.serialize(copilotGenerateRequest));
    return request.send(
      this.requestCtx,
      CopilotGenerateResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/dashboards/trash`. */
  public listTrash(
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DashboardSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/dashboards/trash"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => DashboardSummarySerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`. */
  public retrieve(
    harborId: string,
    dashboardId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Dashboard> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("dashboard_id", dashboardId, "simple", false);
    return request.send(this.requestCtx, DashboardSerializer.parse, requestOptions);
  }

  /** `PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`. */
  public update(
    harborId: string,
    dashboardId: string,
    updateDashboardRequest: UpdateDashboardRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Dashboard> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("dashboard_id", dashboardId, "simple", false);
    request.setBody(UpdateDashboardRequestSerializer.serialize(updateDashboardRequest));
    return request.send(this.requestCtx, DashboardSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`. */
  public delete(
    harborId: string,
    dashboardId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("dashboard_id", dashboardId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate`. */
  public duplicate(
    harborId: string,
    dashboardId: string,
    duplicateDashboardRequest: DuplicateDashboardRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Dashboard> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("dashboard_id", dashboardId, "simple", false);
    request.setBody(
      DuplicateDashboardRequestSerializer.serialize(duplicateDashboardRequest)
    );
    return request.send(this.requestCtx, DashboardSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health`. */
  public checkHealth(
    harborId: string,
    dashboardId: string,
    requestOptions?: RequestOptions
  ): APIPromise<WidgetHealth[]> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("dashboard_id", dashboardId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => WidgetHealthSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore`. */
  public restore(
    harborId: string,
    dashboardId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Dashboard> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("dashboard_id", dashboardId, "simple", false);
    return request.send(this.requestCtx, DashboardSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer`. */
  public transfer(
    harborId: string,
    dashboardId: string,
    transferDashboardRequest: TransferDashboardRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Dashboard> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("dashboard_id", dashboardId, "simple", false);
    request.setBody(
      TransferDashboardRequestSerializer.serialize(transferDashboardRequest)
    );
    return request.send(this.requestCtx, DashboardSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions`. */
  public listVersions(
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
      (json: any[]) => json.map((item) => DashboardVersionSummarySerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore`. */
  public restoreVersion(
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
