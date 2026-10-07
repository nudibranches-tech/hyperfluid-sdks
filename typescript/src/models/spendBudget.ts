// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type BudgetAuthor, BudgetAuthorSerializer } from "./budgetAuthor.js";
import { type SpendWindow, SpendWindowSerializer } from "./spendWindow.js";
/** One ceiling. */
export interface SpendBudget {
  /** `None` for the organization-wide ceiling. */
  apiKeyId?: string | null | undefined;
  createdAt: Date;
  id: string;
  limitMicroCredits: number;
  organizationId: string;
  setBy: BudgetAuthor;
  updatedAt: Date;
  window: SpendWindow;
}

/** Converts `SpendBudget` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpendBudgetSerializer = {
  parse(json: any): SpendBudget {
    return {
      ...extraProperties(json, [
        "api_key_id",
        "created_at",
        "id",
        "limit_micro_credits",
        "organization_id",
        "set_by",
        "updated_at",
        "window",
      ]),
      apiKeyId: json["api_key_id"],
      createdAt: parseDateTime(json["created_at"]),
      id: json["id"],
      limitMicroCredits: json["limit_micro_credits"],
      organizationId: json["organization_id"],
      setBy: BudgetAuthorSerializer.parse(json["set_by"]),
      updatedAt: parseDateTime(json["updated_at"]),
      window: SpendWindowSerializer.parse(json["window"]),
    };
  },

  serialize(value: SpendBudget): any {
    return {
      ...extraProperties(value, [
        "apiKeyId",
        "createdAt",
        "id",
        "limitMicroCredits",
        "organizationId",
        "setBy",
        "updatedAt",
        "window",
      ]),
      api_key_id: value.apiKeyId,
      created_at: value.createdAt,
      id: value.id,
      limit_micro_credits: value.limitMicroCredits,
      organization_id: value.organizationId,
      set_by: BudgetAuthorSerializer.serialize(value.setBy),
      updated_at: value.updatedAt,
      window: SpendWindowSerializer.serialize(value.window),
    };
  },
};
