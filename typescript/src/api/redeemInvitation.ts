// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The redeem invitation operations, reached through the client's `redeemInvitation`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RedeemInvitation {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/invitations/{token}/redeem`. */
  public redeemInvitation(
    token: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("POST", "/api/v1/invitations/{token}/redeem");

    request.setPathParam("token", token);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
