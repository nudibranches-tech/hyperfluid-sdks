// this file is @generated

import {
  type ContainerAppArgocdResponse,
  ContainerAppArgocdResponseSerializer,
} from "../models/containerAppArgocdResponse.js";
import { ArgoCdApplications } from "./argoCdApplications.js";
import { ArgoCdConnection } from "./argoCdConnection.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The argo cd operations, reached through the client's `argoCd`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ArgoCd {
  private _applications?: ArgoCdApplications;
  private _connection?: ArgoCdConnection;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The applications operations. */
  public get applications(): ArgoCdApplications {
    this._applications ??= new ArgoCdApplications(this.requestCtx);
    return this._applications;
  }

  /** The connection operations. */
  public get connection(): ArgoCdConnection {
    this._connection ??= new ArgoCdConnection(this.requestCtx);
    return this._connection;
  }

  /** `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd`. */
  public retrieve(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppArgocdResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.send(
      this.requestCtx,
      ContainerAppArgocdResponseSerializer.parse,
      requestOptions
    );
  }
}
