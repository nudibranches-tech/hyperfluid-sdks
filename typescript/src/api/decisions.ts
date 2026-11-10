// this file is @generated

import {
  type DecisionRequest,
  DecisionRequestSerializer,
} from "../models/decisionRequest.js";
import {
  type DecisionResponse,
  DecisionResponseSerializer,
} from "../models/decisionResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The decisions operations, reached through the client's `decisions`. */
export class Decisions {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Ask an organization's own decision `ModelServing` one or more closed
   * questions about a state.
   */
  public decideModelServing(
    organizationId: string,
    name: string,
    decisionRequest: DecisionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DecisionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/model-servings/{name}/decisions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(DecisionRequestSerializer.serialize(decisionRequest));
    return request.send(
      this.requestCtx,
      DecisionResponseSerializer.parse,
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
    decisionRequest: DecisionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DecisionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/shared-models/{name}/decisions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(DecisionRequestSerializer.serialize(decisionRequest));
    return request.send(
      this.requestCtx,
      DecisionResponseSerializer.parse,
      requestOptions
    );
  }
}
