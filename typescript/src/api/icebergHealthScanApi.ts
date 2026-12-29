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
   * Returns as soon as the scan is recorded: a catalog of a few thousand tables takes
   * minutes. Poll `GET …/health/scan` for progress.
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
