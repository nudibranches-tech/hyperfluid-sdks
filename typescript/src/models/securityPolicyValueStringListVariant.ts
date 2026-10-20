// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface SecurityPolicyValueStringListVariant {
  type: "string_list";
  value: string[];
}

/** Converts `SecurityPolicyValueStringListVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityPolicyValueStringListVariantSerializer = {
  parse(json: any, path = "$"): SecurityPolicyValueStringListVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "value"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "string_list")
          : "string_list",
      value: decodeList(json["value"], path, "value", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: SecurityPolicyValueStringListVariant): any {
    return {
      ...extraProperties(value, ["type", "value"]),
      type: value.type ?? "string_list",
      value: value.value,
    };
  },
};
