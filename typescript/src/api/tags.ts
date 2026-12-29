// this file is @generated

import {
  type OrgTagsResponse,
  OrgTagsResponseSerializer,
} from "../models/orgTagsResponse.js";
import {
  type TagRewriteRequest,
  TagRewriteRequestSerializer,
} from "../models/tagRewriteRequest.js";
import {
  type TagRewriteResponse,
  TagRewriteResponseSerializer,
} from "../models/tagRewriteResponse.js";
import type { TaggedKind } from "../models/taggedKind.js";
import type { TaggedResource } from "../models/taggedResource.js";
import {
  type TaggedResourcesResponse,
  TaggedResourcesResponseSerializer,
} from "../models/taggedResourcesResponse.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface TagsListOptions {
  /** Keep the tags containing this, case-insensitively. */
  q?: string | undefined;
  /** How many tags at most, clamped to `[1, 1000]`. Absent defaults to 200. */
  limit?: number | undefined;
  /**
   * Keep only these kinds. Repeat the parameter for several
   * (`?kind=a&kind=b`). Absent: every kind.
   */
  kind?: TaggedKind[] | undefined;
}

/** The query and header parameters of `listResources`. */
export interface TagsListResourcesOptions {
  /**
   * The `next_cursor` of the previous page, unchanged, with the same tags
   * and kinds. Absent: from the start.
   */
  cursor?: string | undefined;
  /**
   * The most resources to return, clamped to `[1, 100]`. Absent defaults
   * to 50.
   */
  perPage?: number | undefined;
  /**
   * Keep only the rows carrying at least one of these tags. Repeat the
   * parameter for several (`?tags=a&tags=b`). Absent, or only empty
   * values: no tag filter.
   */
  tags?: string[] | undefined;
  /**
   * Keep only these kinds. Repeat the parameter for several
   * (`?kind=a&kind=b`). Absent: every kind.
   */
  kind?: TaggedKind[] | undefined;
}

/**
 * The tags operations, reached through the client's `tags`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Tags {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Every tag of the organization's resources the caller may read, with how
   * many resources of each kind carry it. Rows are those the environment and
   * organization read gates let through, as on the kinds' own list pages; a
   * tag found only on rows outside them is never listed, nor counted.
   */
  public list(
    organizationId: string,
    options?: TagsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<OrgTagsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/tags"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("q", options?.q);
    request.setQueryParam("limit", options?.limit);
    request.setExplodedQueryParam("kind", options?.kind);
    return request.send(this.requestCtx, OrgTagsResponseSerializer.parse, requestOptions);
  }

  /**
   * The resources the caller may read that carry any of `tags`, across kinds.
   * Each one is also checked at its own authorization path, so a deny on one
   * resource hides it here as it does on its own page.
   *
   * A request examines a bounded number of matches. When it reaches the bound
   * before the page is full, it returns what it found so far with a
   * `next_cursor`: a short or an empty page with a `next_cursor` means "keep
   * going", not "nothing matches". Only a `null` `next_cursor` is the end.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listResources(
    organizationId: string,
    options?: TagsListResourcesOptions,
    requestOptions?: RequestOptions
  ): PagePromise<TaggedResourcesResponse, TaggedResource> {
    return new PagePromise<TaggedResourcesResponse, TaggedResource>(
      {
        style: "cursor",
        items: (page) => page.items,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#listResources(
            organizationId,
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #listResources(
    organizationId: string,
    options?: TagsListResourcesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<TaggedResourcesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/tags/resources"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("cursor", options?.cursor);
    request.setQueryParam("per_page", options?.perPage);
    request.setExplodedQueryParam("tags", options?.tags);
    request.setExplodedQueryParam("kind", options?.kind);
    return request.send(
      this.requestCtx,
      TaggedResourcesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Renames, merges or deletes tags on every resource the caller may edit, in
   * one transaction. No permission of its own: the environment and
   * organization edit gates of each kind pick the candidates, then each row is
   * checked at the path its own edit route resolves, so a deny on one resource
   * holds here too. Rows the caller may read but not edit are left as they are
   * and counted in `skipped`; rows they cannot read are neither touched nor
   * counted, so a tag can end up split across environments. Platform secrets
   * are never touched. `dry_run` counts without writing.
   */
  public rewrite(
    organizationId: string,
    tagRewriteRequest: TagRewriteRequest,
    requestOptions?: RequestOptions
  ): APIPromise<TagRewriteResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/tags/rewrite"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(TagRewriteRequestSerializer.serialize(tagRewriteRequest));
    return request.send(
      this.requestCtx,
      TagRewriteResponseSerializer.parse,
      requestOptions
    );
  }
}
