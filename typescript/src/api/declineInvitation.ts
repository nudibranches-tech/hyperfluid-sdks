// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The decline invitation operations, reached through the client's `declineInvitation`. */
export class DeclineInvitation {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/invitations/{token}/decline`. */
  public declineInvitation(
    token: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("POST", "/api/v1/invitations/{token}/decline");

    request.setPathParam("token", token);
    request.setSecurity([]);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
