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
 * The airflow connections connections operations, reached through the client's `airflowConnections.connections`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AirflowConnectionsConnections {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections`. */
  public list(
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
  public create(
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
  public retrieve(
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
  public delete(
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
  public update(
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
   * Mint a short-lived S3 session scoped to one Airflow connection. Called by the
   * environment's own service account.
   *
   * The environment identity asking is not the identity the session is minted
   * for, and that separation is the whole design.
   */
  public createAirflowS3Session(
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
