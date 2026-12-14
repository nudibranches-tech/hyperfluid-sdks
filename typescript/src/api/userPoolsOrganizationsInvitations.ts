// this file is @generated

import { type Invitation, InvitationSerializer } from "../models/invitation.js";
import {
  type InvitationCreate,
  InvitationCreateSerializer,
} from "../models/invitationCreate.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The user pools organizations invitations operations, reached through the client's `userPools.organizations.invitations`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class UserPoolsOrganizationsInvitations {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations`. */
  public list(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Invitation[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          InvitationSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations`. */
  public create(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    invitationCreate: InvitationCreate,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    request.setBody(InvitationCreateSerializer.serialize(invitationCreate));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}`. */
  public delete(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    invitationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/invitations/{invitation_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    request.setPathParam("invitation_id", invitationId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
