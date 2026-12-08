// this file is @generated

import {
  type InvitationIdentityProvider,
  InvitationIdentityProviderSerializer,
} from "../models/invitationIdentityProvider.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The list identity providers operations, reached through the client's `listIdentityProviders`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ListIdentityProviders {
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
    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          InvitationIdentityProviderSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
