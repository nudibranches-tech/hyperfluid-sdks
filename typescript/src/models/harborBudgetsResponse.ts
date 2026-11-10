// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type HarborBudgetResponse,
  HarborBudgetResponseSerializer,
} from "./harborBudgetResponse.js";

export interface HarborBudgetsResponse {
  budgets: HarborBudgetResponse[];
}

/** Converts `HarborBudgetsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborBudgetsResponseSerializer = {
  parse(json: any, path = "$"): HarborBudgetsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["budgets"]),
      budgets: decodeList(
        json["budgets"],
        path,
        "budgets",
        (item: any, p: string, i: number) =>
          HarborBudgetResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: HarborBudgetsResponse): any {
    return {
      ...extraProperties(value, ["budgets"]),
      budgets: value.budgets.map((item: any) =>
        HarborBudgetResponseSerializer.serialize(item)
      ),
    };
  },
};
