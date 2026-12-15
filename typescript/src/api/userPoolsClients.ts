// this file is @generated

import {
  type CreateUserPoolClientRequest,
  CreateUserPoolClientRequestSerializer,
} from "../models/createUserPoolClientRequest.js";
import {
  type UpdateUserPoolClientRequest,
  UpdateUserPoolClientRequestSerializer,
} from "../models/updateUserPoolClientRequest.js";
import {
  type UserPoolClientCredentials,
  UserPoolClientCredentialsSerializer,
} from "../models/userPoolClientCredentials.js";
import {
  type UserPoolClientView,
  UserPoolClientViewSerializer,
} from "../models/userPoolClientView.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The user pools clients operations, reached through the client's `userPools.clients`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class UserPoolsClients {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients`. */
  public list(
    organizationId: string,
    harborId: string,
    poolName: string,
    requestOptions?: RequestOptions
  ): APIPromise<UserPoolClientView[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          UserPoolClientViewSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients`. */
  public create(
    organizationId: string,
    harborId: string,
    poolName: string,
    createUserPoolClientRequest: CreateUserPoolClientRequest,
    requestOptions?: RequestOptions
  ): APIPromise<UserPoolClientView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setBody(
      CreateUserPoolClientRequestSerializer.serialize(createUserPoolClientRequest)
    );
    return request.send(
      this.requestCtx,
      UserPoolClientViewSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}`. */
  public delete(
    organizationId: string,
    harborId: string,
    poolName: string,
    clientName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("client_name", clientName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}`. */
  public update(
    organizationId: string,
    harborId: string,
    poolName: string,
    clientName: string,
    updateUserPoolClientRequest: UpdateUserPoolClientRequest,
    requestOptions?: RequestOptions
  ): APIPromise<UserPoolClientView> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("client_name", clientName);
    request.setBody(
      UpdateUserPoolClientRequestSerializer.serialize(updateUserPoolClientRequest)
    );
    return request.send(
      this.requestCtx,
      UserPoolClientViewSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials`. */
  public listCredentials(
    organizationId: string,
    harborId: string,
    poolName: string,
    clientName: string,
    requestOptions?: RequestOptions
  ): APIPromise<UserPoolClientCredentials> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("client_name", clientName);
    return request.send(
      this.requestCtx,
      UserPoolClientCredentialsSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret`. */
  public rotateSecret(
    organizationId: string,
    harborId: string,
    poolName: string,
    clientName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("client_name", clientName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
