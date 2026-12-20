// this file is @generated

import type { LlmAsyncJobKind } from "../models/llmAsyncJobKind.js";
import {
  type LlmAsyncJobList,
  LlmAsyncJobListSerializer,
} from "../models/llmAsyncJobList.js";
import type { LlmAsyncJobState } from "../models/llmAsyncJobState.js";
import {
  type LlmAsyncJobView,
  LlmAsyncJobViewSerializer,
} from "../models/llmAsyncJobView.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface DeferredInferenceAsyncJobsListOptions {
  /** Only jobs in this state. */
  state?: LlmAsyncJobState | undefined;
  /** Only batches, or only async requests. */
  kind?: LlmAsyncJobKind | undefined;
  /** `id` of the last job of the previous page. */
  after?: string | undefined;
  /** Page size, 1 to 100, default 20. */
  limit?: number | undefined;
}

/**
 * The deferred inference async jobs operations, reached through the client's `deferredInference.asyncJobs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DeferredInferenceAsyncJobs {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Batches and async requests of the organization, newest first.
   *
   * Metadata only. `kind` separates batches from async requests; `state` narrows to one state.
   * Pass the last `id` as `after` for the next page.
   */
  public list(
    organizationId: string,
    options?: DeferredInferenceAsyncJobsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<LlmAsyncJobList> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/async-jobs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("state", options?.state);
    request.setQueryParam("kind", options?.kind);
    request.setQueryParam("after", options?.after);
    request.setQueryParam("limit", options?.limit);
    return request.send(this.requestCtx, LlmAsyncJobListSerializer.parse, requestOptions);
  }

  /**
   * One batch or async request: progress counters, tokens, errors of a rejected batch and the
   * ids of its files.
   */
  public retrieve(
    organizationId: string,
    jobId: string,
    requestOptions?: RequestOptions
  ): APIPromise<LlmAsyncJobView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("job_id", jobId, "simple", false);
    return request.send(this.requestCtx, LlmAsyncJobViewSerializer.parse, requestOptions);
  }

  /**
   * Ask a batch or an async request to stop. Requires `llm_async_job:cancel`.
   *
   * Items not started are cancelled; items already running finish and are kept. Asking again, or
   * asking for a job that already stopped, answers the job as it is.
   */
  public cancel(
    organizationId: string,
    jobId: string,
    requestOptions?: RequestOptions
  ): APIPromise<LlmAsyncJobView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}/cancel"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("job_id", jobId, "simple", false);
    return request.send(this.requestCtx, LlmAsyncJobViewSerializer.parse, requestOptions);
  }
}
