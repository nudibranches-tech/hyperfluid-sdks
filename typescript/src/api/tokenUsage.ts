// this file is @generated

import type { MetricsRange } from "../models/metricsRange.js";
import { type ModelUsage, ModelUsageSerializer } from "../models/modelUsage.js";
import {
  type PrincipalUsage,
  PrincipalUsageSerializer,
} from "../models/principalUsage.js";
import type { UsageSource } from "../models/usageSource.js";
import { type UsageSummary, UsageSummarySerializer } from "../models/usageSummary.js";
import { decodeList, decodePath } from "../decode.js";
import { TokenUsageTimeseries } from "./tokenUsageTimeseries.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse } from "../streaming.js";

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

/** The token usage operations, reached through the client's `tokenUsage`. */
export class TokenUsage {
  private _timeseries?: TokenUsageTimeseries;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The timeseries operations. */
  public get timeseries(): TokenUsageTimeseries {
    this._timeseries ??= new TokenUsageTimeseries(this.requestCtx);
    return this._timeseries;
  }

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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ModelUsageSerializer.parse(item, decodePath(p, i))
        ),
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          PrincipalUsageSerializer.parse(item, decodePath(p, i))
        ),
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
  ): APIPromise<BinaryResponse> {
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
}
