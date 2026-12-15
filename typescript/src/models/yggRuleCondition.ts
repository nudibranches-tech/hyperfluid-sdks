// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type YggRuleConditionAddsResourceVariant,
  YggRuleConditionAddsResourceVariantSerializer,
} from "./yggRuleConditionAddsResourceVariant.js";
import {
  type YggRuleConditionAlwaysVariant,
  YggRuleConditionAlwaysVariantSerializer,
} from "./yggRuleConditionAlwaysVariant.js";
import {
  type YggRuleConditionExternalVariant,
  YggRuleConditionExternalVariantSerializer,
} from "./yggRuleConditionExternalVariant.js";
import {
  type YggRuleConditionOverBudgetVariant,
  YggRuleConditionOverBudgetVariantSerializer,
} from "./yggRuleConditionOverBudgetVariant.js";
import {
  type YggRuleConditionUsesModelVariant,
  YggRuleConditionUsesModelVariantSerializer,
} from "./yggRuleConditionUsesModelVariant.js";

export interface YggRuleConditionExternal extends YggRuleConditionExternalVariant {
  type: "external";
}
export interface YggRuleConditionUsesModel extends YggRuleConditionUsesModelVariant {
  type: "uses_model";
}
export interface YggRuleConditionAddsResource
  extends YggRuleConditionAddsResourceVariant {
  type: "adds_resource";
}
export interface YggRuleConditionOverBudget extends YggRuleConditionOverBudgetVariant {
  type: "over_budget";
}
export interface YggRuleConditionAlways extends YggRuleConditionAlwaysVariant {
  type: "always";
}

/**
 * What a version touches that a rule may ask about. Named `YggRuleCondition` in the API: another
 * schema of the console is called `Condition`.
 */
export type YggRuleCondition =
  | YggRuleConditionExternal
  | YggRuleConditionUsesModel
  | YggRuleConditionAddsResource
  | YggRuleConditionOverBudget
  | YggRuleConditionAlways;

/** Converts `YggRuleCondition` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggRuleConditionSerializer = {
  parse(json: any, path = "$"): YggRuleCondition {
    decodeObject(json, path);
    switch (json["type"]) {
      case "external":
        return {
          ...YggRuleConditionExternalVariantSerializer.parse(json, path),
          type: "external",
        };
      case "uses_model":
        return {
          ...YggRuleConditionUsesModelVariantSerializer.parse(json, path),
          type: "uses_model",
        };
      case "adds_resource":
        return {
          ...YggRuleConditionAddsResourceVariantSerializer.parse(json, path),
          type: "adds_resource",
        };
      case "over_budget":
        return {
          ...YggRuleConditionOverBudgetVariantSerializer.parse(json, path),
          type: "over_budget",
        };
      case "always":
        return {
          ...YggRuleConditionAlwaysVariantSerializer.parse(json, path),
          type: "always",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: YggRuleCondition): any {
    switch (value.type) {
      case "external":
        return {
          ...YggRuleConditionExternalVariantSerializer.serialize(value),
          type: "external",
        };
      case "uses_model":
        return {
          ...YggRuleConditionUsesModelVariantSerializer.serialize(value),
          type: "uses_model",
        };
      case "adds_resource":
        return {
          ...YggRuleConditionAddsResourceVariantSerializer.serialize(value),
          type: "adds_resource",
        };
      case "over_budget":
        return {
          ...YggRuleConditionOverBudgetVariantSerializer.serialize(value),
          type: "over_budget",
        };
      case "always":
        return {
          ...YggRuleConditionAlwaysVariantSerializer.serialize(value),
          type: "always",
        };
      default:
        return value;
    }
  },
};
