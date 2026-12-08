// this file is @generated

import {
  type CreateSignupRequestBody,
  CreateSignupRequestBodySerializer,
} from "../models/createSignupRequestBody.js";
import {
  type CreateSignupRequestResponse,
  CreateSignupRequestResponseSerializer,
} from "../models/createSignupRequestResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The create signup request operations, reached through the client's `createSignupRequest`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CreateSignupRequest {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit
   * email verification code; the id returned here is used by
   * `/signup-requests/{id}/verify`.
   */
  public createSignupRequest(
    createSignupRequestBody: CreateSignupRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<CreateSignupRequestResponse> {
    const request = new HyperfluidRequest("POST", "/api/v1/signup-requests");

    request.setSecurity([]);
    request.setBody(CreateSignupRequestBodySerializer.serialize(createSignupRequestBody));
    return request.send(
      this.requestCtx,
      CreateSignupRequestResponseSerializer.parse,
      requestOptions
    );
  }
}
