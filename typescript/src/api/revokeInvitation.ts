// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The revoke invitation operations, reached through the client's `revokeInvitation`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RevokeInvitation {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}`. */
  public revokeInvitation(
    organizationId: string,
    invitationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/invitations/{invitation_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("invitation_id", invitationId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
