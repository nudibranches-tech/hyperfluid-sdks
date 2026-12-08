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

  /** The workloads operations. */
  public get workloads(): WorkloadSecurityWorkloads {
    this._workloads ??= new WorkloadSecurityWorkloads(this.requestCtx);
    return this._workloads;
  }

  /**
   * The harbor-aggregate form of the per-workload observed-flow read
   * (`reads::declared_network_and_observed`) — same Hubble/VictoriaMetrics
   * PromQL shape (`flows::observed_flows_for_namespaces`, reusing
   * `flows.rs`), summed across every namespace the harbor's workloads
   * currently run in (normally one — ADR-0031), and the same `available:
   * false` degradation when Hubble metrics are absent.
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
   * `restart_count`/`last_termination_*` come from the latest inventory
   * snapshot; `restarts_1h`/`restarts_24h` are read from VictoriaMetrics
   * (`increase(kube_pod_container_status_restarts_total{...}[window])`),
   * namespace values gated through `PromIdent` (the same injection guard
   * every other PromQL builder in this crate uses — see `flows.rs`'s module
   * doc). `None` for both windows when VictoriaMetrics is unreachable or the
   * metric is absent — degrades, never 500s.
   *
   * `?window=1h` or `?window=24h` runs only that one PromQL query, leaving the
   * other window `None` in every row (one backend round trip instead of two).
   * Any other value (including unset) keeps the original both-windows
   * behaviour — `window` NEVER reaches the PromQL string itself (that stays a
   * hardcoded `"1h"`/`"24h"` literal either way), only selects which of the
   * two fixed queries to skip, so this cannot become an injection vector.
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
