// this file is @generated

import { type PagePoolUser, PagePoolUserSerializer } from "../models/pagePoolUser.js";
import { type PoolUser, PoolUserSerializer } from "../models/poolUser.js";
import { type UserInvite, UserInviteSerializer } from "../models/userInvite.js";
import { type UserUpdate, UserUpdateSerializer } from "../models/userUpdate.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface UserPoolsUsersListOptions {
  search?: string | undefined;
  first?: number | undefined;
  max?: number | undefined;
}

/**
 * The user pools users operations, reached through the client's `userPools.users`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class UserPoolsUsers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users`. */
  public list(
    organizationId: string,
    harborId: string,
    poolName: string,
    options?: UserPoolsUsersListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PagePoolUser> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("first", options?.first);
    request.setQueryParam("max", options?.max);
    return request.send(this.requestCtx, PagePoolUserSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users`. */
  public create(
    organizationId: string,
    harborId: string,
    poolName: string,
    userInvite: UserInvite,
    requestOptions?: RequestOptions
  ): APIPromise<PoolUser> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setBody(UserInviteSerializer.serialize(userInvite));
    return request.send(this.requestCtx, PoolUserSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}`. */
  public delete(
    organizationId: string,
    harborId: string,
    poolName: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("user_id", userId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}`. */
  public update(
    organizationId: string,
    harborId: string,
    poolName: string,
    userId: string,
    userUpdate: UserUpdate,
    requestOptions?: RequestOptions
  ): APIPromise<PoolUser> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("user_id", userId);
    request.setBody(UserUpdateSerializer.serialize(userUpdate));
    return request.send(this.requestCtx, PoolUserSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset`. */
  public passwordReset(
    organizationId: string,
    harborId: string,
    poolName: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("user_id", userId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
