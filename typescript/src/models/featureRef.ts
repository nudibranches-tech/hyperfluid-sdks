// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface FeatureRef {
  capability: string;
  title: string;
}

/** Converts `FeatureRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const FeatureRefSerializer = {
  parse(json: any, path = "$"): FeatureRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["capability", "title"]),
      capability: decodeString(json["capability"], path, "capability"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: FeatureRef): any {
    return {
      ...extraProperties(value, ["capability", "title"]),
      capability: value.capability,
      title: value.title,
    };
  },
};
