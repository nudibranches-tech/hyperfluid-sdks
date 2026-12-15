// this file is @generated

import {
  type CreateUserPoolRequest,
  CreateUserPoolRequestSerializer,
} from "../models/createUserPoolRequest.js";
import {
  type PoolActivityEvent,
  PoolActivityEventSerializer,
} from "../models/poolActivityEvent.js";
import { type PoolSummary, PoolSummarySerializer } from "../models/poolSummary.js";
import {
  type UserPoolPolicy,
  UserPoolPolicySerializer,
} from "../models/userPoolPolicy.js";
import { type UserPoolSpec, UserPoolSpecSerializer } from "../models/userPoolSpec.js";
import { type UserPoolView, UserPoolViewSerializer } from "../models/userPoolView.js";
import { decodeList, decodePath } from "../decode.js";
import { UserPoolsClients } from "./userPoolsClients.js";
import { UserPoolsOrganizations } from "./userPoolsOrganizations.js";
import { UserPoolsUsers } from "./userPoolsUsers.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listActivity`. */
export interface UserPoolsListActivityOptions {
  search?: string | undefined;
  first?: number | undefined;
  max?: number | undefined;
}

/**
 * The user pools operations, reached through the client's `userPools`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class UserPools {
  private _clients?: UserPoolsClients;
  private _organizations?: UserPoolsOrganizations;
  private _users?: UserPoolsUsers;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The clients operations. */
  public get clients(): UserPoolsClients {
    this._clients ??= new UserPoolsClients(this.requestCtx);
    return this._clients;
  }

  /** The organizations operations. */
  public get organizations(): UserPoolsOrganizations {
    this._organizations ??= new UserPoolsOrganizations(this.requestCtx);
    return this._organizations;
  }

  /** The users operations. */
  public get users(): UserPoolsUsers {
    this._users ??= new UserPoolsUsers(this.requestCtx);
    return this._users;
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy`. */
  public retrieveOrganizationHarborUserPoolPolicy(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<UserPoolPolicy> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, UserPoolPolicySerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<UserPoolView[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          UserPoolViewSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools`. */
  public create(
    organizationId: string,
    harborId: string,
    createUserPoolRequest: CreateUserPoolRequest,
    requestOptions?: RequestOptions
  ): APIPromise<UserPoolView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(CreateUserPoolRequestSerializer.serialize(createUserPoolRequest));
    return request.send(this.requestCtx, UserPoolViewSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    poolName: string,
    requestOptions?: RequestOptions
  ): APIPromise<UserPoolView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    return request.send(this.requestCtx, UserPoolViewSerializer.parse, requestOptions);
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`. */
  public update(
    organizationId: string,
    harborId: string,
    poolName: string,
    userPoolSpec: UserPoolSpec,
    requestOptions?: RequestOptions
  ): APIPromise<UserPoolView> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setBody(UserPoolSpecSerializer.serialize(userPoolSpec));
    return request.send(this.requestCtx, UserPoolViewSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`. */
  public delete(
    organizationId: string,
    harborId: string,
    poolName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity`. */
  public listActivity(
    organizationId: string,
    harborId: string,
    poolName: string,
    options?: UserPoolsListActivityOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PoolActivityEvent[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("first", options?.first);
    request.setQueryParam("max", options?.max);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          PoolActivityEventSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary`. */
  public retrieveSummary(
    organizationId: string,
    harborId: string,
    poolName: string,
    requestOptions?: RequestOptions
  ): APIPromise<PoolSummary> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    return request.send(this.requestCtx, PoolSummarySerializer.parse, requestOptions);
  }
}
