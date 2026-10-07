// this file is @generated

import type { MetricsRange } from "../models/metricsRange.js";
import { type ModelUsage, ModelUsageSerializer } from "../models/modelUsage.js";
import {
  type ModelUsageTimePoint,
  ModelUsageTimePointSerializer,
} from "../models/modelUsageTimePoint.js";
import {
  type PrincipalUsage,
  PrincipalUsageSerializer,
} from "../models/principalUsage.js";
import {
  type PrincipalUsageTimePoint,
  PrincipalUsageTimePointSerializer,
} from "../models/principalUsageTimePoint.js";
import type { UsageSource } from "../models/usageSource.js";
import { type UsageSummary, UsageSummarySerializer } from "../models/usageSummary.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listByModel`. */
export interface TokenUsageListByModelOptions {
  range?: MetricsRange | undefined;
  source?: UsageSource | undefined;
}

/** The query and header parameters of `listByPrincipal`. */
export interface TokenUsageListByPrincipalOptions {
  range?: MetricsRange | undefined;
  source?: UsageSource | undefined;
}

/** The query and header parameters of `retrieveReport`. */
export interface TokenUsageRetrieveReportOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `retrieveSummary`. */
export interface TokenUsageRetrieveSummaryOptions {
  range?: MetricsRange | undefined;
  source?: UsageSource | undefined;
}

/** The query and header parameters of `listTimeseriesByModel`. */
export interface TokenUsageListTimeseriesByModelOptions {
  range?: MetricsRange | undefined;
  source?: UsageSource | undefined;
}

/** The query and header parameters of `listTimeseriesByPrincipal`. */
export interface TokenUsageListTimeseriesByPrincipalOptions {
  range?: MetricsRange | undefined;
  source?: UsageSource | undefined;
}

/** The token usage operations, reached through the client's `tokenUsage`. */
export class TokenUsage {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Token totals broken down by model. */
  public listByModel(
    organizationId: string,
    options?: TokenUsageListByModelOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ModelUsage[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/token-usage/by-model"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("source", options?.source);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => ModelUsageSerializer.parse(item)),
      requestOptions
    );
  }

  /** Token totals broken down by principal (api key / service account / user). */
  public listByPrincipal(
    organizationId: string,
    options?: TokenUsageListByPrincipalOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PrincipalUsage[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/token-usage/by-principal"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("source", options?.source);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => PrincipalUsageSerializer.parse(item)),
      requestOptions
    );
  }

  /**
   * Accounting report as a downloadable PDF (totals + by-model + by-principal
   * tables) for the range.
   */
  public retrieveReport(
    organizationId: string,
    options?: TokenUsageRetrieveReportOptions,
    requestOptions?: RequestOptions
  ): APIPromise<Uint8Array> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/token-usage/report.pdf"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** Org-wide token totals for the range. */
  public retrieveSummary(
    organizationId: string,
    options?: TokenUsageRetrieveSummaryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<UsageSummary> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/token-usage/summary"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("source", options?.source);
    return request.send(this.requestCtx, UsageSummarySerializer.parse, requestOptions);
  }

  /**
   * Token consumption over the range, one point per (bucket, model) — the trend
   * chart draws a series per model.
   */
  public listTimeseriesByModel(
    organizationId: string,
    options?: TokenUsageListTimeseriesByModelOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ModelUsageTimePoint[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-model"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("source", options?.source);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => ModelUsageTimePointSerializer.parse(item)),
      requestOptions
    );
  }

  /**
   * Token consumption over the range, one point per (bucket, principal) — the
   * trend chart draws a series per api key / service account / user.
   */
  public listTimeseriesByPrincipal(
    organizationId: string,
    options?: TokenUsageListTimeseriesByPrincipalOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PrincipalUsageTimePoint[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-principal"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("source", options?.source);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => PrincipalUsageTimePointSerializer.parse(item)),
      requestOptions
    );
  }
}
