// this file is @generated

import {
  type AcknowledgeChangelogsRequest,
  AcknowledgeChangelogsRequestSerializer,
} from "../models/acknowledgeChangelogsRequest.js";
import {
  type ListChangelogsResponse,
  ListChangelogsResponseSerializer,
} from "../models/listChangelogsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The changelogs operations, reached through the client's `changelogs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Changelogs {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Published release notes, newest first.
   *
   * Platform-wide, so there is no organization in the path and no membership to
   * check: every authenticated user of the deployment sees the same list.
   * Drafts never appear — the repository selects on `published` server-side.
   */
  public list(requestOptions?: RequestOptions): APIPromise<ListChangelogsResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/changelogs");

    return request.send(
      this.requestCtx,
      ListChangelogsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Marks release notes as read for the calling user.
   *
   * Idempotent. Ids that are not published entries (drafts, deleted rows,
   * invented ids) are ignored rather than rejected, so a stale console cannot
   * make the call fail.
   */
  public createAcknowledgement(
    acknowledgeChangelogsRequest: AcknowledgeChangelogsRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("POST", "/api/v1/changelogs/acknowledgements");

    request.setBody(
      AcknowledgeChangelogsRequestSerializer.serialize(acknowledgeChangelogsRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
