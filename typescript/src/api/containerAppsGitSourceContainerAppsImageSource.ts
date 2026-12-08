// this file is @generated

import {
  type CheckImageSourceResponse,
  CheckImageSourceResponseSerializer,
} from "../models/checkImageSourceResponse.js";
import {
  type DetachImageSourceRequest,
  DetachImageSourceRequestSerializer,
} from "../models/detachImageSourceRequest.js";
import {
  type ImageSourceSyncsPage,
  ImageSourceSyncsPageSerializer,
} from "../models/imageSourceSyncsPage.js";
import type { SourceSyncEvent } from "../models/sourceSyncEvent.js";
import {
  type SyncImageSourceRequest,
  SyncImageSourceRequestSerializer,
} from "../models/syncImageSourceRequest.js";
import {
  type SyncImageSourceResponse,
  SyncImageSourceResponseSerializer,
} from "../models/syncImageSourceResponse.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listSyncs`. */
export interface ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions {
  /** Page size, 1 to 100 (default 10). */
  limit?: number | undefined;
  /** `next_cursor` of the previous page. */
  cursor?: string | undefined;
}

/**
 * The container apps git source container apps image source operations, reached through the client's `containerAppsGitSource.containerApps.imageSource`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ContainerAppsGitSourceContainerAppsImageSource {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check`. */
  public check(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CheckImageSourceResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.send(
      this.requestCtx,
      CheckImageSourceResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach`. */
  public detach(
    organizationId: string,
    appId: string,
    detachImageSourceRequest: DetachImageSourceRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setBody(
      DetachImageSourceRequestSerializer.serialize(detachImageSourceRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync`. */
  public sync(
    organizationId: string,
    appId: string,
    syncImageSourceRequest: SyncImageSourceRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SyncImageSourceResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setBody(SyncImageSourceRequestSerializer.serialize(syncImageSourceRequest));
    return request.send(
      this.requestCtx,
      SyncImageSourceResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listSyncs(
    organizationId: string,
    appId: string,
    options?: ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<ImageSourceSyncsPage, SourceSyncEvent> {
    return new PagePromise<ImageSourceSyncsPage, SourceSyncEvent>(
      {
        style: "cursor",
        items: (page) => page.items,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#listSyncs(
            organizationId,
            appId,
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #listSyncs(
    organizationId: string,
    appId: string,
    options?: ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ImageSourceSyncsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("cursor", options?.cursor);
    return request.send(
      this.requestCtx,
      ImageSourceSyncsPageSerializer.parse,
      requestOptions
    );
  }
}
