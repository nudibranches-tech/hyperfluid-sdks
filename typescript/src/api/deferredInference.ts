// this file is @generated

import {
  type LlmAsyncCounts,
  LlmAsyncCountsSerializer,
} from "../models/llmAsyncCounts.js";
import {
  type LlmAsyncRetentionView,
  LlmAsyncRetentionViewSerializer,
} from "../models/llmAsyncRetentionView.js";
import {
  type LlmAsyncUsageView,
  LlmAsyncUsageViewSerializer,
} from "../models/llmAsyncUsageView.js";
import {
  type SetLlmAsyncRetentionBody,
  SetLlmAsyncRetentionBodySerializer,
} from "../models/setLlmAsyncRetentionBody.js";
import { DeferredInferenceAsyncFiles } from "./deferredInferenceAsyncFiles.js";
import { DeferredInferenceAsyncJobs } from "./deferredInferenceAsyncJobs.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The deferred inference operations, reached through the client's `deferredInference`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DeferredInference {
  private _asyncFiles?: DeferredInferenceAsyncFiles;
  private _asyncJobs?: DeferredInferenceAsyncJobs;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The async files operations. */
  public get asyncFiles(): DeferredInferenceAsyncFiles {
    this._asyncFiles ??= new DeferredInferenceAsyncFiles(this.requestCtx);
    return this._asyncFiles;
  }

  /** The async jobs operations. */
  public get asyncJobs(): DeferredInferenceAsyncJobs {
    this._asyncJobs ??= new DeferredInferenceAsyncJobs(this.requestCtx);
    return this._asyncJobs;
  }

  /**
   * How many batches, async requests and files the organization has: the totals of the three
   * lists of the Deferred page.
   */
  public listOrganizationSapienceAsyncCounts(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<LlmAsyncCounts> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/async-counts"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(this.requestCtx, LlmAsyncCountsSerializer.parse, requestOptions);
  }

  /**
   * How long the organization keeps the content of its batches and async requests after they end:
   * the value in force, where it comes from, and the bounds of a new value.
   */
  public retrieveOrganizationSapienceAsyncRetention(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<LlmAsyncRetentionView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/async-retention"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      LlmAsyncRetentionViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * Set how long the organization keeps the content of its batches and async requests after they
   * end. Requires `llm_async_job:set_retention`.
   *
   * Whole hours within the rule's bounds (1 to 720). Applies to jobs that end after the change: a
   * job already ended keeps the date it was given. The change is recorded in the organization's
   * audit log.
   */
  public updateOrganizationSapienceAsyncRetention(
    organizationId: string,
    setLlmAsyncRetentionBody: SetLlmAsyncRetentionBody,
    requestOptions?: RequestOptions
  ): APIPromise<LlmAsyncRetentionView> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/sapience/async-retention"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      SetLlmAsyncRetentionBodySerializer.serialize(setLlmAsyncRetentionBody)
    );
    return request.send(
      this.requestCtx,
      LlmAsyncRetentionViewSerializer.parse,
      requestOptions
    );
  }

  /** Stored bytes and queued items of the organization against the platform's limits. */
  public retrieveOrganizationSapienceAsyncUsage(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<LlmAsyncUsageView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/async-usage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      LlmAsyncUsageViewSerializer.parse,
      requestOptions
    );
  }
}
