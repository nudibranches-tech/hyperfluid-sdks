// this file is @generated

import {
  type InvitationLink,
  InvitationLinkSerializer,
} from "../models/invitationLink.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The create invitation link operations, reached through the client's `createInvitationLink`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CreateInvitationLink {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Mint a shareable link for an existing invitation, for an invitee who can't
   * receive the email. Nothing is sent. The invitation gets a new token, so
   * any link emailed or copied before stops working.
   */
  public createInvitationLink(
    organizationId: string,
    invitationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<InvitationLink> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/invitations/{invitation_id}/link"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("invitation_id", invitationId, "simple", false);
    return request.send(this.requestCtx, InvitationLinkSerializer.parse, requestOptions);
  }
}
