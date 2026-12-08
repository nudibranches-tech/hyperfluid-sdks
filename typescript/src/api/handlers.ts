// this file is @generated

import { type AddUser, AddUserSerializer } from "../models/addUser.js";
import { type CreateUser, CreateUserSerializer } from "../models/createUser.js";
import { type User, UserSerializer } from "../models/user.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The handlers operations, reached through the client's `handlers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Handlers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `DELETE /api/v1/data-containers/{data_container_id}`. */
  public deleteDataContainer(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-containers/{data_container_id}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/users`. */
  public createOrganizationUser(
    organizationId: string,
    addUser: AddUser,
    requestOptions?: RequestOptions
  ): APIPromise<User> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/users"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(AddUserSerializer.serialize(addUser));
    return request.send(this.requestCtx, UserSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/users/{user_id}`. */
  public deleteOrganizationUser(
    organizationId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/users/{user_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/users`. */
  public createUser(
    createUser: CreateUser,
    requestOptions?: RequestOptions
  ): APIPromise<User> {
    const request = new HyperfluidRequest("POST", "/api/v1/users");

    request.setBody(CreateUserSerializer.serialize(createUser));
    return request.send(this.requestCtx, UserSerializer.parse, requestOptions);
  }
}
