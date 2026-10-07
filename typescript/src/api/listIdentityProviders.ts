// this file is @generated

import {
  type InvitationIdentityProvider,
  InvitationIdentityProviderSerializer,
} from "../models/invitationIdentityProvider.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The list identity providers operations, reached through the client's `listIdentityProviders`. */
export class ListIdentityProviders {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/invitations/{token}/identity-providers`. */
  public listInvitationIdentityProviders(
    token: string,
    requestOptions?: RequestOptions
  ): APIPromise<InvitationIdentityProvider[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/invitations/{token}/identity-providers"
    );

    request.setPathParam("token", token);
    return request.send(
      this.requestCtx,
      (json: any[]) =>
        json.map((item) => InvitationIdentityProviderSerializer.parse(item)),
      requestOptions
    );
  }
}
