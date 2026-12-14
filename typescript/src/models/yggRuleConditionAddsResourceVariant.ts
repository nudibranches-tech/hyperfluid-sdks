// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type YggResourceKind, YggResourceKindSerializer } from "./yggResourceKind.js";
/** The app has a resource of this kind (a database, a bucket, a secret, a model). */
export interface YggRuleConditionAddsResourceVariant {
  kind: YggResourceKind;
  type: "adds_resource";
}

/** Converts `YggRuleConditionAddsResourceVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggRuleConditionAddsResourceVariantSerializer = {
  parse(json: any, path = "$"): YggRuleConditionAddsResourceVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "type"]),
      kind: YggResourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "adds_resource")
          : "adds_resource",
    };
  },

  serialize(value: YggRuleConditionAddsResourceVariant): any {
    return {
      ...extraProperties(value, ["kind", "type"]),
      kind: YggResourceKindSerializer.serialize(value.kind),
      type: value.type ?? "adds_resource",
    };
  },
};
