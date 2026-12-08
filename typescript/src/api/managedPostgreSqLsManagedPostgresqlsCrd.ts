// this file is @generated

import {
  type ManagedPostgresqlCrdSpecResponse,
  ManagedPostgresqlCrdSpecResponseSerializer,
} from "../models/managedPostgresqlCrdSpecResponse.js";
import {
  type PatchManagedPostgresqlCrdRequestBody,
  PatchManagedPostgresqlCrdRequestBodySerializer,
} from "../models/patchManagedPostgresqlCrdRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The managed postgre sq ls managed postgresqls crd operations, reached through the client's `managedPostgreSqLs.managedPostgresqls.crd`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ManagedPostgreSqLsManagedPostgresqlsCrd {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`. */
  public retrieve(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`. */
  public delete(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`. */
  public update(
    organizationId: string,
    instanceId: string,
    patchManagedPostgresqlCrdRequestBody: PatchManagedPostgresqlCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      PatchManagedPostgresqlCrdRequestBodySerializer.serialize(
        patchManagedPostgresqlCrdRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd/restart`. */
  public restart(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd/restart"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
