// this file is @generated

import {
  type AcceptInvitationBody,
  AcceptInvitationBodySerializer,
} from "../models/acceptInvitationBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The accept invitation operations, reached through the client's `acceptInvitation`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AcceptInvitation {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/invitations/{token}/accept`. */
  public acceptInvitation(
    token: string,
    acceptInvitationBody: AcceptInvitationBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("POST", "/api/v1/invitations/{token}/accept");

    request.setPathParam("token", token);
    request.setBody(AcceptInvitationBodySerializer.serialize(acceptInvitationBody));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
