// this file is @generated

import {
  type AcknowledgeDirectAccessChangeBody,
  AcknowledgeDirectAccessChangeBodySerializer,
} from "../models/acknowledgeDirectAccessChangeBody.js";
import {
  type DirectAccessChangePage,
  DirectAccessChangePageSerializer,
} from "../models/directAccessChangePage.js";
import {
  type DirectAccessChangeResponse,
  DirectAccessChangeResponseSerializer,
} from "../models/directAccessChangeResponse.js";
import type { DirectAccessChangeSort } from "../models/directAccessChangeSort.js";
import type { SortDir } from "../models/sortDir.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface AccessRequestsAccessDirectChangesListOptions {
  /** Only the acknowledged (`true`) or only the unacknowledged (`false`). */
  acknowledged?: boolean | undefined;
  /** The `next_cursor` of the previous page. */
  cursor?: string | undefined;
  /** Changes per page: 50 by default, 200 at most. */
  limit?: number | undefined;
  /**
   * Column to order the changes by. Absent keeps the default, newest
   * first.
   */
  sort?: DirectAccessChangeSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
}

/**
 * The access requests access direct changes operations, reached through the client's `accessRequests.access.directChanges`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AccessRequestsAccessDirectChanges {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The changes of access made outside a request, newest first.
   *
   * Every grant, removal, role binding, group member, role edit, invitation role,
   * lifted deny, attribute write and guardrail removal an organization
   * member or service account made without a request, with the approval rule it
   * stepped around when it handed out access a rule asks two approvers for. What
   * the member wrote (`reason`, the acknowledgement note) is under
   * `untrusted_text`. Addresses are never returned. `sort` and `dir` order
   * the changes otherwise; `cursor` is an offset, so a new order starts again
   * from the first page.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    organizationId: string,
    options?: AccessRequestsAccessDirectChangesListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<DirectAccessChangePage, DirectAccessChangeResponse> {
    return new PagePromise<DirectAccessChangePage, DirectAccessChangeResponse>(
      {
        style: "cursor",
        items: (page) => page.changes,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#list(
            organizationId,
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #list(
    organizationId: string,
    options?: AccessRequestsAccessDirectChangesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DirectAccessChangePage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/access/direct-changes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("acknowledged", options?.acknowledged);
    request.setQueryParam("cursor", options?.cursor);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    return request.send(
      this.requestCtx,
      DirectAccessChangePageSerializer.parse,
      requestOptions
    );
  }

  /**
   * Acknowledges a change of access made outside a request.
   *
   * For a member who holds `grant:read` and `organization:update`. The note says
   * why the change stands; the member's name and the time are kept with it and
   * the acknowledgement is audited. The member who made the change cannot
   * acknowledge it (403 `SELF_ACKNOWLEDGE_REFUSED`), and a change acknowledged
   * already answers 409 `REQUEST_STATE_CHANGED`.
   */
  public acknowledge(
    organizationId: string,
    changeId: string,
    acknowledgeDirectAccessChangeBody: AcknowledgeDirectAccessChangeBody,
    requestOptions?: RequestOptions
  ): APIPromise<DirectAccessChangeResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/access/direct-changes/{change_id}/acknowledge"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(
      AcknowledgeDirectAccessChangeBodySerializer.serialize(
        acknowledgeDirectAccessChangeBody
      )
    );
    return request.send(
      this.requestCtx,
      DirectAccessChangeResponseSerializer.parse,
      requestOptions
    );
  }
}
