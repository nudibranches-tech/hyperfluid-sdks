// this file is @generated

import {
  type CustomMetricNamesResponse,
  CustomMetricNamesResponseSerializer,
} from "../models/customMetricNamesResponse.js";
import {
  type CustomMetricsQueryRequest,
  CustomMetricsQueryRequestSerializer,
} from "../models/customMetricsQueryRequest.js";
import {
  type CustomMetricsQueryResponse,
  CustomMetricsQueryResponseSerializer,
} from "../models/customMetricsQueryResponse.js";
import type { MetricsRange } from "../models/metricsRange.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listNames`. */
export interface MonitoringContainerAppsCustomMetricsListNamesOptions {
  /** Trailing window ending now (default `1h`). Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of an explicit window, RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 30 days, at least one step) and echoed.
   */
  to?: Date | undefined;
}

/**
 * The monitoring container apps custom metrics operations, reached through the client's `monitoring.containerApps.customMetrics`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class MonitoringContainerAppsCustomMetrics {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * List the metric names a container app exposes.
   *
   * Names come from the app's own `spec.metrics` endpoint, as collected by the
   * `tenant-apps` scrape job. Empty when the app declares no metrics endpoint or
   * has not been scraped in the window.
   */
  public listNames(
    organizationId: string,
    appId: string,
    options?: MonitoringContainerAppsCustomMetricsListNamesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CustomMetricNamesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/names"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    return request.send(
      this.requestCtx,
      CustomMetricNamesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Run a PromQL query over a container app's own custom metrics.
   *
   * This is the one place a caller-written PromQL expression reaches the metrics
   * store (ADR-0051). It cannot read anything but this app's series: the store
   * applies `{job="tenant-apps",namespace=…,container_app=…}` to every selector
   * of the query. Malformed PromQL is a 400 carrying the store's message.
   */
  public query(
    organizationId: string,
    appId: string,
    customMetricsQueryRequest: CustomMetricsQueryRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CustomMetricsQueryResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/query"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setBody(
      CustomMetricsQueryRequestSerializer.serialize(customMetricsQueryRequest)
    );
    return request.send(
      this.requestCtx,
      CustomMetricsQueryResponseSerializer.parse,
      requestOptions
    );
  }
}
