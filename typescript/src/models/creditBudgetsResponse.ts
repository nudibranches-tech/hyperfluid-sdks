// this file is @generated
import { extraProperties } from "../json.js";
import { type SpendBudget, SpendBudgetSerializer } from "./spendBudget.js";

export interface CreditBudgetsResponse {
  budgets: SpendBudget[];
}

/** Converts `CreditBudgetsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditBudgetsResponseSerializer = {
  parse(json: any): CreditBudgetsResponse {
    return {
      ...extraProperties(json, ["budgets"]),
      budgets: json["budgets"].map((item: any) => SpendBudgetSerializer.parse(item)),
    };
  },

  serialize(value: CreditBudgetsResponse): any {
    return {
      ...extraProperties(value, ["budgets"]),
      budgets: value.budgets.map((item: any) => SpendBudgetSerializer.serialize(item)),
    };
  },
};
