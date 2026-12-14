// this file is @generated

import {
  type AnalyticsSummary,
  AnalyticsSummarySerializer,
} from "../models/analyticsSummary.js";
import {
  type AnalyticsTrends,
  AnalyticsTrendsSerializer,
} from "../models/analyticsTrends.js";
import {
  type CreateSavedQueryRequest,
  CreateSavedQueryRequestSerializer,
} from "../models/createSavedQueryRequest.js";
import {
  type ExecuteRequest,
  ExecuteRequestSerializer,
} from "../models/executeRequest.js";
import {
  type QueryHistoryEntry,
  QueryHistoryEntrySerializer,
} from "../models/queryHistoryEntry.js";
import {
  type QueryHistoryPage,
  QueryHistoryPageSerializer,
} from "../models/queryHistoryPage.js";
import type { QueryHistorySort } from "../models/queryHistorySort.js";
import { type QueryResult, QueryResultSerializer } from "../models/queryResult.js";
import { type QueryRun, QueryRunSerializer } from "../models/queryRun.js";
import { type ResultsPage, ResultsPageSerializer } from "../models/resultsPage.js";
import {
  type SavedQueriesPage,
  SavedQueriesPageSerializer,
} from "../models/savedQueriesPage.js";
import { type SavedQuery, SavedQuerySerializer } from "../models/savedQuery.js";
import type { SavedQuerySort } from "../models/savedQuerySort.js";
import type { SortDir } from "../models/sortDir.js";
import {
  type SqlCopilotRequest,
  SqlCopilotRequestSerializer,
} from "../models/sqlCopilotRequest.js";
import {
  type SqlCopilotResponse,
  SqlCopilotResponseSerializer,
} from "../models/sqlCopilotResponse.js";
import { type TagOptions, TagOptionsSerializer } from "../models/tagOptions.js";
import {
  type TinyQueryLimitsResponse,
  TinyQueryLimitsResponseSerializer,
} from "../models/tinyQueryLimitsResponse.js";
import { type TrinoMetadata, TrinoMetadataSerializer } from "../models/trinoMetadata.js";
import {
  type UpdateSavedQueryRequest,
  UpdateSavedQueryRequestSerializer,
} from "../models/updateSavedQueryRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listHarborTinyQueryAnalyticsSlowQueries`. */
export interface PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions {
  /** Trailing window: 1h, 6h, 24h, 7d, 30d (default 24h). Not combined with `from`/`to` */
  timeRange?: string | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to` */
  from?: Date | undefined;
  /** End of an explicit window (exclusive), RFC 3339, after `from`, used as sent. `from` is fitted to the newest 30 days before it and to at least one step */
  to?: Date | undefined;
  /** Filter by Data Dock */
  dataDockId?: string | undefined;
  /** Max results (default 10, max 50) */
  limit?: number | undefined;
  /** Sort by: execution_time, peak_memory, bytes_scanned */
  sortBy?: string | undefined;
}

/** The query and header parameters of `retrieveHarborTinyQueryAnalyticsSummary`. */
export interface PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions {
  /** Trailing window: 1h, 6h, 24h, 7d, 30d (default 24h). Not combined with `from`/`to` */
  timeRange?: string | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to` */
  from?: Date | undefined;
  /** End of an explicit window (exclusive), RFC 3339, after `from`, used as sent. `from` is fitted to the newest 30 days before it and to at least one step */
  to?: Date | undefined;
  /** Filter by Data Dock */
  dataDockId?: string | undefined;
}

/** The query and header parameters of `listHarborTinyQueryAnalyticsTrends`. */
export interface PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions {
  /** Trailing window: 1h, 6h, 24h, 7d, 30d (default 24h). Not combined with `from`/`to` */
  timeRange?: string | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to` */
  from?: Date | undefined;
  /** End of an explicit window (exclusive), RFC 3339, after `from`, used as sent. `from` is fitted to the newest 30 days before it and to at least one step */
  to?: Date | undefined;
  /** Filter by Data Dock */
  dataDockId?: string | undefined;
}

/** The query and header parameters of `listHarborTinyQueryHistory`. */
export interface PetiteRequeteListHarborTinyQueryHistoryOptions {
  /** Filter by Data Dock */
  dataDockId?: string | undefined;
  /** Filter: running, completed, failed, cancelled */
  status?: string | undefined;
  /** Filter: SELECT, INSERT, CTAS, DDL */
  statementType?: string | undefined;
  /** Search in SQL text */
  search?: string | undefined;
  /** Scope to one scheduled query's run history (org-wide, not limited to the caller's own runs) */
  scheduledQueryId?: string | undefined;
  /** Column to order by. Absent: newest run first (`created_at` descending). */
  sort?: QueryHistorySort | undefined;
  /** Sort direction; ignored without `sort`. Defaults to asc. */
  dir?: SortDir | undefined;
  /** Page number (default 0) */
  page?: number | undefined;
  /** Items per page (default 50, max 200) */
  perPage?: number | undefined;
}

/** The query and header parameters of `listHarborTinyQueryQueries`. */
export interface PetiteRequeteListHarborTinyQueryQueriesOptions {
  /** Filter by Data Dock */
  dataDockId?: string | undefined;
  /** Filter: private or team */
  visibility?: string | undefined;
  /** Search in title/description */
  search?: string | undefined;
  /** Only my queries */
  mine?: boolean | undefined;
  /** true: only scheduled queries, false: only unscheduled ones */
  scheduled?: boolean | undefined;
  /** true: only queries failing 3+ runs in a row */
  failing?: boolean | undefined;
  /** true: only paused schedules, false: only live ones */
  suspended?: boolean | undefined;
  /** true: only schedules that have never attempted a run */
  neverRun?: boolean | undefined;
  /** Column to order by. Absent defaults to updated_at descending. */
  sort?: SavedQuerySort | undefined;
  /** Sort direction; ignored without `sort`. Defaults to asc. */
  dir?: SortDir | undefined;
  /** Zero-based page index. Absent defaults to the first page. */
  page?: number | undefined;
  /** Page size, clamped to [1, 200]. Absent defaults to 50. */
  limit?: number | undefined;
  /**
   * Keep only the rows carrying at least one of these tags. Repeat the
   * parameter for several (`?tags=a&tags=b`). Absent, or only empty
   * values: no tag filter.
   */
  tags?: string[] | undefined;
}

/** The query and header parameters of `listHarborTinyQueryQueriesTags`. */
export interface PetiteRequeteListHarborTinyQueryQueriesTagsOptions {
  /** The list's view: true for the scheduled queries' tags, false for the unscheduled ones'. Absent: both. */
  scheduled?: boolean | undefined;
}

/** The query and header parameters of `retrieveTinyQueryResult`. */
export interface PetiteRequeteRetrieveTinyQueryResultOptions {
  /** Row offset (default 0) */
  offset?: number | undefined;
  /** Number of rows (default 500) */
  limit?: number | undefined;
}

/** The query and header parameters of `retrieveTinyQueryRun`. */
export interface PetiteRequeteRetrieveTinyQueryRunOptions {
  /**
   * Seconds to wait for the run to finish before answering `running`
   * (0 to 30, default 0).
   */
  waitSeconds?: number | undefined;
}

/** The query and header parameters of `retrieveTinyQuerySchema`. */
export interface PetiteRequeteRetrieveTinyQuerySchemaOptions {
  /**
   * Re-introspect the cluster instead of serving the cached schema.
   *
   * This is what the schema browser's refresh button sends. Absent or
   * `false` is the normal path and answers from cache while it is warm.
   */
  refresh?: boolean | undefined;
}

/**
 * The petite requete operations, reached through the client's `petiteRequete`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class PetiteRequete {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries`. */
  public listHarborTinyQueryAnalyticsSlowQueries(
    harborId: string,
    options?: PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<QueryHistoryEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("time_range", options?.timeRange);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("data_dock_id", options?.dataDockId);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("sort_by", options?.sortBy);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          QueryHistoryEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary`. */
  public retrieveHarborTinyQueryAnalyticsSummary(
    harborId: string,
    options?: PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AnalyticsSummary> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/tiny-query/analytics/summary"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("time_range", options?.timeRange);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("data_dock_id", options?.dataDockId);
    return request.send(
      this.requestCtx,
      AnalyticsSummarySerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends`. */
  public listHarborTinyQueryAnalyticsTrends(
    harborId: string,
    options?: PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AnalyticsTrends> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/tiny-query/analytics/trends"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("time_range", options?.timeRange);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("data_dock_id", options?.dataDockId);
    return request.send(this.requestCtx, AnalyticsTrendsSerializer.parse, requestOptions);
  }

  /**
   * `GET /api/v1/harbors/{harbor_id}/tiny-query/history`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listHarborTinyQueryHistory(
    harborId: string,
    options?: PetiteRequeteListHarborTinyQueryHistoryOptions,
    requestOptions?: RequestOptions
  ): PagePromise<QueryHistoryPage, QueryHistoryEntry> {
    return new PagePromise<QueryHistoryPage, QueryHistoryEntry>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listHarborTinyQueryHistory(
            harborId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listHarborTinyQueryHistory(
    harborId: string,
    options?: PetiteRequeteListHarborTinyQueryHistoryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<QueryHistoryPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/tiny-query/history"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("data_dock_id", options?.dataDockId);
    request.setQueryParam("status", options?.status);
    request.setQueryParam("statement_type", options?.statementType);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("scheduled_query_id", options?.scheduledQueryId);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("per_page", options?.perPage);
    return request.send(
      this.requestCtx,
      QueryHistoryPageSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/tiny-query/limits`. */
  public listHarborTinyQueryLimits(
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<TinyQueryLimitsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/tiny-query/limits"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      TinyQueryLimitsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * `GET /api/v1/harbors/{harbor_id}/tiny-query/queries`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listHarborTinyQueryQueries(
    harborId: string,
    options?: PetiteRequeteListHarborTinyQueryQueriesOptions,
    requestOptions?: RequestOptions
  ): PagePromise<SavedQueriesPage, SavedQuery> {
    return new PagePromise<SavedQueriesPage, SavedQuery>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listHarborTinyQueryQueries(
            harborId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listHarborTinyQueryQueries(
    harborId: string,
    options?: PetiteRequeteListHarborTinyQueryQueriesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<SavedQueriesPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/tiny-query/queries"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("data_dock_id", options?.dataDockId);
    request.setQueryParam("visibility", options?.visibility);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("mine", options?.mine);
    request.setQueryParam("scheduled", options?.scheduled);
    request.setQueryParam("failing", options?.failing);
    request.setQueryParam("suspended", options?.suspended);
    request.setQueryParam("never_run", options?.neverRun);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setExplodedQueryParam("tags", options?.tags);
    return request.send(
      this.requestCtx,
      SavedQueriesPageSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags`. */
  public listHarborTinyQueryQueriesTags(
    harborId: string,
    options?: PetiteRequeteListHarborTinyQueryQueriesTagsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<TagOptions> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/tiny-query/queries/tags"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("scheduled", options?.scheduled);
    return request.send(this.requestCtx, TagOptionsSerializer.parse, requestOptions);
  }

  /**
   * NL → SQL. The schema grounding is fetched with the *caller's* JWT (same
   * trust boundary as the SQL editor and `execute_query_handler`). Unlike the
   * dashboards copilot, the result is not restricted to SELECT — Tiny Query is
   * a general SQL IDE — and it lands in the editor as a draft; running it is
   * still a separate, explicit action. One repair round if the generated SQL
   * fails schema validation (`TinyQueryService::validate_sql`, a
   * non-executing `EXPLAIN (TYPE VALIDATE)`), so a hallucinated table/column
   * name is corrected — or clearly still wrong — before the caller sees it,
   * rather than silently returned.
   */
  public tinyQueryCopilotGenerate(
    sqlCopilotRequest: SqlCopilotRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SqlCopilotResponse> {
    const request = new HyperfluidRequest("POST", "/api/v1/tiny-query/copilot/generate");

    request.setBody(SqlCopilotRequestSerializer.serialize(sqlCopilotRequest));
    return request.send(
      this.requestCtx,
      SqlCopilotResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Run a query and wait for its result
   *
   * The request stays silent for the whole run, so a gateway idle timeout
   * (300 s on Cilium) cuts off a longer one: start those with
   * `POST /api/v1/tiny-query/runs` and poll instead.
   */
  public tinyQueryExecute(
    executeRequest: ExecuteRequest,
    requestOptions?: RequestOptions
  ): APIPromise<QueryResult> {
    const request = new HyperfluidRequest("POST", "/api/v1/tiny-query/execute");

    request.setBody(ExecuteRequestSerializer.serialize(executeRequest));
    return request.send(this.requestCtx, QueryResultSerializer.parse, requestOptions);
  }

  /**
   * A single run's full detail, including its (possibly truncated) output —
   * unlike the list endpoint, which never selects `result_data` to stay light
   * for the interactive History tab. Org-scoped, not restricted to the
   * entry's own `user_id`: a scheduled run executes under the schedule's
   * owner, not necessarily the viewer, and anyone who can see the scheduled
   * query on the Data Engineering list can already see that it ran.
   */
  public retrieveTinyQueryHistory(
    historyId: string,
    requestOptions?: RequestOptions
  ): APIPromise<QueryHistoryEntry> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/tiny-query/history/{history_id}"
    );

    request.setStyledPathParam("history_id", historyId, "simple", false);
    return request.send(
      this.requestCtx,
      QueryHistoryEntrySerializer.parse,
      requestOptions
    );
  }

  /**
   * Cancel a running query by its history id — the `query_id` the caller sent
   * to `/execute`, so it is known while the query runs.
   */
  public cancelTinyQueryHistory(
    historyId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/tiny-query/history/{history_id}/cancel"
    );

    request.setStyledPathParam("history_id", historyId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/tiny-query/queries`. */
  public createTinyQueryQuery(
    createSavedQueryRequest: CreateSavedQueryRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SavedQuery> {
    const request = new HyperfluidRequest("POST", "/api/v1/tiny-query/queries");

    request.setBody(CreateSavedQueryRequestSerializer.serialize(createSavedQueryRequest));
    return request.send(this.requestCtx, SavedQuerySerializer.parse, requestOptions);
  }

  /** `GET /api/v1/tiny-query/queries/{query_id}`. */
  public retrieveTinyQueryQuery(
    queryId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SavedQuery> {
    const request = new HyperfluidRequest("GET", "/api/v1/tiny-query/queries/{query_id}");

    request.setStyledPathParam("query_id", queryId, "simple", false);
    return request.send(this.requestCtx, SavedQuerySerializer.parse, requestOptions);
  }

  /** `PUT /api/v1/tiny-query/queries/{query_id}`. */
  public updateTinyQueryQuery(
    queryId: string,
    updateSavedQueryRequest: UpdateSavedQueryRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SavedQuery> {
    const request = new HyperfluidRequest("PUT", "/api/v1/tiny-query/queries/{query_id}");

    request.setStyledPathParam("query_id", queryId, "simple", false);
    request.setBody(UpdateSavedQueryRequestSerializer.serialize(updateSavedQueryRequest));
    return request.send(this.requestCtx, SavedQuerySerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/tiny-query/queries/{query_id}`. */
  public deleteTinyQueryQuery(
    queryId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/tiny-query/queries/{query_id}"
    );

    request.setStyledPathParam("query_id", queryId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Executes a scheduled query's SQL on demand, under the *caller's* own
   * session (same trust boundary as `execute_query_handler`) — not the
   * schedule owner's identity, so this never depends on the owner having
   * granted background execution. Writes to `query_history` like any run
   * (visible in the run-history detail view, output included) but never
   * updates the schedule's own tracked health.
   */
  public runTinyQueryQuery(
    queryId: string,
    requestOptions?: RequestOptions
  ): APIPromise<QueryResult> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/tiny-query/queries/{query_id}/run"
    );

    request.setStyledPathParam("query_id", queryId, "simple", false);
    return request.send(this.requestCtx, QueryResultSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/tiny-query/results/{query_id}`. */
  public retrieveTinyQueryResult(
    queryId: string,
    options?: PetiteRequeteRetrieveTinyQueryResultOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResultsPage> {
    const request = new HyperfluidRequest("GET", "/api/v1/tiny-query/results/{query_id}");

    request.setStyledPathParam("query_id", queryId, "simple", false);
    request.setQueryParam("offset", options?.offset);
    request.setQueryParam("limit", options?.limit);
    return request.send(this.requestCtx, ResultsPageSerializer.parse, requestOptions);
  }

  /**
   * Start a query run
   *
   * Answers at once with the run's id; poll `GET /api/v1/tiny-query/runs/{query_id}`
   * for its outcome. Takes the same body as `POST /api/v1/tiny-query/execute`.
   */
  public createTinyQueryRun(
    executeRequest: ExecuteRequest,
    requestOptions?: RequestOptions
  ): APIPromise<QueryRun> {
    const request = new HyperfluidRequest("POST", "/api/v1/tiny-query/runs");

    request.setBody(ExecuteRequestSerializer.serialize(executeRequest));
    return request.send(this.requestCtx, QueryRunSerializer.parse, requestOptions);
  }

  /**
   * Poll a query run
   *
   * Waits up to `wait_seconds` for the run to end, then answers where it stands:
   * `running`, `completed` with the first page of rows, or `failed` with the
   * status and message `POST /api/v1/tiny-query/execute` would have returned.
   */
  public retrieveTinyQueryRun(
    queryId: string,
    options?: PetiteRequeteRetrieveTinyQueryRunOptions,
    requestOptions?: RequestOptions
  ): APIPromise<QueryRun> {
    const request = new HyperfluidRequest("GET", "/api/v1/tiny-query/runs/{query_id}");

    request.setStyledPathParam("query_id", queryId, "simple", false);
    request.setQueryParam("wait_seconds", options?.waitSeconds);
    return request.send(this.requestCtx, QueryRunSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/tiny-query/schema/{data_dock_id}`. */
  public retrieveTinyQuerySchema(
    dataDockId: string,
    options?: PetiteRequeteRetrieveTinyQuerySchemaOptions,
    requestOptions?: RequestOptions
  ): APIPromise<TrinoMetadata> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/tiny-query/schema/{data_dock_id}"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setQueryParam("refresh", options?.refresh);
    return request.send(this.requestCtx, TrinoMetadataSerializer.parse, requestOptions);
  }
}
