// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** The app uses an AI model; with `external_only`, only a model of an outside provider counts. */
export interface YggRuleConditionUsesModelVariant {
  externalOnly?: boolean | undefined;
  type: "uses_model";
}

/** Converts `YggRuleConditionUsesModelVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggRuleConditionUsesModelVariantSerializer = {
  parse(json: any, path = "$"): YggRuleConditionUsesModelVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["external_only", "type"]),
      externalOnly:
        json["external_only"] != null
          ? decodeBoolean(json["external_only"], path, "external_only")
          : undefined,
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "uses_model")
          : "uses_model",
    };
  },

  serialize(value: YggRuleConditionUsesModelVariant): any {
    return {
      ...extraProperties(value, ["externalOnly", "type"]),
      external_only: value.externalOnly,
      type: value.type ?? "uses_model",
    };
  },
};
