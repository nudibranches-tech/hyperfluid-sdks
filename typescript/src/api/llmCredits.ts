// this file is @generated

import { type CreditBalance, CreditBalanceSerializer } from "../models/creditBalance.js";
import type { CreditLedgerLine } from "../models/creditLedgerLine.js";
import {
  type CreditLedgerResponse,
  CreditLedgerResponseSerializer,
} from "../models/creditLedgerResponse.js";
import type { CreditLedgerSort } from "../models/creditLedgerSort.js";
import {
  type CreditSpendByModelResponse,
  CreditSpendByModelResponseSerializer,
} from "../models/creditSpendByModelResponse.js";
import type { SortDir } from "../models/sortDir.js";
import { LlmCreditsBudgets } from "./llmCreditsBudgets.js";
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
  /**
   * Column to order by. Absent keeps the default, newest line first
   * (`created_at` descending).
   */
  sort?: CreditLedgerSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
}

/**
 * The llm credits operations, reached through the client's `llmCredits`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class LlmCredits {
  private _budgets?: LlmCreditsBudgets;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The budgets operations. */
  public get budgets(): LlmCreditsBudgets {
    this._budgets ??= new LlmCreditsBudgets(this.requestCtx);
    return this._budgets;
  }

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
   * The statement, newest first unless `sort` asks otherwise.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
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
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    return request.send(
      this.requestCtx,
      CreditLedgerResponseSerializer.parse,
      requestOptions
    );
  }
}
