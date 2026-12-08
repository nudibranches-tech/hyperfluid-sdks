// this file is @generated

import {
  type IcebergOptimizeConfig,
  IcebergOptimizeConfigSerializer,
} from "../models/icebergOptimizeConfig.js";
import {
  type IcebergOptimizeRun,
  IcebergOptimizeRunSerializer,
} from "../models/icebergOptimizeRun.js";
import {
  type IcebergOptimizeRunsPage,
  IcebergOptimizeRunsPageSerializer,
} from "../models/icebergOptimizeRunsPage.js";
import {
  type IcebergOptimizeSummary,
  IcebergOptimizeSummarySerializer,
} from "../models/icebergOptimizeSummary.js";
import {
  type UpsertOptimizeConfigRequest,
  UpsertOptimizeConfigRequestSerializer,
} from "../models/upsertOptimizeConfigRequest.js";
import { IcebergOptimizeRuns } from "./icebergOptimizeRuns.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDataContainerOptimizeHistory`. */
export interface IcebergOptimizeListDataContainerOptimizeHistoryOptions {
  /** Zero-based page index (default 0). */
  page?: number | undefined;
  /** Page size, clamped to 1–200 (default 20). */
  limit?: number | undefined;
}

/**
 * The iceberg optimize operations, reached through the client's `icebergOptimize`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergOptimize {
  private _runs?: IcebergOptimizeRuns;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The runs operations. */
  public get runs(): IcebergOptimizeRuns {
    this._runs ??= new IcebergOptimizeRuns(this.requestCtx);
    return this._runs;
  }

  /** `GET /api/v1/data-containers/{data_container_id}/optimize`. */
  public retrieveDataContainerOptimize(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeConfig> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/optimize"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      IcebergOptimizeConfigSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/data-containers/{data_container_id}/optimize`. */
  public updateDataContainerOptimize(
    dataContainerId: string,
    upsertOptimizeConfigRequest: UpsertOptimizeConfigRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeConfig> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/data-containers/{data_container_id}/optimize"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setBody(
      UpsertOptimizeConfigRequestSerializer.serialize(upsertOptimizeConfigRequest)
    );
    return request.send(
      this.requestCtx,
      IcebergOptimizeConfigSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/data-containers/{data_container_id}/optimize`. */
  public deleteDataContainerOptimize(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-containers/{data_container_id}/optimize"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * `GET /api/v1/data-containers/{data_container_id}/optimize/history`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listDataContainerOptimizeHistory(
    dataContainerId: string,
    options?: IcebergOptimizeListDataContainerOptimizeHistoryOptions,
    requestOptions?: RequestOptions
  ): PagePromise<IcebergOptimizeRunsPage, IcebergOptimizeRun> {
    return new PagePromise<IcebergOptimizeRunsPage, IcebergOptimizeRun>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listDataContainerOptimizeHistory(
            dataContainerId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listDataContainerOptimizeHistory(
    dataContainerId: string,
    options?: IcebergOptimizeListDataContainerOptimizeHistoryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeRunsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/optimize/history"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      IcebergOptimizeRunsPageSerializer.parse,
      requestOptions
    );
  }

  /**
   * Rolling outcome of this catalog's maintenance.
   *
   * Read from the runs the console recorded, not from the metrics store: the
   * runner is a batch pod that is gone by the time anyone looks, so what it did
   * is reported to us and kept rather than scraped.
   */
  public retrieveDataContainerOptimizeSummary(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeSummary> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/optimize/summary"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      IcebergOptimizeSummarySerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/data-containers/{data_container_id}/optimize/trigger`. */
  public optimizeTriggerDataContainer(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeRun> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-containers/{data_container_id}/optimize/trigger"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      IcebergOptimizeRunSerializer.parse,
      requestOptions
    );
  }
}
