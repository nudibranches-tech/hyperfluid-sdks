// this file is @generated

import { type DraftEvent, DraftEventSerializer } from "../models/draftEvent.js";
import {
  type DraftQuestionRequest,
  DraftQuestionRequestSerializer,
} from "../models/draftQuestionRequest.js";
import { type DraftReply, DraftReplySerializer } from "../models/draftReply.js";
import { type DraftRequest, DraftRequestSerializer } from "../models/draftRequest.js";
import { type FileSummary, FileSummarySerializer } from "../models/fileSummary.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import { type Stream, MultipartBody, type Upload } from "../streaming.js";

/** Multipart form fields. */
export interface YggdrasilAssistCreateFileBody {
  /** A CSV file or an `.xlsx` workbook, at most 5 MiB. */
  file: Upload;
}

/**
 * The yggdrasil assist operations, reached through the client's `yggdrasil.assist`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilAssist {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The Builder answers a question asked while a person talks their need through, before any product
   * exists: from the need and the draft so far, in a few plain sentences. Nothing is drafted or kept.
   */
  public createAnswer(
    organizationId: string,
    harborId: string,
    draftQuestionRequest: DraftQuestionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DraftReply> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/answers"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(DraftQuestionRequestSerializer.serialize(draftQuestionRequest));
    return request.send(this.requestCtx, DraftReplySerializer.parse, requestOptions);
  }

  /**
   * The Assistant drafts a Spec as it writes it: `capability` and `item` events, then `done` with
   * the assembled draft, or `error`. The stream may be dropped by the browser at any time.
   */
  public createDraft(
    organizationId: string,
    harborId: string,
    draftRequest: DraftRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Stream<DraftEvent>> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/drafts"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(DraftRequestSerializer.serialize(draftRequest));
    return request.sendJsonStream(
      this.requestCtx,
      DraftEventSerializer.parse,
      requestOptions
    );
  }

  /**
   * Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told about
   * it: its columns with the kind of value each holds, its row count and its first rows. The file
   * is not kept; send the summary back as the `file` of a draft request.
   */
  public createFile(
    organizationId: string,
    harborId: string,
    body: YggdrasilAssistCreateFileBody,
    requestOptions?: RequestOptions
  ): APIPromise<FileSummary> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/files"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);

    const form = new MultipartBody();
    form.file("file", body.file);
    request.setMultipartBody(form);

    return request.send(this.requestCtx, FileSummarySerializer.parse, requestOptions);
  }
}
