// this file is @generated

import {
  type BudgetsOverview,
  BudgetsOverviewSerializer,
} from "../models/budgetsOverview.js";
import { type SlotHistory, SlotHistorySerializer } from "../models/slotHistory.js";
import { LlmTokenBudgetsBudgetsLimits } from "./llmTokenBudgetsBudgetsLimits.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listSlots`. */
export interface LlmTokenBudgetsBudgetsListSlotsOptions {
  /** Start of the window, RFC 3339 (inclusive). */
  from: Date;
  /**
   * End of the window, RFC 3339 (exclusive), after `from` and at most 31
   * days later.
   */
  to: Date;
  /**
   * Only this scope (`api_key`, `environment_model`, `environment`,
   * `model`, `organization`).
   */
  scope?: string | undefined;
}

/**
 * The llm token budgets budgets operations, reached through the client's `llmTokenBudgets.budgets`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class LlmTokenBudgetsBudgets {
  private _limits?: LlmTokenBudgetsBudgetsLimits;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The limits operations. */
  public get limits(): LlmTokenBudgetsBudgetsLimits {
    this._limits ??= new LlmTokenBudgetsBudgetsLimits(this.requestCtx);
    return this._limits;
  }

  /**
   * Limits, live counters, class per model and off-peak state.
   *
   * One entry per budget that carries a limit (the plan's contract numbers, the
   * platform's caps, the organization's own), plus the organization's headline
   * slot and month. `limit_source` says who set the effective limit.
   */
  public retrieve(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BudgetsOverview> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/budgets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(this.requestCtx, BudgetsOverviewSerializer.parse, requestOptions);
  }

  /**
   * Counted and consumed tokens per 2h slot, for the heatmap.
   *
   * Oldest first, at most 31 days per read and 20 000 rows (`truncated` says
   * when the answer was cut; narrow it with `scope`).
   */
  public listSlots(
    organizationId: string,
    options: LlmTokenBudgetsBudgetsListSlotsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<SlotHistory> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/budgets/slots"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("from", options.from);
    request.setQueryParam("to", options.to);
    request.setQueryParam("scope", options?.scope);
    return request.send(this.requestCtx, SlotHistorySerializer.parse, requestOptions);
  }
}
