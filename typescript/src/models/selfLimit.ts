// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BudgetWindow, BudgetWindowSerializer } from "./budgetWindow.js";
/** A stored self-limit, with the most it may be raised to. */
export interface SelfLimit {
  apiKeyId?: string | null | undefined;
  budgetWindow: BudgetWindow | (string & {});
  /**
   * The highest value the contract (the plan, or a cap the platform set on
   * this target) lets the organization set. Absent: no ceiling.
   */
  ceilingTokens?: number | null | undefined;
  harborId?: string | null | undefined;
  limitTokens: number;
  model?: string | null | undefined;
  principalId?: string | null | undefined;
  scope: string;
}

/** Converts `SelfLimit` values from (`parse`) and to (`serialize`) their JSON form. */
export const SelfLimitSerializer = {
  parse(json: any, path = "$"): SelfLimit {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_key_id",
        "budget_window",
        "ceiling_tokens",
        "harbor_id",
        "limit_tokens",
        "model",
        "principal_id",
        "scope",
      ]),
      apiKeyId:
        json["api_key_id"] != null
          ? decodeString(json["api_key_id"], path, "api_key_id")
          : json["api_key_id"],
      budgetWindow: BudgetWindowSerializer.parse(
        json["budget_window"],
        decodePath(path, "budget_window")
      ),
      ceilingTokens:
        json["ceiling_tokens"] != null
          ? decodeInteger(json["ceiling_tokens"], path, "ceiling_tokens")
          : json["ceiling_tokens"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      limitTokens: decodeInteger(json["limit_tokens"], path, "limit_tokens"),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      principalId:
        json["principal_id"] != null
          ? decodeString(json["principal_id"], path, "principal_id")
          : json["principal_id"],
      scope: decodeString(json["scope"], path, "scope"),
    };
  },

  serialize(value: SelfLimit): any {
    return {
      ...extraProperties(value, [
        "apiKeyId",
        "budgetWindow",
        "ceilingTokens",
        "harborId",
        "limitTokens",
        "model",
        "principalId",
        "scope",
      ]),
      api_key_id: value.apiKeyId,
      budget_window: BudgetWindowSerializer.serialize(value.budgetWindow),
      ceiling_tokens: value.ceilingTokens,
      harbor_id: value.harborId,
      limit_tokens: value.limitTokens,
      model: value.model,
      principal_id: value.principalId,
      scope: value.scope,
    };
  },
};
