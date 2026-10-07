// this file is @generated

import {
  type RegistryTokenResponse,
  RegistryTokenResponseSerializer,
} from "../models/registryTokenResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveToken`. */
export interface RegistryRetrieveTokenOptions {
  /** The registry's advertised service name (echoed into the JWT `aud`). */
  service?: string | undefined;
  /**
   * Requested scope. Docker repeats `scope` once per requested repository;
   * the handler collects **all** occurrences (this doc shows one).
   */
  scope?: string | undefined;
  /** Docker requests a refreshable token. v1 mints short-lived tokens only. */
  offlineToken?: boolean | undefined;
}

/** The registry operations, reached through the client's `registry`. */
export class Registry {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /registry/token`. */
  public retrieveToken(
    options?: RegistryRetrieveTokenOptions,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryTokenResponse> {
    const request = new HyperfluidRequest("GET", "/registry/token");

    request.setQueryParam("service", options?.service);
    request.setQueryParam("scope", options?.scope);
    request.setQueryParam("offline_token", options?.offlineToken);
    return request.send(
      this.requestCtx,
      RegistryTokenResponseSerializer.parse,
      requestOptions
    );
  }
}
