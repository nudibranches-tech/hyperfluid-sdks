// this file is @generated

import {
  type AgentVerdictDto,
  AgentVerdictDtoSerializer,
} from "../models/agentVerdictDto.js";
import {
  type LiftAgentVerdictBody,
  LiftAgentVerdictBodySerializer,
} from "../models/liftAgentVerdictBody.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The agent verdicts operations, reached through the client's `agentVerdicts`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AgentVerdicts {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/agent-verdicts`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AgentVerdictDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/agent-verdicts"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AgentVerdictDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift`. */
  public lift(
    organizationId: string,
    verdictId: string,
    liftAgentVerdictBody: LiftAgentVerdictBody,
    requestOptions?: RequestOptions
  ): APIPromise<AgentVerdictDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("verdict_id", verdictId, "simple", false);
    request.setBody(LiftAgentVerdictBodySerializer.serialize(liftAgentVerdictBody));
    return request.send(this.requestCtx, AgentVerdictDtoSerializer.parse, requestOptions);
  }
}
