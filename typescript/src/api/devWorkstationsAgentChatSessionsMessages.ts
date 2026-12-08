// this file is @generated

import {
  type NormalizedMessage,
  NormalizedMessageSerializer,
} from "../models/normalizedMessage.js";
import {
  type PostMessageRequest,
  PostMessageRequestSerializer,
} from "../models/postMessageRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse } from "../streaming.js";

/**
 * The dev workstations agent chat sessions messages operations, reached through the client's `devWorkstationsAgentChat.sessions.messages`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsAgentChatSessionsMessages {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages`. */
  public list(
    id: string,
    sid: string,
    requestOptions?: RequestOptions
  ): APIPromise<NormalizedMessage[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/messages"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          NormalizedMessageSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages`. */
  public create(
    id: string,
    sid: string,
    postMessageRequest: PostMessageRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/messages"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    request.setBody(PostMessageRequestSerializer.serialize(postMessageRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content`. */
  public retrievePartContent(
    id: string,
    sid: string,
    mid: string,
    pid: string,
    requestOptions?: RequestOptions
  ): APIPromise<BinaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    request.setPathParam("mid", mid);
    request.setPathParam("pid", pid);
    return request.sendBinary(this.requestCtx, requestOptions);
  }
}
