// this file is @generated

import {
  type OrganizationInvitation,
  OrganizationInvitationSerializer,
} from "../models/organizationInvitation.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The list invitations operations, reached through the client's `listInvitations`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ListInvitations {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/invitations`. */
  public listOrganizationInvitations(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationInvitation[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/invitations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          OrganizationInvitationSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
