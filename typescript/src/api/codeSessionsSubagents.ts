// this file is @generated

import { type CodeMessage, CodeMessageSerializer } from "../models/codeMessage.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The code sessions subagents operations, reached through the client's `code.sessions.subagents`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CodeSessionsSubagents {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort`. */
  public abort(
    organizationId: string,
    harborId: string,
    sessionId: string,
    subagentId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setPathParam("subagent_id", subagentId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages`. */
  public listMessages(
    organizationId: string,
    harborId: string,
    sessionId: string,
    subagentId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeMessage[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setPathParam("subagent_id", subagentId);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeMessageSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
