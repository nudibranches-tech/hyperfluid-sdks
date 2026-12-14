// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A part of the app is exposed on its public route (a `web` part, which the deploy exposes):
 * it is reachable from outside the organization.
 */
export interface YggRuleConditionExternalVariant {
  type: "external";
}

/** Converts `YggRuleConditionExternalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggRuleConditionExternalVariantSerializer = {
  parse(json: any, path = "$"): YggRuleConditionExternalVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "external")
          : "external",
    };
  },

  serialize(value: YggRuleConditionExternalVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "external",
    };
  },
};
