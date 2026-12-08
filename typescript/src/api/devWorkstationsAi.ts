// this file is @generated

import { type AiEditRequest, AiEditRequestSerializer } from "../models/aiEditRequest.js";
import {
  type AiEditResponse,
  AiEditResponseSerializer,
} from "../models/aiEditResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations ai operations, reached through the client's `devWorkstationsAi`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsAi {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/dev/workstations/{id}/ai/edit`. */
  public editDevWorkstation(
    id: string,
    aiEditRequest: AiEditRequest,
    requestOptions?: RequestOptions
  ): APIPromise<AiEditResponse> {
    const request = new HyperfluidRequest("POST", "/api/dev/workstations/{id}/ai/edit");

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(AiEditRequestSerializer.serialize(aiEditRequest));
    return request.send(this.requestCtx, AiEditResponseSerializer.parse, requestOptions);
  }
}
