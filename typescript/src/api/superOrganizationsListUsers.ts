// this file is @generated

import { type UserWithRoles, UserWithRolesSerializer } from "../models/userWithRoles.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The super organizations list users operations, reached through the client's `superOrganizationsListUsers`. */
export class SuperOrganizationsListUsers {
  /** @internal */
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
      (json: any[]) => json.map((item) => UserWithRolesSerializer.parse(item)),
      requestOptions
    );
  }
}
