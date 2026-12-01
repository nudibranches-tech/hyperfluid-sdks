// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type LlmKeyLimitBudgetVariant,
  LlmKeyLimitBudgetVariantSerializer,
} from "./llmKeyLimitBudgetVariant.js";
import {
  type LlmKeyLimitRateVariant,
  LlmKeyLimitRateVariantSerializer,
} from "./llmKeyLimitRateVariant.js";

export interface LlmKeyLimitBudget extends LlmKeyLimitBudgetVariant {
  type: "budget";
}
export interface LlmKeyLimitRate extends LlmKeyLimitRateVariant {
  type: "rate";
}

/** One limit of an API key, and the value asked for. */
export type LlmKeyLimit = LlmKeyLimitBudget | LlmKeyLimitRate;

/** Converts `LlmKeyLimit` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmKeyLimitSerializer = {
  parse(json: any, path = "$"): LlmKeyLimit {
    decodeObject(json, path);
    switch (json["type"]) {
      case "budget":
        return {
          ...LlmKeyLimitBudgetVariantSerializer.parse(json, path),
          type: "budget",
        };
      case "rate":
        return {
          ...LlmKeyLimitRateVariantSerializer.parse(json, path),
          type: "rate",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: LlmKeyLimit): any {
    switch (value.type) {
      case "budget":
        return {
          ...LlmKeyLimitBudgetVariantSerializer.serialize(value),
          type: "budget",
        };
      case "rate":
        return {
          ...LlmKeyLimitRateVariantSerializer.serialize(value),
          type: "rate",
        };
      default:
        return value;
    }
  },
};
