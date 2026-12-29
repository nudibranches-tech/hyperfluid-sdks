// this file is @generated

import {
  type CatalogResponse,
  CatalogResponseSerializer,
} from "../models/catalogResponse.js";
import {
  type GcStatusResponse,
  GcStatusResponseSerializer,
} from "../models/gcStatusResponse.js";
import {
  type RegistryUsageResponse,
  RegistryUsageResponseSerializer,
} from "../models/registryUsageResponse.js";
import { RegistryViewsProjects } from "./registryViewsProjects.js";
import { RegistryViewsProxies } from "./registryViewsProxies.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The registry views operations, reached through the client's `registryViews`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RegistryViews {
  private _projects?: RegistryViewsProjects;
  private _proxies?: RegistryViewsProxies;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The projects operations. */
  public get projects(): RegistryViewsProjects {
    this._projects ??= new RegistryViewsProjects(this.requestCtx);
    return this._projects;
  }

  /** The proxies operations. */
  public get proxies(): RegistryViewsProxies {
    this._proxies ??= new RegistryViewsProxies(this.requestCtx);
    return this._proxies;
  }

  /**
   * List the repositories of the harbor's registry, every project included.
   * Requires `registry:read` on the harbor.
   */
  public retrieveOrganizationHarborRegistryCatalog(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/catalog"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, CatalogResponseSerializer.parse, requestOptions);
  }

  /** Get the GC schedule and last-run status for the harbor's registry. Requires `registry:read` on the harbor. */
  public retrieveOrganizationHarborRegistry(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GcStatusResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      GcStatusResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Trigger a manual GC run on the harbor's registry.
   * Requires `registry:manage` on the harbor.
   */
  public registryOrganizationHarbor(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * The usage / quota read view for the harbor's registry.
   *
   * Covers every project. Requires `registry:read` on the harbor.
   */
  public retrieveOrganizationHarborRegistryUsage(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryUsageResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/usage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      RegistryUsageResponseSerializer.parse,
      requestOptions
    );
  }
}
