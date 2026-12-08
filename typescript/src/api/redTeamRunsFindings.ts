// this file is @generated

import {
  type RedTeamCodeHandoffResponse,
  RedTeamCodeHandoffResponseSerializer,
} from "../models/redTeamCodeHandoffResponse.js";
import {
  type RedTeamFindingResponse,
  RedTeamFindingResponseSerializer,
} from "../models/redTeamFindingResponse.js";
import {
  type RedTeamHandoffPromptResponse,
  RedTeamHandoffPromptResponseSerializer,
} from "../models/redTeamHandoffPromptResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveHandoffPrompt`. */
export interface RedTeamRunsFindingsRetrieveHandoffPromptOptions {
  /** The caller's own workstation, which must clone the audited repository. */
  workstationId: string;
}

/**
 * The red team runs findings operations, reached through the client's `redTeam.runs.findings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RedTeamRunsFindings {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings`. */
  public list(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamFindingResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RedTeamFindingResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff`. */
  public retrieveCodeHandoff(
    organizationId: string,
    harborId: string,
    runId: string,
    findingId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamCodeHandoffResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setStyledPathParam("finding_id", findingId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamCodeHandoffResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt`. */
  public retrieveHandoffPrompt(
    organizationId: string,
    harborId: string,
    runId: string,
    findingId: string,
    options: RedTeamRunsFindingsRetrieveHandoffPromptOptions,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamHandoffPromptResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setStyledPathParam("finding_id", findingId, "simple", false);
    request.setQueryParam("workstation_id", options.workstationId);
    return request.send(
      this.requestCtx,
      RedTeamHandoffPromptResponseSerializer.parse,
      requestOptions
    );
  }
}
