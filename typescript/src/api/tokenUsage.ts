// this file is @generated

import {
  type AiUsageBreakdownResponse,
  AiUsageBreakdownResponseSerializer,
} from "../models/aiUsageBreakdownResponse.js";
import type { AiUsagePrincipalType } from "../models/aiUsagePrincipalType.js";
import {
  type AiUsageSummaryResponse,
  AiUsageSummaryResponseSerializer,
} from "../models/aiUsageSummaryResponse.js";
import {
  type AiUsageTimeseriesResponse,
  AiUsageTimeseriesResponseSerializer,
} from "../models/aiUsageTimeseriesResponse.js";
import type { MetricsRange } from "../models/metricsRange.js";
import {
  type ModelSitesResponse,
  ModelSitesResponseSerializer,
} from "../models/modelSitesResponse.js";
import { type ModelUsage, ModelUsageSerializer } from "../models/modelUsage.js";
import type { OrgAiUsageGroupBy } from "../models/orgAiUsageGroupBy.js";
import {
  type PrincipalUsage,
  PrincipalUsageSerializer,
} from "../models/principalUsage.js";
import {
  type UsageBySiteResponse,
  UsageBySiteResponseSerializer,
} from "../models/usageBySiteResponse.js";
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

/** The query and header parameters of `listOrganizationInferenceSites`. */
export interface TokenUsageListOrganizationInferenceSitesOptions {
  /** The shared model's name. */
  model: string;
}

/** The query and header parameters of `retrieveOrganizationInferenceUsageBySite`. */
export interface TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions {
  /** Start of the window, RFC 3339. */
  from: Date;
  /** End of the window (exclusive), RFC 3339, after `from`. */
  to: Date;
}

/** The query and header parameters of `retrieveOrganizationSapienceAiUsageBreakdown`. */
export interface TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions {
  /** Start of the window, RFC 3339. */
  from: Date;
  /**
   * End of the window (exclusive), RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 400 days) and echoed by the answer.
   */
  to: Date;
  /** Comma-separated model names, matched exactly. */
  models?: string | undefined;
  /** With `principal_id`: restrict to one principal. */
  principalType?: AiUsagePrincipalType | undefined;
  principalId?: string | undefined;
  groupBy: OrgAiUsageGroupBy;
}

/** The query and header parameters of `retrieveOrganizationSapienceAiUsageSummary`. */
export interface TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions {
  /** Start of the window, RFC 3339. */
  from: Date;
  /**
   * End of the window (exclusive), RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 400 days) and echoed by the answer.
   */
  to: Date;
  /** Comma-separated model names, matched exactly. */
  models?: string | undefined;
  /** With `principal_id`: restrict to one principal. */
  principalType?: AiUsagePrincipalType | undefined;
  principalId?: string | undefined;
  /** Also answer for the window of the same length ending at `from`. */
  compare?: boolean | undefined;
}

/** The query and header parameters of `listOrganizationSapienceAiUsageTimeseries`. */
export interface TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions {
  /** Start of the window, RFC 3339. */
  from: Date;
  /**
   * End of the window (exclusive), RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 400 days) and echoed by the answer.
   */
  to: Date;
  /** Comma-separated model names, matched exactly. */
  models?: string | undefined;
  /** With `principal_id`: restrict to one principal. */
  principalType?: AiUsagePrincipalType | undefined;
  principalId?: string | undefined;
  groupBy: OrgAiUsageGroupBy;
  /**
   * Series kept before the rest is summed into `__other__`: 1 to 20,
   * default 8.
   */
  limit?: number | undefined;
}

/** The query and header parameters of `listByModel`. */
export interface TokenUsageListByModelOptions {
  /** Trailing window ending now. Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of the window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of the window (exclusive), RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 400 days) and echoed by the answer.
   */
  to?: Date | undefined;
  /**
   * Force a store. Without it, the live one answers when it still holds the
   * whole window, the hourly rollup otherwise.
   */
  source?: UsageSource | undefined;
}

/** The query and header parameters of `listByPrincipal`. */
export interface TokenUsageListByPrincipalOptions {
  /** Trailing window ending now. Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of the window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of the window (exclusive), RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 400 days) and echoed by the answer.
   */
  to?: Date | undefined;
  /**
   * Force a store. Without it, the live one answers when it still holds the
   * whole window, the hourly rollup otherwise.
   */
  source?: UsageSource | undefined;
}

/** The query and header parameters of `retrieveSummary`. */
export interface TokenUsageRetrieveSummaryOptions {
  /** Trailing window ending now. Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of the window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of the window (exclusive), RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 400 days) and echoed by the answer.
   */
  to?: Date | undefined;
  /**
   * Force a store. Without it, the live one answers when it still holds the
   * whole window, the hourly rollup otherwise.
   */
  source?: UsageSource | undefined;
}

/**
 * The token usage operations, reached through the client's `tokenUsage`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class TokenUsage {
  private _timeseries?: TokenUsageTimeseries;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The timeseries operations. */
  public get timeseries(): TokenUsageTimeseries {
    this._timeseries ??= new TokenUsageTimeseries(this.requestCtx);
    return this._timeseries;
  }

  /**
   * The sites serving a shared model, with their certifications and whether
   * they are the organization's own.
   *
   * The implicit local site is listed when the model runs in the cluster and a
   * local site name is configured. Each site says whether its engines keep the
   * organization's prompt cache apart from other organizations'
   * (`cache_isolated`, read from the gateway; `null` when it cannot tell).
   */
  public listOrganizationInferenceSites(
    organizationId: string,
    options: TokenUsageListOrganizationInferenceSitesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ModelSitesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/inference/sites"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("model", options.model);
    return request.send(
      this.requestCtx,
      ModelSitesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Tokens and requests of the organization per serving site and route reason.
   *
   * Read from the hourly rollup, so it lags by up to an hour and covers up to
   * the last 400 days. Usage the gateway did not attribute to a site comes back
   * as a row with neither `site` nor `route_reason`.
   */
  public retrieveOrganizationInferenceUsageBySite(
    organizationId: string,
    options: TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions,
    requestOptions?: RequestOptions
  ): APIPromise<UsageBySiteResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/inference/usage-by-site"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("from", options.from);
    request.setQueryParam("to", options.to);
    return request.send(
      this.requestCtx,
      UsageBySiteResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The organization's AI usage over a window, one row per model or principal.
   *
   * Sorted by total tokens, at most 500 rows.
   */
  public retrieveOrganizationSapienceAiUsageBreakdown(
    organizationId: string,
    options: TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AiUsageBreakdownResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/ai-usage/breakdown"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("from", options.from);
    request.setQueryParam("to", options.to);
    request.setQueryParam("models", options?.models);
    request.setQueryParam("principal_type", options?.principalType);
    request.setQueryParam("principal_id", options?.principalId);
    request.setQueryParam("group_by", options.groupBy);
    return request.send(
      this.requestCtx,
      AiUsageBreakdownResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Totals of the organization's AI usage over a window.
   *
   * Answered from the live metrics store when it holds the whole window, from the
   * hourly rollup otherwise (`source`). On the rollup the error count and the
   * latency figures are `null`. With `compare=true`, `previous` holds the same
   * totals for the window of equal length that ends at `from`.
   */
  public retrieveOrganizationSapienceAiUsageSummary(
    organizationId: string,
    options: TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AiUsageSummaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/ai-usage/summary"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("from", options.from);
    request.setQueryParam("to", options.to);
    request.setQueryParam("models", options?.models);
    request.setQueryParam("principal_type", options?.principalType);
    request.setQueryParam("principal_id", options?.principalId);
    request.setQueryParam("compare", options?.compare);
    return request.send(
      this.requestCtx,
      AiUsageSummaryResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The organization's AI usage over time, one series per model or principal.
   *
   * The `limit` largest series by total tokens are returned, the rest summed into
   * one `__other__` series. Every series has a point for every step, ascending,
   * zero-filled. A point's `ts` is the start of its step.
   */
  public listOrganizationSapienceAiUsageTimeseries(
    organizationId: string,
    options: TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AiUsageTimeseriesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/ai-usage/timeseries"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("from", options.from);
    request.setQueryParam("to", options.to);
    request.setQueryParam("models", options?.models);
    request.setQueryParam("principal_type", options?.principalType);
    request.setQueryParam("principal_id", options?.principalId);
    request.setQueryParam("group_by", options.groupBy);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      AiUsageTimeseriesResponseSerializer.parse,
      requestOptions
    );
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
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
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
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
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

  /** Org-wide token totals for the window. */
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
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("source", options?.source);
    return request.send(this.requestCtx, UsageSummarySerializer.parse, requestOptions);
  }
}
