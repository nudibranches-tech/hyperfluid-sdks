// this file is @generated

import {
  type VulnerabilityExport,
  VulnerabilityExportSerializer,
} from "../models/vulnerabilityExport.js";
import type { VulnerabilityExportFormat } from "../models/vulnerabilityExportFormat.js";
import {
  type VulnerabilityExportRequest,
  VulnerabilityExportRequestSerializer,
} from "../models/vulnerabilityExportRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `exportHarborVulnerabilities`. */
export interface WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions {
  /** `json` (default), `csv` or `markdown`. */
  format?: VulnerabilityExportFormat | undefined;
}

/** The query and header parameters of `exportOrgVulnerabilities`. */
export interface WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions {
  /** `json` (default), `csv` or `markdown`. */
  format?: VulnerabilityExportFormat | undefined;
}

/**
 * The workload security vulnerabilities operations, reached through the client's `workloadSecurity.vulnerabilities`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class WorkloadSecurityVulnerabilities {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Every vulnerability found in one environment's workloads. */
  public exportHarborVulnerabilities(
    organizationId: string,
    harborId: string,
    options?: WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VulnerabilityExport> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("format", options?.format);
    return request.send(
      this.requestCtx,
      VulnerabilityExportSerializer.parse,
      requestOptions
    );
  }

  /** The vulnerabilities of the named workloads of one environment. */
  public exportSelectedVulnerabilities(
    organizationId: string,
    harborId: string,
    vulnerabilityExportRequest: VulnerabilityExportRequest,
    requestOptions?: RequestOptions
  ): APIPromise<VulnerabilityExport> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      VulnerabilityExportRequestSerializer.serialize(vulnerabilityExportRequest)
    );
    return request.send(
      this.requestCtx,
      VulnerabilityExportSerializer.parse,
      requestOptions
    );
  }

  /**
   * Every vulnerability found in the organization's workloads, one entry per
   * CVE, package and installed version, with the workloads it affects. Images
   * without a usable scan are named in the file.
   */
  public exportOrgVulnerabilities(
    organizationId: string,
    options?: WorkloadSecurityVulnerabilitiesExportOrgVulnerabilitiesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VulnerabilityExport> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/workload-security/vulnerabilities/export"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("format", options?.format);
    return request.send(
      this.requestCtx,
      VulnerabilityExportSerializer.parse,
      requestOptions
    );
  }
}
