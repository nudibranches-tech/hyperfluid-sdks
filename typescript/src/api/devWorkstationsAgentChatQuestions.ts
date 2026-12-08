// this file is @generated

import {
  type PendingQuestion,
  PendingQuestionSerializer,
} from "../models/pendingQuestion.js";
import {
  type QuestionReplyRequest,
  QuestionReplyRequestSerializer,
} from "../models/questionReplyRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations agent chat questions operations, reached through the client's `devWorkstationsAgentChat.questions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsAgentChatQuestions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/agent/questions`. */
  public list(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<PendingQuestion[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/questions"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          PendingQuestionSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/agent/questions/{rid}/reject`. */
  public reject(
    id: string,
    rid: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/questions/{rid}/reject"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("rid", rid);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/questions/{rid}/reply`. */
  public reply(
    id: string,
    rid: string,
    questionReplyRequest: QuestionReplyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/questions/{rid}/reply"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("rid", rid);
    request.setBody(QuestionReplyRequestSerializer.serialize(questionReplyRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
