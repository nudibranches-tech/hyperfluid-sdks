// this file is @generated

import {
  type ManagedPostgresqlExtensionsResponse,
  ManagedPostgresqlExtensionsResponseSerializer,
} from "../models/managedPostgresqlExtensionsResponse.js";
import {
  type SetManagedPostgresqlExtensionsRequestBody,
  SetManagedPostgresqlExtensionsRequestBodySerializer,
} from "../models/setManagedPostgresqlExtensionsRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The managed postgre sq ls managed postgresqls extensions operations, reached through the client's `managedPostgreSqLs.managedPostgresqls.extensions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ManagedPostgreSqLsManagedPostgresqlsExtensions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`. */
  public list(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlExtensionsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlExtensionsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions`. */
  public update(
    organizationId: string,
    instanceId: string,
    setManagedPostgresqlExtensionsRequestBody: SetManagedPostgresqlExtensionsRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      SetManagedPostgresqlExtensionsRequestBodySerializer.serialize(
        setManagedPostgresqlExtensionsRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
