// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface SecurityPolicyValueBoolVariant {
  type: "bool";
  value: boolean;
}

/** Converts `SecurityPolicyValueBoolVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityPolicyValueBoolVariantSerializer = {
  parse(json: any, path = "$"): SecurityPolicyValueBoolVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "value"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "bool")
          : "bool",
      value: decodeBoolean(json["value"], path, "value"),
    };
  },

  serialize(value: SecurityPolicyValueBoolVariant): any {
    return {
      ...extraProperties(value, ["type", "value"]),
      type: value.type ?? "bool",
      value: value.value,
    };
  },
};
