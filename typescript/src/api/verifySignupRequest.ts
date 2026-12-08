// this file is @generated

import {
  type VerifySignupRequestBody,
  VerifySignupRequestBodySerializer,
} from "../models/verifySignupRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The verify signup request operations, reached through the client's `verifySignupRequest`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class VerifySignupRequest {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Redeem the emailed 6-digit code. Errors are deliberately generic 4xx
   * messages (invalid/expired code) — never confirming or denying whether a
   * given id/email exists beyond what the caller already knows (they hold the
   * id returned by the create call).
   */
  public verifySignupRequest(
    id: string,
    verifySignupRequestBody: VerifySignupRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("POST", "/api/v1/signup-requests/{id}/verify");

    request.setStyledPathParam("id", id, "simple", false);
    request.setSecurity([]);
    request.setBody(VerifySignupRequestBodySerializer.serialize(verifySignupRequestBody));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
