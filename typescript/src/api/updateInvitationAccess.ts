// this file is @generated

import {
  type InvitationAccessRequest,
  InvitationAccessRequestSerializer,
} from "../models/invitationAccessRequest.js";
import {
  type UpdatedInvitationAccess,
  UpdatedInvitationAccessSerializer,
} from "../models/updatedInvitationAccess.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The update invitation access operations, reached through the client's `updateInvitationAccess`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class UpdateInvitationAccess {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Replaces the whole access of a pending invitation. Rows that stay keep their author;
   * removing a row is always allowed, adding one needs the rights to give it. A legacy
   * invitation becomes explicit: the list sent is all it will give from then on.
   *
   * Widening a `link` invitation (a row, an environment or a group added) replaces its token:
   * the old link stops working, and `invite_url` carries the new one when the editor may hand
   * out every row, otherwise it is `null` and `token_rotated` is true.
   */
  public updateOrganizationInvitationAccess(
    organizationId: string,
    invitationId: string,
    invitationAccessRequest: InvitationAccessRequest,
    requestOptions?: RequestOptions
  ): APIPromise<UpdatedInvitationAccess> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/invitations/{invitation_id}/access"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("invitation_id", invitationId, "simple", false);
    request.setBody(InvitationAccessRequestSerializer.serialize(invitationAccessRequest));
    return request.send(
      this.requestCtx,
      UpdatedInvitationAccessSerializer.parse,
      requestOptions
    );
  }
}
