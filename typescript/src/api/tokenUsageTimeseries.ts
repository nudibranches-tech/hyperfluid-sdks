// this file is @generated

import type { MetricsRange } from "../models/metricsRange.js";
import {
  type ModelUsageTimePoint,
  ModelUsageTimePointSerializer,
} from "../models/modelUsageTimePoint.js";
import {
  type PrincipalUsageTimePoint,
  PrincipalUsageTimePointSerializer,
} from "../models/principalUsageTimePoint.js";
import type { UsageSource } from "../models/usageSource.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listByModel`. */
export interface TokenUsageTimeseriesListByModelOptions {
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
export interface TokenUsageTimeseriesListByPrincipalOptions {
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
 * The token usage timeseries operations, reached through the client's `tokenUsage.timeseries`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class TokenUsageTimeseries {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Token consumption over the window, one point per (bucket, model) — the
   * trend chart draws a series per model.
   */
  public listByModel(
    organizationId: string,
    options?: TokenUsageTimeseriesListByModelOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ModelUsageTimePoint[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-model"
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
          ModelUsageTimePointSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Token consumption over the window, one point per (bucket, principal) — the
   * trend chart draws a series per api key / service account / user.
   */
  public listByPrincipal(
    organizationId: string,
    options?: TokenUsageTimeseriesListByPrincipalOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PrincipalUsageTimePoint[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-principal"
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
          PrincipalUsageTimePointSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
