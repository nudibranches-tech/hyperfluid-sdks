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
  range?: MetricsRange | undefined;
  source?: UsageSource | undefined;
}

/** The query and header parameters of `listByPrincipal`. */
export interface TokenUsageTimeseriesListByPrincipalOptions {
  range?: MetricsRange | undefined;
  source?: UsageSource | undefined;
}

/** The token usage timeseries operations, reached through the client's `tokenUsage.timeseries`. */
export class TokenUsageTimeseries {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Token consumption over the range, one point per (bucket, model) — the trend
   * chart draws a series per model.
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
   * Token consumption over the range, one point per (bucket, principal) — the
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
