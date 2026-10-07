// this file is @generated

import { type CreditBalance, CreditBalanceSerializer } from "../models/creditBalance.js";
import {
  type CreditBudgetsResponse,
  CreditBudgetsResponseSerializer,
} from "../models/creditBudgetsResponse.js";
import type { CreditLedgerLine } from "../models/creditLedgerLine.js";
import {
  type CreditLedgerResponse,
  CreditLedgerResponseSerializer,
} from "../models/creditLedgerResponse.js";
import {
  type CreditSpendByModelResponse,
  CreditSpendByModelResponseSerializer,
} from "../models/creditSpendByModelResponse.js";
import {
  type SetKeyBudgetBody,
  SetKeyBudgetBodySerializer,
} from "../models/setKeyBudgetBody.js";
import { type SpendBudget, SpendBudgetSerializer } from "../models/spendBudget.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveOrganizationSapienceCreditsLedger`. */
export interface LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions {
  limit?: number | undefined;
  offset?: number | undefined;
}

/** The llm credits operations, reached through the client's `llmCredits`. */
export class LlmCredits {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * What the organization holds.
   *
   * An organization that has never been granted anything gets a zero balance
   * rather than a 404: holding nothing is a state, not an absence.
   */
  public listOrganizationSapienceCredits(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CreditBalance> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/credits"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(this.requestCtx, CreditBalanceSerializer.parse, requestOptions);
  }

  /** Every ceiling in force for this organization: its own, and its keys'. */
  public listOrganizationSapienceCreditsBudgets(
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
   * ceiling a suggestion.
   */
  public updateOrganizationSapienceCreditsBudgets(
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
  public deleteOrganizationSapienceCreditBudget(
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

  /** Where the credits went, by model. */
  public retrieveOrganizationSapienceCreditsByModel(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CreditSpendByModelResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/credits/by-model"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      CreditSpendByModelResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The statement, newest first.
   *
   * Await it for the first page, or iterate it with `for await` over every item of every
   * page, fetched on demand.
   */
  public retrieveOrganizationSapienceCreditsLedger(
    organizationId: string,
    options?: LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions,
    requestOptions?: RequestOptions
  ): PagePromise<CreditLedgerResponse, CreditLedgerLine> {
    return new PagePromise<CreditLedgerResponse, CreditLedgerLine>(
      {
        style: "offset",
        items: (page) => page.lines,
        total: (page) => page.total,
        fetch: (offset) =>
          this.#retrieveOrganizationSapienceCreditsLedger(
            organizationId,
            { ...options, offset: offset },
            requestOptions
          ),
      },
      options?.offset
    );
  }

  #retrieveOrganizationSapienceCreditsLedger(
    organizationId: string,
    options?: LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CreditLedgerResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/credits/ledger"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      CreditLedgerResponseSerializer.parse,
      requestOptions
    );
  }
}
