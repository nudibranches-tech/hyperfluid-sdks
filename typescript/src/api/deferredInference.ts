// this file is @generated

import {
  type LlmAsyncUsageView,
  LlmAsyncUsageViewSerializer,
} from "../models/llmAsyncUsageView.js";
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
