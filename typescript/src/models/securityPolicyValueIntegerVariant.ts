// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface SecurityPolicyValueIntegerVariant {
  type: "integer";
  value: number;
}

/** Converts `SecurityPolicyValueIntegerVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityPolicyValueIntegerVariantSerializer = {
  parse(json: any, path = "$"): SecurityPolicyValueIntegerVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "value"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "integer")
          : "integer",
      value: decodeInteger(json["value"], path, "value"),
    };
  },

  serialize(value: SecurityPolicyValueIntegerVariant): any {
    return {
      ...extraProperties(value, ["type", "value"]),
      type: value.type ?? "integer",
      value: value.value,
    };
  },
};
