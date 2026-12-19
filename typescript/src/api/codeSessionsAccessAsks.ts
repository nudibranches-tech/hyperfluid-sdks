// this file is @generated

import {
  type AcknowledgeCodeAccessAsksRequest,
  AcknowledgeCodeAccessAsksRequestSerializer,
} from "../models/acknowledgeCodeAccessAsksRequest.js";
import {
  type ApproveCodeAccessAskRequest,
  ApproveCodeAccessAskRequestSerializer,
} from "../models/approveCodeAccessAskRequest.js";
import { type CodeAccessAsk, CodeAccessAskSerializer } from "../models/codeAccessAsk.js";
import {
  type DenyCodeAccessAskRequest,
  DenyCodeAccessAskRequestSerializer,
} from "../models/denyCodeAccessAskRequest.js";
import {
  type FileCodeAccessAskRequest,
  FileCodeAccessAskRequestSerializer,
} from "../models/fileCodeAccessAskRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The code sessions access asks operations, reached through the client's `code.sessions.accessAsks`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CodeSessionsAccessAsks {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks`. */
  public list(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeAccessAsk[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeAccessAskSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks`. */
  public create(
    organizationId: string,
    harborId: string,
    sessionId: string,
    fileCodeAccessAskRequest: FileCodeAccessAskRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodeAccessAsk[]> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setBody(
      FileCodeAccessAskRequestSerializer.serialize(fileCodeAccessAskRequest)
    );
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeAccessAskSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge`. */
  public acknowledge(
    organizationId: string,
    harborId: string,
    sessionId: string,
    acknowledgeCodeAccessAsksRequest: AcknowledgeCodeAccessAsksRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setBody(
      AcknowledgeCodeAccessAsksRequestSerializer.serialize(
        acknowledgeCodeAccessAsksRequest
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve`. */
  public approve(
    organizationId: string,
    harborId: string,
    sessionId: string,
    askId: string,
    approveCodeAccessAskRequest: ApproveCodeAccessAskRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodeAccessAsk> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setStyledPathParam("ask_id", askId, "simple", false);
    request.setBody(
      ApproveCodeAccessAskRequestSerializer.serialize(approveCodeAccessAskRequest)
    );
    return request.send(this.requestCtx, CodeAccessAskSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny`. */
  public deny(
    organizationId: string,
    harborId: string,
    sessionId: string,
    askId: string,
    denyCodeAccessAskRequest: DenyCodeAccessAskRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodeAccessAsk> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setStyledPathParam("ask_id", askId, "simple", false);
    request.setBody(
      DenyCodeAccessAskRequestSerializer.serialize(denyCodeAccessAskRequest)
    );
    return request.send(this.requestCtx, CodeAccessAskSerializer.parse, requestOptions);
  }
}
