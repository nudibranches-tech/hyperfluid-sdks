// this file is @generated

import {
  type LlmAsyncFileList,
  LlmAsyncFileListSerializer,
} from "../models/llmAsyncFileList.js";
import type { LlmAsyncFilePurpose } from "../models/llmAsyncFilePurpose.js";
import {
  type LlmAsyncFileView,
  LlmAsyncFileViewSerializer,
} from "../models/llmAsyncFileView.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface DeferredInferenceAsyncFilesListOptions {
  purpose?: LlmAsyncFilePurpose | undefined;
  /** `id` of the last file of the previous page. */
  after?: string | undefined;
  /** Page size, 1 to 100, default 20. */
  limit?: number | undefined;
}

/**
 * The deferred inference async files operations, reached through the client's `deferredInference.asyncFiles`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DeferredInferenceAsyncFiles {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Files of the organization: batch inputs, and the outputs and error files of finished batches. */
  public list(
    organizationId: string,
    options?: DeferredInferenceAsyncFilesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<LlmAsyncFileList> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/async-files"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("purpose", options?.purpose);
    request.setQueryParam("after", options?.after);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      LlmAsyncFileListSerializer.parse,
      requestOptions
    );
  }

  /** One file's metadata. Its content is downloaded through the public `/v1/files` API. */
  public retrieve(
    organizationId: string,
    fileId: string,
    requestOptions?: RequestOptions
  ): APIPromise<LlmAsyncFileView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/async-files/{file_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("file_id", fileId, "simple", false);
    return request.send(
      this.requestCtx,
      LlmAsyncFileViewSerializer.parse,
      requestOptions
    );
  }
}
