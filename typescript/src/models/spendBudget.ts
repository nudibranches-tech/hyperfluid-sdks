// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  setBy: BudgetAuthor | (string & {});
  updatedAt: Date;
  window: SpendWindow | (string & {});
}

/** Converts `SpendBudget` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpendBudgetSerializer = {
  parse(json: any, path = "$"): SpendBudget {
    decodeObject(json, path);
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
      apiKeyId:
        json["api_key_id"] != null
          ? decodeString(json["api_key_id"], path, "api_key_id")
          : json["api_key_id"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      id: decodeString(json["id"], path, "id"),
      limitMicroCredits: decodeInteger(
        json["limit_micro_credits"],
        path,
        "limit_micro_credits"
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      setBy: BudgetAuthorSerializer.parse(json["set_by"], decodePath(path, "set_by")),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      window: SpendWindowSerializer.parse(json["window"], decodePath(path, "window")),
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
