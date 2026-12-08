// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The decline invitation operations, reached through the client's `declineInvitation`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DeclineInvitation {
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
