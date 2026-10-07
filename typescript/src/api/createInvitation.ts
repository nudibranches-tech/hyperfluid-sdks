// this file is @generated

import {
  type CreateInvitationRequest,
  CreateInvitationRequestSerializer,
} from "../models/createInvitationRequest.js";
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

/** The create invitation operations, reached through the client's `createInvitation`. */
export class CreateInvitation {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/invitations`. */
  public createOrganizationInvitation(
    organizationId: string,
    createInvitationRequest: CreateInvitationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationInvitation> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/invitations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateInvitationRequestSerializer.serialize(createInvitationRequest));
    return request.send(
      this.requestCtx,
      OrganizationInvitationSerializer.parse,
      requestOptions
    );
  }
}
