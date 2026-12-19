// this file is @generated

import {
  type InvitationAccessView,
  InvitationAccessViewSerializer,
} from "../models/invitationAccessView.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The get invitation access operations, reached through the client's `getInvitationAccess`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class GetInvitationAccess {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * What an invitation will give, whole: every environment of every role, with its id, name
   * and slug, and every group. A legacy invitation shows its `role_id` as one
   * organization-wide row.
   */
  public retrieveOrganizationInvitationAccess(
    organizationId: string,
    invitationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<InvitationAccessView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/invitations/{invitation_id}/access"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("invitation_id", invitationId, "simple", false);
    return request.send(
      this.requestCtx,
      InvitationAccessViewSerializer.parse,
      requestOptions
    );
  }
}
