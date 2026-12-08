// this file is @generated

import {
  type AiAgentSessionTurnsResponse,
  AiAgentSessionTurnsResponseSerializer,
} from "../models/aiAgentSessionTurnsResponse.js";
import {
  type AiAgentSessionsResponse,
  AiAgentSessionsResponseSerializer,
} from "../models/aiAgentSessionsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ai agents sessions operations, reached through the client's `aiAgents.sessions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AiAgentsSessions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions`. */
  public list(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentSessionsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentSessionsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}`. */
  public retrieve(
    organizationId: string,
    id: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentSessionTurnsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentSessionTurnsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}`. */
  public delete(
    organizationId: string,
    id: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
