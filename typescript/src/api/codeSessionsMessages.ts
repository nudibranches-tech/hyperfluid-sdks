// this file is @generated

import { type CodeMessage, CodeMessageSerializer } from "../models/codeMessage.js";
import {
  type CodeSendMessageRequest,
  CodeSendMessageRequestSerializer,
} from "../models/codeSendMessageRequest.js";
import {
  type CodeSendMessageResponse,
  CodeSendMessageResponseSerializer,
} from "../models/codeSendMessageResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse } from "../streaming.js";

/**
 * The code sessions messages operations, reached through the client's `code.sessions.messages`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CodeSessionsMessages {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages`. */
  public list(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeMessage[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeMessageSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages`. */
  public create(
    organizationId: string,
    harborId: string,
    sessionId: string,
    codeSendMessageRequest: CodeSendMessageRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSendMessageResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setBody(CodeSendMessageRequestSerializer.serialize(codeSendMessageRequest));
    return request.send(
      this.requestCtx,
      CodeSendMessageResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content`. */
  public retrievePartContent(
    organizationId: string,
    harborId: string,
    sessionId: string,
    mid: string,
    pid: string,
    requestOptions?: RequestOptions
  ): APIPromise<BinaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setPathParam("mid", mid);
    request.setPathParam("pid", pid);
    return request.sendBinary(this.requestCtx, requestOptions);
  }
}
