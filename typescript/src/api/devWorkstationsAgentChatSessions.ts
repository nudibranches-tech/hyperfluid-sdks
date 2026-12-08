// this file is @generated

import {
  type CreateSessionRequest,
  CreateSessionRequestSerializer,
} from "../models/createSessionRequest.js";
import {
  type CreateSessionResponse,
  CreateSessionResponseSerializer,
} from "../models/createSessionResponse.js";
import {
  type PermissionReplyRequest,
  PermissionReplyRequestSerializer,
} from "../models/permissionReplyRequest.js";
import {
  type SessionSummary,
  SessionSummarySerializer,
} from "../models/sessionSummary.js";
import { decodeList, decodePath } from "../decode.js";
import { DevWorkstationsAgentChatSessionsMessages } from "./devWorkstationsAgentChatSessionsMessages.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations agent chat sessions operations, reached through the client's `devWorkstationsAgentChat.sessions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsAgentChatSessions {
  private _messages?: DevWorkstationsAgentChatSessionsMessages;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The messages operations. */
  public get messages(): DevWorkstationsAgentChatSessionsMessages {
    this._messages ??= new DevWorkstationsAgentChatSessionsMessages(this.requestCtx);
    return this._messages;
  }

  /** `GET /api/dev/workstations/{id}/agent/sessions`. */
  public list(id: string, requestOptions?: RequestOptions): APIPromise<SessionSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/sessions"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SessionSummarySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions`. */
  public create(
    id: string,
    createSessionRequest: CreateSessionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CreateSessionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(CreateSessionRequestSerializer.serialize(createSessionRequest));
    return request.send(
      this.requestCtx,
      CreateSessionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}`. */
  public delete(
    id: string,
    sid: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/dev/workstations/{id}/agent/sessions/{sid}"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort`. */
  public abort(
    id: string,
    sid: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/abort"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact`. */
  public compact(
    id: string,
    sid: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/compact"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply`. */
  public replyPermission(
    id: string,
    sid: string,
    rid: string,
    permissionReplyRequest: PermissionReplyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    request.setPathParam("rid", rid);
    request.setBody(PermissionReplyRequestSerializer.serialize(permissionReplyRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
