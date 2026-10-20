// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Follow the highest tag matching a regex with a `version` named group. */
export interface GitRefTagVariant {
  pattern: string;
  type: "Tag";
}

/** Converts `GitRefTagVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const GitRefTagVariantSerializer = {
  parse(json: any, path = "$"): GitRefTagVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["pattern", "type"]),
      pattern: decodeString(json["pattern"], path, "pattern"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "Tag")
          : "Tag",
    };
  },

  serialize(value: GitRefTagVariant): any {
    return {
      ...extraProperties(value, ["pattern", "type"]),
      pattern: value.pattern,
      type: value.type ?? "Tag",
    };
  },
};
