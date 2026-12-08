// this file is @generated

import {
  type SystemOneRequest,
  SystemOneRequestSerializer,
} from "../models/systemOneRequest.js";
import {
  type SystemOneResponse,
  SystemOneResponseSerializer,
} from "../models/systemOneResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The decisions operations, reached through the client's `decisions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Decisions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Ask an organization's own decision `ModelServing` one or more closed
   * questions about a state.
   */
  public decideModelServing(
    organizationId: string,
    name: string,
    systemOneRequest: SystemOneRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SystemOneResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/model-servings/{name}/decisions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(SystemOneRequestSerializer.serialize(systemOneRequest));
    return request.send(
      this.requestCtx,
      SystemOneResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Ask a platform shared decision model (e.g. `decide-s`) one or more closed
   * questions about a state. Metered and, when priced, debited per decision
   * to the calling organization by the gateway (§7).
   */
  public decideSharedModel(
    organizationId: string,
    name: string,
    systemOneRequest: SystemOneRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SystemOneResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/shared-models/{name}/decisions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(SystemOneRequestSerializer.serialize(systemOneRequest));
    return request.send(
      this.requestCtx,
      SystemOneResponseSerializer.parse,
      requestOptions
    );
  }
}
