// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type SecurityPolicyValueBoolVariant,
  SecurityPolicyValueBoolVariantSerializer,
} from "./securityPolicyValueBoolVariant.js";
import {
  type SecurityPolicyValueChoiceVariant,
  SecurityPolicyValueChoiceVariantSerializer,
} from "./securityPolicyValueChoiceVariant.js";
import {
  type SecurityPolicyValueIntegerVariant,
  SecurityPolicyValueIntegerVariantSerializer,
} from "./securityPolicyValueIntegerVariant.js";
import {
  type SecurityPolicyValueStringListVariant,
  SecurityPolicyValueStringListVariantSerializer,
} from "./securityPolicyValueStringListVariant.js";

export interface SecurityPolicyValueBool extends SecurityPolicyValueBoolVariant {
  type: "bool";
}
export interface SecurityPolicyValueChoice extends SecurityPolicyValueChoiceVariant {
  type: "choice";
}
export interface SecurityPolicyValueStringList
  extends SecurityPolicyValueStringListVariant {
  type: "string_list";
}
export interface SecurityPolicyValueInteger extends SecurityPolicyValueIntegerVariant {
  type: "integer";
}

/**
 * A policy value, tagged with its kind so a stored value that no longer
 * matches its policy's kind is detected instead of misread.
 */
export type SecurityPolicyValue =
  | SecurityPolicyValueBool
  | SecurityPolicyValueChoice
  | SecurityPolicyValueStringList
  | SecurityPolicyValueInteger;

/** Converts `SecurityPolicyValue` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityPolicyValueSerializer = {
  parse(json: any, path = "$"): SecurityPolicyValue {
    decodeObject(json, path);
    switch (json["type"]) {
      case "bool":
        return {
          ...SecurityPolicyValueBoolVariantSerializer.parse(json, path),
          type: "bool",
        };
      case "choice":
        return {
          ...SecurityPolicyValueChoiceVariantSerializer.parse(json, path),
          type: "choice",
        };
      case "string_list":
        return {
          ...SecurityPolicyValueStringListVariantSerializer.parse(json, path),
          type: "string_list",
        };
      case "integer":
        return {
          ...SecurityPolicyValueIntegerVariantSerializer.parse(json, path),
          type: "integer",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: SecurityPolicyValue): any {
    switch (value.type) {
      case "bool":
        return {
          ...SecurityPolicyValueBoolVariantSerializer.serialize(value),
          type: "bool",
        };
      case "choice":
        return {
          ...SecurityPolicyValueChoiceVariantSerializer.serialize(value),
          type: "choice",
        };
      case "string_list":
        return {
          ...SecurityPolicyValueStringListVariantSerializer.serialize(value),
          type: "string_list",
        };
      case "integer":
        return {
          ...SecurityPolicyValueIntegerVariantSerializer.serialize(value),
          type: "integer",
        };
      default:
        return value;
    }
  },
};
