// this file is @generated

import {
  type CreditBudgetsResponse,
  CreditBudgetsResponseSerializer,
} from "../models/creditBudgetsResponse.js";
import {
  type SetKeyBudgetBody,
  SetKeyBudgetBodySerializer,
} from "../models/setKeyBudgetBody.js";
import { type SpendBudget, SpendBudgetSerializer } from "../models/spendBudget.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The llm credits budgets operations, reached through the client's `llmCredits.budgets`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class LlmCreditsBudgets {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Every ceiling in force for this organization: its own, and its keys'. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CreditBudgetsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/credits/budgets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      CreditBudgetsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Set a ceiling on one API key.
   *
   * Refused when it exceeds the organization's own ceiling for the same window:
   * a key that could out-spend its organization would make the platform's
   * ceiling a suggestion. A ceiling the platform set on the key is not the
   * organization's to change: a higher one goes through an access request.
   */
  public update(
    organizationId: string,
    setKeyBudgetBody: SetKeyBudgetBody,
    requestOptions?: RequestOptions
  ): APIPromise<SpendBudget> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/sapience/credits/budgets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(SetKeyBudgetBodySerializer.serialize(setKeyBudgetBody));
    return request.send(this.requestCtx, SpendBudgetSerializer.parse, requestOptions);
  }

  /**
   * Remove a ceiling.
   *
   * Only the organization's own rows: a platform-set ceiling bounds our
   * exposure and is not the tenant's to delete.
   */
  public delete(
    organizationId: string,
    budgetId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/sapience/credits/budgets/{budget_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("budget_id", budgetId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
