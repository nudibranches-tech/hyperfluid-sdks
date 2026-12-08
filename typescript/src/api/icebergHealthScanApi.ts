// this file is @generated

import {
  type IcebergHealthScan,
  IcebergHealthScanSerializer,
} from "../models/icebergHealthScan.js";
import {
  type StartHealthScanResponse,
  StartHealthScanResponseSerializer,
} from "../models/startHealthScanResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg health scan operations, reached through the client's `icebergHealth.scan`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergHealthScanApi {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Measure every table in the catalog, now.
   *
   * Returns as soon as the scan row exists rather than when the walk finishes,
   * because a catalog of a few thousand tables takes minutes and a request that
   * blocks for minutes reads as a hung page. Poll `GET …/health/scan` for
   * progress.
   *
   * The sweep runs with the DATA DOCK's introspection service account, not the
   * caller's token. Who may ask for a sweep is settled by the route guard above;
   * what a sweep may then read is a separate question, and the caller's bearer is
   * the wrong answer to it — it expires in minutes while a sweep is budgeted for
   * twenty, so a sweep of any catalog slow enough to matter would lose its
   * credentials halfway and report the remainder as unmeasurable. It is also the
   * identity the maintenance runner already writes health rows with, so the two
   * now describe one catalog instead of two overlapping subsets of it.
   */
  public create(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<StartHealthScanResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-containers/{data_container_id}/health/scan"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      StartHealthScanResponseSerializer.parse,
      requestOptions
    );
  }

  /** The catalog's most recent sweep, running or finished. */
  public retrieveLatest(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergHealthScan | undefined> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/health/scan/latest"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.sendOptional(
      this.requestCtx,
      IcebergHealthScanSerializer.parse,
      requestOptions
    );
  }
}
