// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface SecurityPolicyValueChoiceVariant {
  type: "choice";
  value: string;
}

/** Converts `SecurityPolicyValueChoiceVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityPolicyValueChoiceVariantSerializer = {
  parse(json: any, path = "$"): SecurityPolicyValueChoiceVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "value"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "choice")
          : "choice",
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: SecurityPolicyValueChoiceVariant): any {
    return {
      ...extraProperties(value, ["type", "value"]),
      type: value.type ?? "choice",
      value: value.value,
    };
  },
};
