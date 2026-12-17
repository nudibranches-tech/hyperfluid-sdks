// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BudgetWindow, BudgetWindowSerializer } from "./budgetWindow.js";
import { type LimitSource, LimitSourceSerializer } from "./limitSource.js";
/** One budget of one scope target in one window, with what has been counted. */
export interface ScopeBudget {
  apiKeyId?: string | null | undefined;
  budgetWindow: BudgetWindow | (string & {});
  /**
   * What the contract allows on this target (the plan, or a cap the
   * platform set), when it sets something.
   */
  contractLimitTokens?: number | null | undefined;
  /**
   * The environment of an `environment` or `environment_model` budget;
   * absent there it is the `unassigned` environment.
   */
  harborId?: string | null | undefined;
  limitSource?: (LimitSource | (string & {})) | null | undefined;
  /**
   * The effective limit: the tighter of the contract's and the
   * organization's. Absent when this scope carries no limit.
   */
  limitTokens?: number | null | undefined;
  model?: string | null | undefined;
  /** What the organization set on this target, when it did. */
  organizationLimitTokens?: number | null | undefined;
  /** The `users.id` or `service_accounts.id` of a principal budget. */
  principalId?: string | null | undefined;
  /** What is left of the limit, zero at the earliest. Absent without a limit. */
  remainingTokens?: number | null | undefined;
  /**
   * `api_key` | `user` | `service_account` | `environment_model` |
   * `environment` | `model` | `organization` | `contract`.
   */
  scope: string;
  /** Tokens actually consumed in this window. */
  usedConsumed: number;
  /**
   * Tokens counted against the budget in this window (after the off-peak
   * discount).
   */
  usedCounted: number;
}

/** Converts `ScopeBudget` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScopeBudgetSerializer = {
  parse(json: any, path = "$"): ScopeBudget {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_key_id",
        "budget_window",
        "contract_limit_tokens",
        "harbor_id",
        "limit_source",
        "limit_tokens",
        "model",
        "organization_limit_tokens",
        "principal_id",
        "remaining_tokens",
        "scope",
        "used_consumed",
        "used_counted",
      ]),
      apiKeyId:
        json["api_key_id"] != null
          ? decodeString(json["api_key_id"], path, "api_key_id")
          : json["api_key_id"],
      budgetWindow: BudgetWindowSerializer.parse(
        json["budget_window"],
        decodePath(path, "budget_window")
      ),
      contractLimitTokens:
        json["contract_limit_tokens"] != null
          ? decodeInteger(json["contract_limit_tokens"], path, "contract_limit_tokens")
          : json["contract_limit_tokens"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      limitSource:
        json["limit_source"] != null
          ? LimitSourceSerializer.parse(
              json["limit_source"],
              decodePath(path, "limit_source")
            )
          : json["limit_source"],
      limitTokens:
        json["limit_tokens"] != null
          ? decodeInteger(json["limit_tokens"], path, "limit_tokens")
          : json["limit_tokens"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      organizationLimitTokens:
        json["organization_limit_tokens"] != null
          ? decodeInteger(
              json["organization_limit_tokens"],
              path,
              "organization_limit_tokens"
            )
          : json["organization_limit_tokens"],
      principalId:
        json["principal_id"] != null
          ? decodeString(json["principal_id"], path, "principal_id")
          : json["principal_id"],
      remainingTokens:
        json["remaining_tokens"] != null
          ? decodeInteger(json["remaining_tokens"], path, "remaining_tokens")
          : json["remaining_tokens"],
      scope: decodeString(json["scope"], path, "scope"),
      usedConsumed: decodeInteger(json["used_consumed"], path, "used_consumed"),
      usedCounted: decodeInteger(json["used_counted"], path, "used_counted"),
    };
  },

  serialize(value: ScopeBudget): any {
    return {
      ...extraProperties(value, [
        "apiKeyId",
        "budgetWindow",
        "contractLimitTokens",
        "harborId",
        "limitSource",
        "limitTokens",
        "model",
        "organizationLimitTokens",
        "principalId",
        "remainingTokens",
        "scope",
        "usedConsumed",
        "usedCounted",
      ]),
      api_key_id: value.apiKeyId,
      budget_window: BudgetWindowSerializer.serialize(value.budgetWindow),
      contract_limit_tokens: value.contractLimitTokens,
      harbor_id: value.harborId,
      limit_source:
        value.limitSource != null
          ? LimitSourceSerializer.serialize(value.limitSource)
          : value.limitSource,
      limit_tokens: value.limitTokens,
      model: value.model,
      organization_limit_tokens: value.organizationLimitTokens,
      principal_id: value.principalId,
      remaining_tokens: value.remainingTokens,
      scope: value.scope,
      used_consumed: value.usedConsumed,
      used_counted: value.usedCounted,
    };
  },
};
