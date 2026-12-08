// this file is @generated

import {
  type GetConsoleConfigResponse,
  GetConsoleConfigResponseSerializer,
} from "../models/getConsoleConfigResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The console config operations, reached through the client's `consoleConfig`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ConsoleConfig {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/config`. */
  public retrieveConfig(
    requestOptions?: RequestOptions
  ): APIPromise<GetConsoleConfigResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/config");

    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      GetConsoleConfigResponseSerializer.parse,
      requestOptions
    );
  }
}
