// this file is @generated

import type { CatalogModel } from "../models/catalogModel.js";
import {
  type ModelCatalogResponse,
  ModelCatalogResponseSerializer,
} from "../models/modelCatalogResponse.js";
import type { ModelCatalogSort } from "../models/modelCatalogSort.js";
import type { SortDir } from "../models/sortDir.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieve`. */
export interface ModelCatalogRetrieveOptions {
  search?: string | undefined;
  vendor?: string | undefined;
  limit?: number | undefined;
  offset?: number | undefined;
  /**
   * Column to order by. Absent keeps the default, cheapest prompt price
   * first (`prompt_price` ascending).
   */
  sort?: ModelCatalogSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
}

/**
 * The model catalog operations, reached through the client's `modelCatalog`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ModelCatalog {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The models this organization may add, cheapest first unless `sort` asks
   * otherwise.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public retrieve(
    organizationId: string,
    options?: ModelCatalogRetrieveOptions,
    requestOptions?: RequestOptions
  ): PagePromise<ModelCatalogResponse, CatalogModel> {
    return new PagePromise<ModelCatalogResponse, CatalogModel>(
      {
        style: "offset",
        items: (page) => page.models,
        total: (page) => page.total,
        fetch: (offset) =>
          this.#retrieve(organizationId, { ...options, offset: offset }, requestOptions),
      },
      options?.offset
    );
  }

  #retrieve(
    organizationId: string,
    options?: ModelCatalogRetrieveOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ModelCatalogResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/model-catalog"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("vendor", options?.vendor);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    return request.send(
      this.requestCtx,
      ModelCatalogResponseSerializer.parse,
      requestOptions
    );
  }
}
