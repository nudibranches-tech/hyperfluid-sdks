// this file is @generated

import {
  type CliVersionResponse,
  CliVersionResponseSerializer,
} from "../models/cliVersionResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The cli operations, reached through the client's `cli`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Cli {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/cli/version`. */
  public retrieveVersion(
    requestOptions?: RequestOptions
  ): APIPromise<CliVersionResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/cli/version");

    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      CliVersionResponseSerializer.parse,
      requestOptions
    );
  }
}
