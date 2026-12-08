// this file is @generated

import { type SelfLimits, SelfLimitsSerializer } from "../models/selfLimits.js";
import {
  type SetSelfLimitsRequest,
  SetSelfLimitsRequestSerializer,
} from "../models/setSelfLimitsRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The llm token budgets budgets limits operations, reached through the client's `llmTokenBudgets.budgets.limits`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class LlmTokenBudgetsBudgetsLimits {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The limits the organization set on itself. */
  public retrieve(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SelfLimits> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/budgets/limits"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(this.requestCtx, SelfLimitsSerializer.parse, requestOptions);
  }

  /**
   * Replace the limits the organization set on itself.
   *
   * The body is the WHOLE list: a row absent from it is lifted, and sending the
   * same list twice changes nothing. A limit can only tighten what the contract
   * gives: above the contract's value for the same target, or zero, it is
   * refused with 422. The platform's own rows are never touched. Requires
   * `organization:update`. `api_key` rows are refused with 422 and never
   * deleted by this write: a key's budget is set on
   * `PUT .../api-keys/{key_id}/rate-limits`.
   */
  public update(
    organizationId: string,
    setSelfLimitsRequest: SetSelfLimitsRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SelfLimits> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/sapience/budgets/limits"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(SetSelfLimitsRequestSerializer.serialize(setSelfLimitsRequest));
    return request.send(this.requestCtx, SelfLimitsSerializer.parse, requestOptions);
  }
}
