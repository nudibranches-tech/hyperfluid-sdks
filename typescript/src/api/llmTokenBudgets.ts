// this file is @generated

import { type Availability, AvailabilitySerializer } from "../models/availability.js";
import { LlmTokenBudgetsBudgets } from "./llmTokenBudgetsBudgets.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveOrganizationSapienceAvailability`. */
export interface LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions {
  /** A shared model, or one of the organization's own servings. */
  model: string;
}

/**
 * The llm token budgets operations, reached through the client's `llmTokenBudgets`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class LlmTokenBudgets {
  private _budgets?: LlmTokenBudgetsBudgets;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The budgets operations. */
  public get budgets(): LlmTokenBudgetsBudgets {
    this._budgets ??= new LlmTokenBudgetsBudgets(this.requestCtx);
    return this._budgets;
  }

  /**
   * Typical load of a model per hour of the week, off-peak windows, own use.
   *
   * The load is in-flight over capacity of the gateway, over 28 days, with no
   * trace of any organization. A model with no bounded capacity answers
   * `state: no_capacity_data` and no chart. A model that is not a shared model
   * or one of the organization's own servings is a 404.
   */
  public retrieveOrganizationSapienceAvailability(
    organizationId: string,
    options: LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions,
    requestOptions?: RequestOptions
  ): APIPromise<Availability> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/availability"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("model", options.model);
    return request.send(this.requestCtx, AvailabilitySerializer.parse, requestOptions);
  }
}
