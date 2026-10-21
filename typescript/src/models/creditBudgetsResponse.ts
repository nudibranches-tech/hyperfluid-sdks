// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type SpendBudget, SpendBudgetSerializer } from "./spendBudget.js";

export interface CreditBudgetsResponse {
  budgets: SpendBudget[];
}

/** Converts `CreditBudgetsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditBudgetsResponseSerializer = {
  parse(json: any, path = "$"): CreditBudgetsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["budgets"]),
      budgets: decodeList(
        json["budgets"],
        path,
        "budgets",
        (item: any, p: string, i: number) =>
          SpendBudgetSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: CreditBudgetsResponse): any {
    return {
      ...extraProperties(value, ["budgets"]),
      budgets: value.budgets.map((item: any) => SpendBudgetSerializer.serialize(item)),
    };
  },
};
