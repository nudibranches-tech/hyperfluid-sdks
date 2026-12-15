// this file is @generated

import {
  type AccessInventoryPage,
  AccessInventoryPageSerializer,
} from "../models/accessInventoryPage.js";
import type { AccessInventorySort } from "../models/accessInventorySort.js";
import { type AccessLine, AccessLineSerializer } from "../models/accessLine.js";
import type { InventoryFilter } from "../models/inventoryFilter.js";
import type { SortDir } from "../models/sortDir.js";
import { decodeList, decodePath } from "../decode.js";
import { AccessRequestsAccessDirectChanges } from "./accessRequestsAccessDirectChanges.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listInventory`. */
export interface AccessRequestsAccessListInventoryOptions {
  /** Keep the lines that answer one question. */
  filter?: InventoryFilter | undefined;
  /** Only the access that reaches this environment. */
  harborId?: string | undefined;
  /**
   * `user` or `service_account`; with `principal_id`, only that principal's
   * access.
   */
  principalType?: string | undefined;
  principalId?: string | undefined;
  /** The `next_cursor` of the previous page. */
  cursor?: string | undefined;
  /** Lines per page: 50 by default, 200 at most. */
  limit?: number | undefined;
  /**
   * Column to order the lines by, over every page. Absent keeps the
   * default, by principal.
   */
  sort?: AccessInventorySort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
}

/**
 * The access requests access operations, reached through the client's `accessRequests.access`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AccessRequestsAccess {
  private _directChanges?: AccessRequestsAccessDirectChanges;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The direct changes operations. */
  public get directChanges(): AccessRequestsAccessDirectChanges {
    this._directChanges ??= new AccessRequestsAccessDirectChanges(this.requestCtx);
    return this._directChanges;
  }

  /**
   * The access of the whole organization, by person, with who wrote it.
   *
   * For a holder of `grant:read`: one line per source of access of each member
   * and service account (the lines of `me/access`, for everyone), sorted by
   * principal (or by `sort` and `dir`) and paged by `cursor`, an offset: a new
   * order starts again from the first page. `filter` keeps the lines that
   * answer one question; `harbor_id` keeps the access that reaches an environment;
   * `principal_type` and `principal_id` keep one principal. `counts` says how
   * many lines answer each question over the lines the environment and principal
   * keep, so a screen can show its tiles without asking five times. A deny is not
   * access and is not listed. Addresses are never returned.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listInventory(
    organizationId: string,
    options?: AccessRequestsAccessListInventoryOptions,
    requestOptions?: RequestOptions
  ): PagePromise<AccessInventoryPage, AccessLine> {
    return new PagePromise<AccessInventoryPage, AccessLine>(
      {
        style: "cursor",
        items: (page) => page.lines,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#listInventory(
            organizationId,
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #listInventory(
    organizationId: string,
    options?: AccessRequestsAccessListInventoryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AccessInventoryPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/access/inventory"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("filter", options?.filter);
    request.setQueryParam("harbor_id", options?.harborId);
    request.setQueryParam("principal_type", options?.principalType);
    request.setQueryParam("principal_id", options?.principalId);
    request.setQueryParam("cursor", options?.cursor);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    return request.send(
      this.requestCtx,
      AccessInventoryPageSerializer.parse,
      requestOptions
    );
  }

  /**
   * Every source of your own access, with who wrote it.
   *
   * One line per source: an organization role, a role bound on a scope, a
   * permission granted to you, and what you hold through a group. Each line
   * names the request that wrote it (and, where the organization allows, who
   * decided it), or the member or service account that wrote it without a
   * request, with the approval rule that write stepped around. `can_relinquish`
   * and `can_renew` are true only on access a request wrote. A deny is not
   * access and is not listed. Addresses are never returned.
   */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AccessLine[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/me/access"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AccessLineSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
