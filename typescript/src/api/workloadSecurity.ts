// this file is @generated

import {
  type ImageScanDetail,
  ImageScanDetailSerializer,
} from "../models/imageScanDetail.js";
import { type MapBadge, MapBadgeSerializer } from "../models/mapBadge.js";
import { type ObservedFlows, ObservedFlowsSerializer } from "../models/observedFlows.js";
import {
  type OrgRescanRequestBody,
  OrgRescanRequestBodySerializer,
} from "../models/orgRescanRequestBody.js";
import {
  type OrganizationWorkloadView,
  OrganizationWorkloadViewSerializer,
} from "../models/organizationWorkloadView.js";
import {
  type RescanResponse,
  RescanResponseSerializer,
} from "../models/rescanResponse.js";
import { type RestartRow, RestartRowSerializer } from "../models/restartRow.js";
import { decodeList, decodePath } from "../decode.js";
import { WorkloadSecurityCvePolicies } from "./workloadSecurityCvePolicies.js";
import { WorkloadSecuritySettings } from "./workloadSecuritySettings.js";
import { WorkloadSecurityVulnerabilities } from "./workloadSecurityVulnerabilities.js";
import { WorkloadSecurityWorkloads } from "./workloadSecurityWorkloads.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listRestarts`. */
export interface WorkloadSecurityListRestartsOptions {
  window?: string | undefined;
}

/**
 * The workload security operations, reached through the client's `workloadSecurity`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class WorkloadSecurity {
  private _cvePolicies?: WorkloadSecurityCvePolicies;
  private _settings?: WorkloadSecuritySettings;
  private _vulnerabilities?: WorkloadSecurityVulnerabilities;
  private _workloads?: WorkloadSecurityWorkloads;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The cve policies operations. */
  public get cvePolicies(): WorkloadSecurityCvePolicies {
    this._cvePolicies ??= new WorkloadSecurityCvePolicies(this.requestCtx);
    return this._cvePolicies;
  }

  /** The settings operations. */
  public get settings(): WorkloadSecuritySettings {
    this._settings ??= new WorkloadSecuritySettings(this.requestCtx);
    return this._settings;
  }

  /** The vulnerabilities operations. */
  public get vulnerabilities(): WorkloadSecurityVulnerabilities {
    this._vulnerabilities ??= new WorkloadSecurityVulnerabilities(this.requestCtx);
    return this._vulnerabilities;
  }

  /** The workloads operations. */
  public get workloads(): WorkloadSecurityWorkloads {
    this._workloads ??= new WorkloadSecurityWorkloads(this.requestCtx);
    return this._workloads;
  }

  /**
   * The network flows observed for all the environment's workloads together.
   * `available: false` when the flow metrics cannot be read.
   */
  public listFlows(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ObservedFlows> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/flows"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, ObservedFlowsSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges`. */
  public listMapBadges(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<MapBadge[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          MapBadgeSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * The restarts of the environment's workloads: their total, the last
   * termination, and the count over the last hour and the last 24 hours. A window
   * is null when its metrics cannot be read.
   *
   * `?window=1h` or `?window=24h` computes only that window and leaves the other
   * null.
   */
  public listRestarts(
    organizationId: string,
    harborId: string,
    options?: WorkloadSecurityListRestartsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<RestartRow[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/restarts"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("window", options?.window);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RestartRowSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}`. */
  public retrieveImage(
    organizationId: string,
    digest: string,
    requestOptions?: RequestOptions
  ): APIPromise<ImageScanDetail> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/workload-security/images/{digest}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("digest", digest);
    return request.send(this.requestCtx, ImageScanDetailSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/workload-security/overview`. */
  public retrieveOverview(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationWorkloadView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/workload-security/overview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrganizationWorkloadViewSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/workload-security/rescan`. */
  public rescan(
    organizationId: string,
    orgRescanRequestBody: OrgRescanRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<RescanResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/workload-security/rescan"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(OrgRescanRequestBodySerializer.serialize(orgRescanRequestBody));
    return request.send(this.requestCtx, RescanResponseSerializer.parse, requestOptions);
  }
}
