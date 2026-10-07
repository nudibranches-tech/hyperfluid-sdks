// this file is @generated

import {
  type IcebergHealthReport,
  IcebergHealthReportSerializer,
} from "../models/icebergHealthReport.js";
import {
  type IcebergHealthScan,
  IcebergHealthScanSerializer,
} from "../models/icebergHealthScan.js";
import {
  type IcebergTableHealth,
  IcebergTableHealthSerializer,
} from "../models/icebergTableHealth.js";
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

/** The iceberg health operations, reached through the client's `icebergHealth`. */
export class IcebergHealth {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Every measured table in the catalog, graded, worst first.
   *
   * Returns an empty report rather than a 404 for a catalog nobody has scanned:
   * "no table has been measured yet" is a state the UI has a screen for, and it
   * is the state every catalog starts in.
   */
  public checkHealth(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergHealthReport> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/health"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      IcebergHealthReportSerializer.parse,
      requestOptions
    );
  }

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
  public healthScanDataContainer(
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
  public retrieveDataContainerHealthScanLatest(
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

  /**
   * One table's layout and grade, for its detail page.
   *
   * `null` for a table nobody has measured — which is a different answer from
   * "this table is fine", and the page says so.
   */
  public retrieveDataContainerHealthTable(
    dataContainerId: string,
    schemaName: string,
    tableName: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergTableHealth | undefined> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/health/tables/{schema_name}/{table_name}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setPathParam("schema_name", schemaName);
    request.setPathParam("table_name", tableName);
    return request.sendOptional(
      this.requestCtx,
      IcebergTableHealthSerializer.parse,
      requestOptions
    );
  }
}
