// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A Change: the Spec its branch proposes (or that it merged), against Production's. */
export interface EvaluateRulesRequestChangeVariant {
  changeId: string;
  from: "change";
}

/** Converts `EvaluateRulesRequestChangeVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const EvaluateRulesRequestChangeVariantSerializer = {
  parse(json: any, path = "$"): EvaluateRulesRequestChangeVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change_id", "from"]),
      changeId: decodeString(json["change_id"], path, "change_id"),
      from:
        json["from"] != null
          ? (decodeString(json["from"], path, "from") as "change")
          : "change",
    };
  },

  serialize(value: EvaluateRulesRequestChangeVariant): any {
    return {
      ...extraProperties(value, ["changeId", "from"]),
      change_id: value.changeId,
      from: value.from ?? "change",
    };
  },
};
