// this file is @generated

import {
  type CreateManagedPostgresqlUserCrdRequestBody,
  CreateManagedPostgresqlUserCrdRequestBodySerializer,
} from "../models/createManagedPostgresqlUserCrdRequestBody.js";
import {
  type ManagedPostgresqlUserCrdSpecResponse,
  ManagedPostgresqlUserCrdSpecResponseSerializer,
} from "../models/managedPostgresqlUserCrdSpecResponse.js";
import {
  type ManagedPostgresqlUserResponse,
  ManagedPostgresqlUserResponseSerializer,
} from "../models/managedPostgresqlUserResponse.js";
import {
  type PatchManagedPostgresqlUserCrdRequestBody,
  PatchManagedPostgresqlUserCrdRequestBodySerializer,
} from "../models/patchManagedPostgresqlUserCrdRequestBody.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The managed postgre sql users operations, reached through the client's `managedPostgreSqlUsers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ManagedPostgreSqlUsers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users`. */
  public listOrganizationManagedPostgresqlUsers(
    organizationId: string,
    clusterId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlUserResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cluster_id", clusterId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ManagedPostgresqlUserResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd`. */
  public createCrd(
    organizationId: string,
    clusterId: string,
    createManagedPostgresqlUserCrdRequestBody: CreateManagedPostgresqlUserCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlUserResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cluster_id", clusterId, "simple", false);
    request.setBody(
      CreateManagedPostgresqlUserCrdRequestBodySerializer.serialize(
        createManagedPostgresqlUserCrdRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      ManagedPostgresqlUserResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}`. */
  public retrieveOrganizationManagedPostgresqlUser(
    organizationId: string,
    clusterId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlUserResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cluster_id", clusterId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlUserResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`. */
  public retrieveOrganizationManagedPostgresqlUserCrd(
    organizationId: string,
    clusterId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlUserCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cluster_id", clusterId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlUserCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`. */
  public deleteOrganizationManagedPostgresqlUserCrd(
    organizationId: string,
    clusterId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cluster_id", clusterId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd`. */
  public updateOrganizationManagedPostgresqlUserCrd(
    organizationId: string,
    clusterId: string,
    userId: string,
    patchManagedPostgresqlUserCrdRequestBody: PatchManagedPostgresqlUserCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cluster_id", clusterId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setBody(
      PatchManagedPostgresqlUserCrdRequestBodySerializer.serialize(
        patchManagedPostgresqlUserCrdRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
