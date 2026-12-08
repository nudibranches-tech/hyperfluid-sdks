// this file is @generated

import {
  type CreateInvitationRequest,
  CreateInvitationRequestSerializer,
} from "../models/createInvitationRequest.js";
import {
  type IssuedInvitation,
  IssuedInvitationSerializer,
} from "../models/issuedInvitation.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The create invitation operations, reached through the client's `createInvitation`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CreateInvitation {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/invitations`. */
  public createOrganizationInvitation(
    organizationId: string,
    createInvitationRequest: CreateInvitationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IssuedInvitation> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/invitations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateInvitationRequestSerializer.serialize(createInvitationRequest));
    return request.send(
      this.requestCtx,
      IssuedInvitationSerializer.parse,
      requestOptions
    );
  }
}
