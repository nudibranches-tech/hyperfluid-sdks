// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BudgetWindow, BudgetWindowSerializer } from "./budgetWindow.js";
/** One self-limit the organization sets on itself. */
export interface SelfLimitInput {
  /** An `api_key` limit: the key. */
  apiKeyId?: string | null | undefined;
  budgetWindow: BudgetWindow;
  /**
   * An `environment` or `environment_model` limit; absent there it is the
   * `unassigned` environment. Absent on every other scope.
   */
  harborId?: string | null | undefined;
  /** Counted tokens, positive. */
  limitTokens: number;
  /** A `model` or `environment_model` limit: the model's name. */
  model?: string | null | undefined;
  /**
   * `organization` | `environment` | `environment_model` | `model` |
   * `api_key`. Never `contract`.
   */
  scope: string;
}

/** Converts `SelfLimitInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const SelfLimitInputSerializer = {
  parse(json: any, path = "$"): SelfLimitInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_key_id",
        "budget_window",
        "harbor_id",
        "limit_tokens",
        "model",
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
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      limitTokens: decodeInteger(json["limit_tokens"], path, "limit_tokens"),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      scope: decodeString(json["scope"], path, "scope"),
    };
  },

  serialize(value: SelfLimitInput): any {
    return {
      ...extraProperties(value, [
        "apiKeyId",
        "budgetWindow",
        "harborId",
        "limitTokens",
        "model",
        "scope",
      ]),
      api_key_id: value.apiKeyId,
      budget_window: BudgetWindowSerializer.serialize(value.budgetWindow),
      harbor_id: value.harborId,
      limit_tokens: value.limitTokens,
      model: value.model,
      scope: value.scope,
    };
  },
};
