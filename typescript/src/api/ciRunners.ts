// this file is @generated

import {
  type RunnerFlavorCatalogResponse,
  RunnerFlavorCatalogResponseSerializer,
} from "../models/runnerFlavorCatalogResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The ci runners operations, reached through the client's `ciRunners`. */
export class CiRunners {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/ci/runner-flavors`. */
  public listRunnerFlavors(
    requestOptions?: RequestOptions
  ): APIPromise<RunnerFlavorCatalogResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/ci/runner-flavors");

    return request.send(
      this.requestCtx,
      RunnerFlavorCatalogResponseSerializer.parse,
      requestOptions
    );
  }
}
