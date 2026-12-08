// this file is @generated

import { type UserWithRoles, UserWithRolesSerializer } from "../models/userWithRoles.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The super organizations list users operations, reached through the client's `superOrganizationsListUsers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SuperOrganizationsListUsers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/users`. */
  public listOrganizationUsers(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<UserWithRoles[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/users"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          UserWithRolesSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
