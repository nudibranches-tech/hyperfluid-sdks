// this file is @generated

import {
  type ManagedPostgresqlCrdSpecResponse,
  ManagedPostgresqlCrdSpecResponseSerializer,
} from "../models/managedPostgresqlCrdSpecResponse.js";
import {
  type ManagedPostgresqlResponse,
  ManagedPostgresqlResponseSerializer,
} from "../models/managedPostgresqlResponse.js";
import {
  type PatchManagedPostgresqlCrdRequestBody,
  PatchManagedPostgresqlCrdRequestBodySerializer,
} from "../models/patchManagedPostgresqlCrdRequestBody.js";
import { ManagedPostgreSqLsManagedPostgresqlsExtensions } from "./managedPostgreSqLsManagedPostgresqlsExtensions.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { EventStream } from "../streaming.js";

/** The query and header parameters of `listLogs`. */
export interface ManagedPostgreSqLsManagedPostgresqlsListLogsOptions {
  /** Number of recent log lines to include before streaming live output. Defaults to 100. */
  tailLines?: number | undefined;
  /** Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a finite response. */
  follow?: boolean | undefined;
}

/** The managed postgre sq ls managed postgresqls operations, reached through the client's `managedPostgreSqLs.managedPostgresqls`. */
export class ManagedPostgreSqLsManagedPostgresqls {
  private _extensions?: ManagedPostgreSqLsManagedPostgresqlsExtensions;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The extensions operations. */
  public get extensions(): ManagedPostgreSqLsManagedPostgresqlsExtensions {
    this._extensions ??= new ManagedPostgreSqLsManagedPostgresqlsExtensions(
      this.requestCtx
    );
    return this._extensions;
  }

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}`. */
  public retrieve(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      ManagedPostgresqlResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`. */
  public retrieveCrd(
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
  public deleteCrd(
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
  public updateCrd(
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

  /** `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs`. */
  public listLogs(
    organizationId: string,
    instanceId: string,
    options?: ManagedPostgreSqLsManagedPostgresqlsListLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EventStream> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setQueryParam("tail_lines", options?.tailLines);
    request.setQueryParam("follow", options?.follow);
    return request.sendEventStream(this.requestCtx, requestOptions);
  }
}
