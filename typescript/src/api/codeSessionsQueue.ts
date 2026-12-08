// this file is @generated

import {
  type CodeEditQueuedMessageRequest,
  CodeEditQueuedMessageRequestSerializer,
} from "../models/codeEditQueuedMessageRequest.js";
import {
  type CodeQueuedMessage,
  CodeQueuedMessageSerializer,
} from "../models/codeQueuedMessage.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The code sessions queue operations, reached through the client's `code.sessions.queue`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CodeSessionsQueue {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue`. */
  public list(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeQueuedMessage[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeQueuedMessageSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}`. */
  public delete(
    organizationId: string,
    harborId: string,
    sessionId: string,
    queueId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setStyledPathParam("queue_id", queueId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}`. */
  public update(
    organizationId: string,
    harborId: string,
    sessionId: string,
    queueId: string,
    codeEditQueuedMessageRequest: CodeEditQueuedMessageRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setStyledPathParam("queue_id", queueId, "simple", false);
    request.setBody(
      CodeEditQueuedMessageRequestSerializer.serialize(codeEditQueuedMessageRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/next`. */
  public next(
    organizationId: string,
    harborId: string,
    sessionId: string,
    queueId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/next"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setStyledPathParam("queue_id", queueId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/steer`. */
  public steer(
    organizationId: string,
    harborId: string,
    sessionId: string,
    queueId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/steer"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setStyledPathParam("queue_id", queueId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
