// this file is @generated

import {
  type CountRefRequest,
  CountRefRequestSerializer,
} from "../models/countRefRequest.js";
import {
  type CreatePipelineRequestV2,
  CreatePipelineRequestV2Serializer,
} from "../models/createPipelineRequestV2.js";
import {
  type CreateRefRequest,
  CreateRefRequestSerializer,
} from "../models/createRefRequest.js";
import {
  type PipelineDetailResponse,
  PipelineDetailResponseSerializer,
} from "../models/pipelineDetailResponse.js";
import {
  type PipelineEditableConfig,
  PipelineEditableConfigSerializer,
} from "../models/pipelineEditableConfig.js";
import {
  type PipelineResponseData,
  PipelineResponseDataSerializer,
} from "../models/pipelineResponseData.js";
import type { PipelineSort } from "../models/pipelineSort.js";
import type { PipelineStatusFilter } from "../models/pipelineStatusFilter.js";
import { type PipelinesPage, PipelinesPageSerializer } from "../models/pipelinesPage.js";
import { type Ref, RefSerializer } from "../models/ref.js";
import type { RefStatus } from "../models/refStatus.js";
import {
  type RefreshCredentialsSummary,
  RefreshCredentialsSummarySerializer,
} from "../models/refreshCredentialsSummary.js";
import {
  type SetPipelineEgressRequest,
  SetPipelineEgressRequestSerializer,
} from "../models/setPipelineEgressRequest.js";
import {
  type SetPipelineOffPeakRequest,
  SetPipelineOffPeakRequestSerializer,
} from "../models/setPipelineOffPeakRequest.js";
import type { SortDir } from "../models/sortDir.js";
import {
  type TestImapConnectionRequest,
  TestImapConnectionRequestSerializer,
} from "../models/testImapConnectionRequest.js";
import {
  type TestImapConnectionResponse,
  TestImapConnectionResponseSerializer,
} from "../models/testImapConnectionResponse.js";
import {
  type TestS3ConnectionRequest,
  TestS3ConnectionRequestSerializer,
} from "../models/testS3ConnectionRequest.js";
import {
  type TestS3ConnectionResponse,
  TestS3ConnectionResponseSerializer,
} from "../models/testS3ConnectionResponse.js";
import type { TriggerAt } from "../models/triggerAt.js";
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
import { decodeList, decodePath } from "../decode.js";
import { PipelinesRuns } from "./pipelinesRuns.js";
import { PipelinesStatsApi } from "./pipelinesStatsApi.js";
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
  /**
   * Exact, case-sensitive match on the pipeline name. Pipelines of two
   * harbors may share a name: add `harbor_id` to name one of them. Absent
   * matches every name.
   */
  name?: string | undefined;
  /** Filter by suspend state. Absent behaves like `all`. */
  status?: PipelineStatusFilter | undefined;
  /**
   * Restrict to one harbor of this organization (exact match). Absent
   * matches every pipeline in the org. The request is authorized against
   * this harbor when it is given and against the whole organization when it
   * is not, so a grant scoped to one harbor admits only a request that names
   * that harbor.
   */
  harborId?: string | undefined;
  /**
   * Column to order by. Absent keeps the default, newest pipeline first
   * (`created_at` descending).
   */
  sort?: PipelineSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
}

/** The query and header parameters of `countPipelineRefs`. */
export interface PipelinesCountPipelineRefsOptions {
  status?: RefStatus | undefined;
  key?: string | undefined;
  locked?: boolean | undefined;
  updatedAtBefore?: Date | undefined;
  updatedAtAfter?: Date | undefined;
}

/** The query and header parameters of `trigger`. */
export interface PipelinesTriggerOptions {
  /**
   * `now` (the default) starts the run at once; `offpeak` starts it at the
   * beginning of the next off-peak window, or at once when a window is open
   * or the platform has no off-peak calendar in force.
   */
  at?: TriggerAt | undefined;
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

/**
 * The pipelines operations, reached through the client's `pipelines`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Pipelines {
  private _runs?: PipelinesRuns;
  private _stats?: PipelinesStatsApi;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The runs operations. */
  public get runs(): PipelinesRuns {
    this._runs ??= new PipelinesRuns(this.requestCtx);
    return this._runs;
  }

  /** The stats operations. */
  public get stats(): PipelinesStatsApi {
    this._stats ??= new PipelinesStatsApi(this.requestCtx);
    return this._stats;
  }

  /**
   * `GET /api/v1/organizations/{organization_id}/pipelines`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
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
    request.setQueryParam("name", options?.name);
    request.setQueryParam("status", options?.status);
    request.setQueryParam("harbor_id", options?.harborId);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    return request.send(this.requestCtx, PipelinesPageSerializer.parse, requestOptions);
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

  /** `POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection`. */
  public testS3Connection(
    organizationId: string,
    testS3ConnectionRequest: TestS3ConnectionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<TestS3ConnectionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/pipelines/test-s3-connection"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(TestS3ConnectionRequestSerializer.serialize(testS3ConnectionRequest));
    return request.send(
      this.requestCtx,
      TestS3ConnectionResponseSerializer.parse,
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
   * The settings of a pipeline as its edit form reads them, rebuilt from its
   * stored definition. A key stored inline is never returned: its field is
   * listed in `literal_credentials`, and an edit leaving it blank keeps it.
   */
  public retrieveConfig(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PipelineEditableConfig> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.send(
      this.requestCtx,
      PipelineEditableConfigSerializer.parse,
      requestOptions
    );
  }

  /**
   * Update a pipeline's settings without recreating it: every setting it was
   * created with, or only its schedule. See `UpdatePipelineConfigRequest`'s own
   * doc comment for what stays fixed (name, environment, schedule kind).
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

  /** Replace the egress lists attached to a pipeline, of any type. Allowed while a run is in progress. */
  public updateEgress(
    organizationId: string,
    pipelineId: string,
    setPipelineEgressRequest: SetPipelineEgressRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/egress"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    request.setBody(
      SetPipelineEgressRequestSerializer.serialize(setPipelineEgressRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Restrict a pipeline to the platform's off-peak windows, or lift the
   * restriction.
   *
   * A separate route rather than a field of the pipeline PATCH: that body is
   * applied as stated, so an omitted field there means "automatic", and a
   * client that only suspends a pipeline must not clear this setting.
   */
  public updateOffPeak(
    organizationId: string,
    pipelineId: string,
    setPipelineOffPeakRequest: SetPipelineOffPeakRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/off-peak"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    request.setBody(
      SetPipelineOffPeakRequestSerializer.serialize(setPipelineOffPeakRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Refresh the S3 credentials of every S3 connection of a pipeline. `409` while
   * the pipeline has a run in progress.
   *
   * Call it when the storage credentials of the organization changed, so that the scheduled runs use
   * the new ones.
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
    options?: PipelinesTriggerOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    request.setQueryParam("at", options?.at);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/refs/count`. */
  public countRefs(
    countRefRequest: CountRefRequest,
    requestOptions?: RequestOptions
  ): APIPromise<string> {
    const request = new HyperfluidRequest("POST", "/api/v1/refs/count");

    request.setBody(CountRefRequestSerializer.serialize(countRefRequest));
    return request.sendText(this.requestCtx, requestOptions);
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RefSerializer.parse(item, decodePath(p, i))
        ),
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RefSerializer.parse(item, decodePath(p, i))
        ),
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

  /** Create a pipeline. The configuration is a union discriminated by pipeline type. */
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
