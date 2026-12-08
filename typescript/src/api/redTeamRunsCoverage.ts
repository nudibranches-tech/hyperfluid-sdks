// this file is @generated

import {
  type RedTeamCoverageSummaryResponse,
  RedTeamCoverageSummaryResponseSerializer,
} from "../models/redTeamCoverageSummaryResponse.js";
import {
  type RedTeamCoverageUnitResponse,
  RedTeamCoverageUnitResponseSerializer,
} from "../models/redTeamCoverageUnitResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The red team runs coverage operations, reached through the client's `redTeam.runs.coverage`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RedTeamRunsCoverage {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage`. */
  public list(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamCoverageUnitResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RedTeamCoverageUnitResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary`. */
  public retrieveSummary(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamCoverageSummaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamCoverageSummaryResponseSerializer.parse,
      requestOptions
    );
  }
}
