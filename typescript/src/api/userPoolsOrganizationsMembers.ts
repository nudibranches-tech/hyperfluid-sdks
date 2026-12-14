// this file is @generated

import { type MemberAdd, MemberAddSerializer } from "../models/memberAdd.js";
import { type MemberRoles, MemberRolesSerializer } from "../models/memberRoles.js";
import { type PageMember, PageMemberSerializer } from "../models/pageMember.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface UserPoolsOrganizationsMembersListOptions {
  search?: string | undefined;
  first?: number | undefined;
  max?: number | undefined;
}

/**
 * The user pools organizations members operations, reached through the client's `userPools.organizations.members`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class UserPoolsOrganizationsMembers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members`. */
  public list(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    options?: UserPoolsOrganizationsMembersListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PageMember> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("first", options?.first);
    request.setQueryParam("max", options?.max);
    return request.send(this.requestCtx, PageMemberSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members`. */
  public create(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    memberAdd: MemberAdd,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    request.setBody(MemberAddSerializer.serialize(memberAdd));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}`. */
  public delete(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    request.setPathParam("user_id", userId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles`. */
  public updateRoles(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    userId: string,
    memberRoles: MemberRoles,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/members/{user_id}/roles"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    request.setPathParam("user_id", userId);
    request.setBody(MemberRolesSerializer.serialize(memberRoles));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
