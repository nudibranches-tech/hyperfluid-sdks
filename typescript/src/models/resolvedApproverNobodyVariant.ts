// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Nobody can: the rule names the app's owner team and the product has none. */
export interface ResolvedApproverNobodyVariant {
  type: "nobody";
}

/** Converts `ResolvedApproverNobodyVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResolvedApproverNobodyVariantSerializer = {
  parse(json: any, path = "$"): ResolvedApproverNobodyVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "nobody")
          : "nobody",
    };
  },

  serialize(value: ResolvedApproverNobodyVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "nobody",
    };
  },
};
