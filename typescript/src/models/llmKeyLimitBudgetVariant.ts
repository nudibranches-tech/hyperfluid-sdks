// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SpendWindow, SpendWindowSerializer } from "./spendWindow.js";
/** A spend budget of the key over one window. */
export interface LlmKeyLimitBudgetVariant {
  /** Whole credits, as the budget is typed in the console. */
  credits: number;
  type: "budget";
  window: SpendWindow;
}

/** Converts `LlmKeyLimitBudgetVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmKeyLimitBudgetVariantSerializer = {
  parse(json: any, path = "$"): LlmKeyLimitBudgetVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["credits", "type", "window"]),
      credits: decodeInteger(json["credits"], path, "credits"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "budget")
          : "budget",
      window: SpendWindowSerializer.parse(json["window"], decodePath(path, "window")),
    };
  },

  serialize(value: LlmKeyLimitBudgetVariant): any {
    return {
      ...extraProperties(value, ["credits", "type", "window"]),
      credits: value.credits,
      type: value.type ?? "budget",
      window: SpendWindowSerializer.serialize(value.window),
    };
  },
};
