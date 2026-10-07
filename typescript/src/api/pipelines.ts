// this file is @generated

import {
  type CreatePipelineRequestV2,
  CreatePipelineRequestV2Serializer,
} from "../models/createPipelineRequestV2.js";
import {
  type CreateRefRequest,
  CreateRefRequestSerializer,
} from "../models/createRefRequest.js";
import {
  type GetRunResponse,
  GetRunResponseSerializer,
} from "../models/getRunResponse.js";
import {
  type ListRunsResponse,
  ListRunsResponseSerializer,
} from "../models/listRunsResponse.js";
import type { LogLevel } from "../models/logLevel.js";
import type { LogStream } from "../models/logStream.js";
import type { MetricsRange } from "../models/metricsRange.js";
import {
  type PipelineDetailResponse,
  PipelineDetailResponseSerializer,
} from "../models/pipelineDetailResponse.js";
import {
  type PipelineResponseData,
  PipelineResponseDataSerializer,
} from "../models/pipelineResponseData.js";
import { type PipelineStats, PipelineStatsSerializer } from "../models/pipelineStats.js";
import type { PipelineStatusFilter } from "../models/pipelineStatusFilter.js";
import { type PipelinesPage, PipelinesPageSerializer } from "../models/pipelinesPage.js";
import {
  type PipelinesStats,
  PipelinesStatsSerializer,
} from "../models/pipelinesStats.js";
import { type Ref, RefSerializer } from "../models/ref.js";
import type { RefStatus } from "../models/refStatus.js";
import {
  type RefreshCredentialsSummary,
  RefreshCredentialsSummarySerializer,
} from "../models/refreshCredentialsSummary.js";
import {
  type ResourceLogsResponse,
  ResourceLogsResponseSerializer,
} from "../models/resourceLogsResponse.js";
import type { SearchMode } from "../models/searchMode.js";
import {
  type TestImapConnectionRequest,
  TestImapConnectionRequestSerializer,
} from "../models/testImapConnectionRequest.js";
import {
  type TestImapConnectionResponse,
  TestImapConnectionResponseSerializer,
} from "../models/testImapConnectionResponse.js";
import {
  type UpdatePipelineConfigRequest,
  UpdatePipelineConfigRequestSerializer,
} from "../models/updatePipelineConfigRequest.js";
import {
  type UpdatePipelineRequest,
  UpdatePipelineRequestSerializer,
} from "../models/updatePipelineRequest.js";
import {
  type UpdateRefRequest,
  UpdateRefRequestSerializer,
} from "../models/updateRefRequest.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface PipelinesListOptions {
  /** Zero-based page index. Absent or omitted defaults to the first page. */
  page?: number | undefined;
  /** Page size, clamped to `[1, 200]`. Absent defaults to 50. */
  limit?: number | undefined;
  /**
   * Case-insensitive substring match on the pipeline name. Absent matches
   * every name.
   */
  search?: string | undefined;
  /** Filter by suspend state. Absent behaves like `all`. */
  status?: PipelineStatusFilter | undefined;
  /**
   * Restrict to one harbor of this organization (exact match). Absent
   * matches every pipeline in the org.
   */
  harborId?: string | undefined;
}

/** The query and header parameters of `getPipelinesStats`. */
export interface PipelinesGetPipelinesStatsOptions {
  /**
   * Restrict the counts and `recent` rows to one harbor of this organization
   * (exact match). Absent covers the whole org.
   */
  harborId?: string | undefined;
}

/** The query and header parameters of `countPipelineRefs`. */
export interface PipelinesCountPipelineRefsOptions {
  status?: RefStatus | undefined;
  key?: string | undefined;
  locked?: boolean | undefined;
  updatedAtBefore?: Date | undefined;
  updatedAtAfter?: Date | undefined;
}

/** The query and header parameters of `listRunLogs`. */
export interface PipelinesListRunLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listRefsList`. */
export interface PipelinesListRefsListOptions {
  pipelineId?: string | undefined;
  pipelineChecksum?: string | undefined;
  status?: RefStatus | undefined;
  key?: string | undefined;
  updatedAtBefore?: Date | undefined;
  updatedAtAfter?: Date | undefined;
  /** Whether to lock the references listed */
  lock?: boolean | undefined;
  lockedBy?: string | undefined;
  limit?: number | undefined;
  offset?: number | undefined;
}

/** The pipelines operations, reached through the client's `pipelines`. */
export class Pipelines {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * `GET /api/v1/organizations/{organization_id}/pipelines`.
   *
   * Await it for the first page, or iterate it with `for await` over every item of every
   * page, fetched on demand.
   */
  public list(
    organizationId: string,
    options?: PipelinesListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<PipelinesPage, PipelineResponseData> {
    return new PagePromise<PipelinesPage, PipelineResponseData>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#list(organizationId, { ...options, page: page }, requestOptions),
      },
      options?.page
    );
  }

  #list(
    organizationId: string,
    options?: PipelinesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PipelinesPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("status", options?.status);
    request.setQueryParam("harbor_id", options?.harborId);
    return request.send(this.requestCtx, PipelinesPageSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/pipelines/stats`. */
  public getPipelinesStats(
    organizationId: string,
    options?: PipelinesGetPipelinesStatsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PipelinesStats> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/stats"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("harbor_id", options?.harborId);
    return request.send(this.requestCtx, PipelinesStatsSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection`. */
  public testImapConnection(
    organizationId: string,
    testImapConnectionRequest: TestImapConnectionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<TestImapConnectionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/pipelines/test-imap-connection"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      TestImapConnectionRequestSerializer.serialize(testImapConnectionRequest)
    );
    return request.send(
      this.requestCtx,
      TestImapConnectionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`. */
  public retrieve(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PipelineDetailResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.send(
      this.requestCtx,
      PipelineDetailResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`. */
  public delete(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`. */
  public update(
    organizationId: string,
    pipelineId: string,
    updatePipelineRequest: UpdatePipelineRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    request.setBody(UpdatePipelineRequestSerializer.serialize(updatePipelineRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Update a SharePoint or GDrive connector's settings - site/library/folder,
   * service-account/tenant credential, destination bucket/prefix, schedule -
   * without recreating the pipeline. See `UpdatePipelineConfigRequest`'s own
   * doc comment for what stays fixed (name, harbor, extraction) and why.
   */
  public updateConfig(
    organizationId: string,
    pipelineId: string,
    updatePipelineConfigRequest: UpdatePipelineConfigRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    request.setBody(
      UpdatePipelineConfigRequestSerializer.serialize(updatePipelineConfigRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Re-resolves S3 credentials for every S3 connection in the pipeline CRD and
   * patches the CRD `spec.pipelineConfig.raw`. Intended to be called after an
   * org has migrated off a legacy DataDock to the shared per-Org RGW (#2228) so
   * scheduled pipeline runs pick up the new credentials without operator
   * recreating the pipeline.
   *
   * Returns:
   * - `200` with the per-connection backing sources on success
   * - `404` if neither the DB row nor the CRD for the pipeline exists
   * - `409` if the pipeline currently has a run in `Running` status — swapping
   *    creds out from under a running task would corrupt the in-flight transfer
   */
  public refreshCredentials(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RefreshCredentialsSummary> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refresh-credentials"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.send(
      this.requestCtx,
      RefreshCredentialsSummarySerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs`. */
  public countPipelineRefs(
    organizationId: string,
    pipelineId: string,
    options?: PipelinesCountPipelineRefsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<string> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    request.setQueryParam("status", options?.status);
    request.setQueryParam("key", options?.key);
    request.setQueryParam("locked", options?.locked);
    request.setQueryParam("updated_at_before", options?.updatedAtBefore);
    request.setQueryParam("updated_at_after", options?.updatedAtAfter);
    return request.sendText(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume`. */
  public resume(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs`. */
  public listRuns(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ListRunsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.send(
      this.requestCtx,
      ListRunsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}`. */
  public retrieveRun(
    organizationId: string,
    pipelineId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GetRunResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(this.requestCtx, GetRunResponseSerializer.parse, requestOptions);
  }

  /**
   * List the logs of one pipeline run, newest first.
   *
   * Scoped to the pod that executed the run, so the `pod` query parameter is
   * accepted (the shared logs parameter set) but **ignored** — the run already
   * pins exactly one pod. `search`, `level`, `container`, `stream` and `limit`
   * all apply. The query window defaults to the run's own span, so no `range`
   * or `start`/`end` is needed to read an old run; supplying both `start` and
   * `end` overrides it.
   */
  public listRunLogs(
    organizationId: string,
    pipelineId: string,
    runId: string,
    options?: PipelinesListRunLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats`. */
  public getPipelineStats(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PipelineStats> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.send(this.requestCtx, PipelineStatsSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend`. */
  public suspend(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger`. */
  public trigger(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/refs/list`. */
  public listRefsList(
    options?: PipelinesListRefsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<Ref[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/refs/list");

    request.setQueryParam("pipeline_id", options?.pipelineId);
    request.setQueryParam("pipeline_checksum", options?.pipelineChecksum);
    request.setQueryParam("status", options?.status);
    request.setQueryParam("key", options?.key);
    request.setQueryParam("updated_at_before", options?.updatedAtBefore);
    request.setQueryParam("updated_at_after", options?.updatedAtAfter);
    request.setQueryParam("lock", options?.lock);
    request.setQueryParam("locked_by", options?.lockedBy);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => RefSerializer.parse(item)),
      requestOptions
    );
  }

  /**
   * Registers refs in bulk, each with the status its entry names (absent means
   * `pending`).
   *
   * Insert-only: a `(pipeline_id, pipeline_checksum, key)` that already exists keeps
   * the status it has and is NOT returned, so the reply is the rows actually created
   * and a `200 []` means every key was already there. This route cannot promote an
   * existing ref.
   *
   * On the external router the batch must name exactly one pipeline and must not be
   * empty — that is the resource the request is authorized against — and a body that
   * breaks either rule answers 422 without reaching the authorization decision.
   */
  public createManyRefs(
    createRefRequest: CreateRefRequest[],
    requestOptions?: RequestOptions
  ): APIPromise<Ref[]> {
    const request = new HyperfluidRequest("POST", "/api/v1/refs/many");

    request.setBody(
      createRefRequest.map((item) => CreateRefRequestSerializer.serialize(item))
    );
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => RefSerializer.parse(item)),
      requestOptions
    );
  }

  /** `PUT /api/v1/refs/{key}`. */
  public updateRef(
    key: string,
    updateRefRequest: UpdateRefRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Ref> {
    const request = new HyperfluidRequest("PUT", "/api/v1/refs/{key}");

    request.setPathParam("key", key);
    request.setBody(UpdateRefRequestSerializer.serialize(updateRefRequest));
    return request.send(this.requestCtx, RefSerializer.parse, requestOptions);
  }

  /** Creates a pipeline CRD using the new V2 API with discriminated union */
  public create(
    createPipelineRequestV2: CreatePipelineRequestV2,
    requestOptions?: RequestOptions
  ): APIPromise<PipelineResponseData> {
    const request = new HyperfluidRequest("POST", "/api/v2/pipelines");

    request.setBody(CreatePipelineRequestV2Serializer.serialize(createPipelineRequestV2));
    return request.send(
      this.requestCtx,
      PipelineResponseDataSerializer.parse,
      requestOptions
    );
  }
}
