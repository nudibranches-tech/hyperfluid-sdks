// this file is @generated

import {
  type RegisterInvitationRequest,
  RegisterInvitationRequestSerializer,
} from "../models/registerInvitationRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The register invitation operations, reached through the client's `registerInvitation`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RegisterInvitation {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/invitations/{token}/register`. */
  public registerInvitation(
    token: string,
    registerInvitationRequest: RegisterInvitationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("POST", "/api/v1/invitations/{token}/register");

    request.setPathParam("token", token);
    request.setSecurity([]);
    request.setBody(
      RegisterInvitationRequestSerializer.serialize(registerInvitationRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
