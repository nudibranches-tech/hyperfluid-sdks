// this file is @generated

import type { BifrostEventDto } from "../models/bifrostEventDto.js";
import type { BifrostEventStatus } from "../models/bifrostEventStatus.js";
import {
  type BifrostEventsResponse,
  BifrostEventsResponseSerializer,
} from "../models/bifrostEventsResponse.js";
import {
  type BifrostOverviewResponse,
  BifrostOverviewResponseSerializer,
} from "../models/bifrostOverviewResponse.js";
import type { BifrostProtocol } from "../models/bifrostProtocol.js";
import {
  type BifrostTimeseriesResponse,
  BifrostTimeseriesResponseSerializer,
} from "../models/bifrostTimeseriesResponse.js";
import {
  type BifrostTopResponse,
  BifrostTopResponseSerializer,
} from "../models/bifrostTopResponse.js";
import type { MetricsRange } from "../models/metricsRange.js";
import type { TimeseriesMetric } from "../models/timeseriesMetric.js";
import type { TopDimension } from "../models/topDimension.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listEvents`. */
export interface MonitoringBifrostListEventsOptions {
  /** Trailing window ending now (default `1h`). Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of an explicit window, RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 30 days, at least one step) and echoed.
   */
  to?: Date | undefined;
  /**
   * Free-text search, matched case-insensitively as a substring against
   * the raw event line (fingerprint/table/principal — whichever field the
   * term appears in).
   */
  search?: string | undefined;
  protocol?: BifrostProtocol | undefined;
  status?: BifrostEventStatus | undefined;
  /**
   * Opaque pagination cursor from a previous page's `next_cursor`. Absent
   * for the first page.
   */
  cursor?: string | undefined;
  /** Page size, clamped to 1..=500 (default 100). */
  limit?: number | undefined;
}

/** The query and header parameters of `retrieveOverview`. */
export interface MonitoringBifrostRetrieveOverviewOptions {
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

/** The query and header parameters of `listTimeseries`. */
export interface MonitoringBifrostListTimeseriesOptions {
  /** Trailing window ending now (default `1h`). Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of an explicit window, RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 30 days, at least one step) and echoed.
   */
  to?: Date | undefined;
  metric: TimeseriesMetric;
}

/** The query and header parameters of `retrieveTop`. */
export interface MonitoringBifrostRetrieveTopOptions {
  /** Trailing window ending now (default `1h`). Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of an explicit window, RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 30 days, at least one step) and echoed.
   */
  to?: Date | undefined;
  dimension: TopDimension;
}

/**
 * The monitoring bifrost operations, reached through the client's `monitoring.bifrost`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class MonitoringBifrost {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Get the Bifrost data-consumption audit event feed (paginated, newest
   * first). Restricted to organization editors/admins — the per-event feed
   * names who touched sensitive data (mirrors `get_monitoring_logs`'s gate).
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listEvents(
    organizationId: string,
    options?: MonitoringBifrostListEventsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<BifrostEventsResponse, BifrostEventDto> {
    return new PagePromise<BifrostEventsResponse, BifrostEventDto>(
      {
        style: "cursor",
        items: (page) => page.events,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#listEvents(
            organizationId,
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #listEvents(
    organizationId: string,
    options?: MonitoringBifrostListEventsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BifrostEventsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/bifrost/events"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("protocol", options?.protocol);
    request.setQueryParam("status", options?.status);
    request.setQueryParam("cursor", options?.cursor);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      BifrostEventsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get Bifrost data-consumption KPI aggregates for an organization. */
  public retrieveOverview(
    organizationId: string,
    options?: MonitoringBifrostRetrieveOverviewOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BifrostOverviewResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/bifrost/overview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    return request.send(
      this.requestCtx,
      BifrostOverviewResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get Bifrost data-consumption volume over time, broken down by protocol. */
  public listTimeseries(
    organizationId: string,
    options: MonitoringBifrostListTimeseriesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BifrostTimeseriesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/bifrost/timeseries"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("metric", options.metric);
    return request.send(
      this.requestCtx,
      BifrostTimeseriesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get Bifrost data-consumption top-N breakdown by table, principal,
   * protocol, or sensitivity tier.
   *
   * `dimension=tier` is NOT a LogsQL grouping (Bifrost events carry no
   * sensitivity tier — classification lives in Console/Vauban, not Bifrost):
   * this handler runs the `table` grouping and joins each table's tier from
   * `table_classifications_service` at read time (ADR-0022), bucketing any
   * table with no classification row as `"unclassified"` — never fabricated.
   */
  public retrieveTop(
    organizationId: string,
    options: MonitoringBifrostRetrieveTopOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BifrostTopResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/bifrost/top"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("dimension", options.dimension);
    return request.send(
      this.requestCtx,
      BifrostTopResponseSerializer.parse,
      requestOptions
    );
  }
}
