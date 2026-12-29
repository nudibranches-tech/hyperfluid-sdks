// this file is @generated

import {
  type IcebergHealthReport,
  IcebergHealthReportSerializer,
} from "../models/icebergHealthReport.js";
import {
  type IcebergTableHealth,
  IcebergTableHealthSerializer,
} from "../models/icebergTableHealth.js";
import { IcebergHealthScanApi } from "./icebergHealthScanApi.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg health operations, reached through the client's `icebergHealth`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergHealth {
  private _scan?: IcebergHealthScanApi;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The scan operations. */
  public get scan(): IcebergHealthScanApi {
    this._scan ??= new IcebergHealthScanApi(this.requestCtx);
    return this._scan;
  }

  /**
   * Every measured table in the catalog, graded, worst first.
   *
   * A catalog that was never scanned returns an empty report, not a 404.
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
   * One table's layout and grade, for its detail page.
   *
   * `null` for a table that has not been measured yet.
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
