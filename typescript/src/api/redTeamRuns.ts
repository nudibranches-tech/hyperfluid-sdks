// this file is @generated

import {
  type RedTeamDocumentResponse,
  RedTeamDocumentResponseSerializer,
} from "../models/redTeamDocumentResponse.js";
import {
  type RedTeamFindingsExport,
  RedTeamFindingsExportSerializer,
} from "../models/redTeamFindingsExport.js";
import {
  type RedTeamRunResponse,
  RedTeamRunResponseSerializer,
} from "../models/redTeamRunResponse.js";
import type { RedTeamRunState } from "../models/redTeamRunState.js";
import {
  type RedTeamValidationErrorsResponse,
  RedTeamValidationErrorsResponseSerializer,
} from "../models/redTeamValidationErrorsResponse.js";
import {
  type StartRedTeamRunRequest,
  StartRedTeamRunRequestSerializer,
} from "../models/startRedTeamRunRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { RedTeamRunsCoverage } from "./redTeamRunsCoverage.js";
import { RedTeamRunsFindings } from "./redTeamRunsFindings.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface RedTeamRunsListOptions {
  repositoryId?: string | undefined;
  status?: RedTeamRunState | undefined;
  /** At most 200; default 50. */
  limit?: number | undefined;
}

/**
 * The red team runs operations, reached through the client's `redTeam.runs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RedTeamRuns {
  private _coverage?: RedTeamRunsCoverage;
  private _findings?: RedTeamRunsFindings;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The coverage operations. */
  public get coverage(): RedTeamRunsCoverage {
    this._coverage ??= new RedTeamRunsCoverage(this.requestCtx);
    return this._coverage;
  }

  /** The findings operations. */
  public get findings(): RedTeamRunsFindings {
    this._findings ??= new RedTeamRunsFindings(this.requestCtx);
    return this._findings;
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: RedTeamRunsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamRunResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("repository_id", options?.repositoryId);
    request.setQueryParam("status", options?.status);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RedTeamRunResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs`. */
  public create(
    organizationId: string,
    harborId: string,
    startRedTeamRunRequest: StartRedTeamRunRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamRunResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(StartRedTeamRunRequestSerializer.serialize(startRedTeamRunRequest));
    return request.send(
      this.requestCtx,
      RedTeamRunResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamRunResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamRunResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel`. */
  public cancel(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamRunResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamRunResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}`. */
  public retrieveDocument(
    organizationId: string,
    harborId: string,
    runId: string,
    kind: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamDocumentResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setPathParam("kind", kind);
    return request.send(
      this.requestCtx,
      RedTeamDocumentResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings`. */
  public exportFindings(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamFindingsExport> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamFindingsExportSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif`. */
  public exportSarif(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<unknown> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(this.requestCtx, (json: any) => json, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors`. */
  public listValidationErrors(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamValidationErrorsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamValidationErrorsResponseSerializer.parse,
      requestOptions
    );
  }
}
