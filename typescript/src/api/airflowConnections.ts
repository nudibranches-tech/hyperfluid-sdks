// this file is @generated

import {
  type AirflowConnectionResponse,
  AirflowConnectionResponseSerializer,
} from "../models/airflowConnectionResponse.js";
import {
  type AirflowConnectionS3Session,
  AirflowConnectionS3SessionSerializer,
} from "../models/airflowConnectionS3Session.js";
import {
  type CreateAirflowConnectionRequest,
  CreateAirflowConnectionRequestSerializer,
} from "../models/createAirflowConnectionRequest.js";
import {
  type PatchAirflowConnectionRequest,
  PatchAirflowConnectionRequestSerializer,
} from "../models/patchAirflowConnectionRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The airflow connections operations, reached through the client's `airflowConnections`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AirflowConnections {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections`. */
  public listOrganizationAirflowConnections(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowConnectionResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AirflowConnectionResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections`. */
  public createOrganizationAirflowConnection(
    organizationId: string,
    instanceId: string,
    createAirflowConnectionRequest: CreateAirflowConnectionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowConnectionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      CreateAirflowConnectionRequestSerializer.serialize(createAirflowConnectionRequest)
    );
    return request.send(
      this.requestCtx,
      AirflowConnectionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`. */
  public retrieveOrganizationAirflowConnection(
    organizationId: string,
    instanceId: string,
    connectionName: string,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowConnectionResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setPathParam("connection_name", connectionName);
    return request.send(
      this.requestCtx,
      AirflowConnectionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`. */
  public deleteOrganizationAirflowConnection(
    organizationId: string,
    instanceId: string,
    connectionName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setPathParam("connection_name", connectionName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`. */
  public updateOrganizationAirflowConnection(
    organizationId: string,
    instanceId: string,
    connectionName: string,
    patchAirflowConnectionRequest: PatchAirflowConnectionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setPathParam("connection_name", connectionName);
    request.setBody(
      PatchAirflowConnectionRequestSerializer.serialize(patchAirflowConnectionRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * The environment identity asking is not the identity the session is minted
   * for, and that separation is the whole design.
   *
   * A task pod authenticates as the environment's data-plane service account —
   * the one ADR-0020 §3 makes every DAG act as, whose credentials already sit in
   * the reserved `hyperfluid_default` row. That proves *which environment* is
   * asking. What it gets is a session for the **connection's own** scoped
   * identity, so the access level stays a property of the declaration (D2) and
   * two connections on one environment still differ.
   *
   * Three checks, none of them redundant:
   *
   * 1. the caller is a service account, and it is *this* environment's
   *    (`Airflow.status.dataPlaneIdentity`, published by the operator so the
   *    derivation lives in one binary);
   * 2. the declaration is bound to this environment — `scoped_connection`
   *    compares the CR's `airflowRef.uid`, so a same-named replacement does not
   *    inherit it;
   * 3. the principal the declaration names is a platform identity owned by that
   *    very declaration. Without this, a forged `status.objectStorePrincipal`
   *    would be a request to mint a session for any subject at all; with it, a
   *    forged value names an account whose managed owner is not this connection
   *    and the mint never happens.
   */
  public createS3Session(
    organizationId: string,
    instanceId: string,
    connectionName: string,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowConnectionS3Session> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}/s3-session"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setPathParam("connection_name", connectionName);
    return request.send(
      this.requestCtx,
      AirflowConnectionS3SessionSerializer.parse,
      requestOptions
    );
  }
}
