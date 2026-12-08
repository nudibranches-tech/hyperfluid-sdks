// this file is @generated

import {
  type OrganizationInvitation,
  OrganizationInvitationSerializer,
} from "../models/organizationInvitation.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The resend invitation operations, reached through the client's `resendInvitation`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ResendInvitation {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend`. */
  public resendOrganizationInvitation(
    organizationId: string,
    invitationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationInvitation> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("invitation_id", invitationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrganizationInvitationSerializer.parse,
      requestOptions
    );
  }
}
