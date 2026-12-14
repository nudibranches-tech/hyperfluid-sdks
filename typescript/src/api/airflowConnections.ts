// this file is @generated

import {
  type ForeignAirflowConnectionsResponse,
  ForeignAirflowConnectionsResponseSerializer,
} from "../models/foreignAirflowConnectionsResponse.js";
import { AirflowConnectionsConnections } from "./airflowConnectionsConnections.js";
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
  private _connections?: AirflowConnectionsConnections;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The connections operations. */
  public get connections(): AirflowConnectionsConnections {
    this._connections ??= new AirflowConnectionsConnections(this.requestCtx);
    return this._connections;
  }

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections`. */
  public listOrganizationAirflowForeignConnections(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ForeignAirflowConnectionsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      ForeignAirflowConnectionsResponseSerializer.parse,
      requestOptions
    );
  }
}
