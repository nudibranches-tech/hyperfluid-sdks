// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Every version. */
export interface YggRuleConditionAlwaysVariant {
  type: "always";
}

/** Converts `YggRuleConditionAlwaysVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggRuleConditionAlwaysVariantSerializer = {
  parse(json: any, path = "$"): YggRuleConditionAlwaysVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "always")
          : "always",
    };
  },

  serialize(value: YggRuleConditionAlwaysVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "always",
    };
  },
};
