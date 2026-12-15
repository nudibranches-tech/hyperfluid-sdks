// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface TemplateBucket {
  /** "files": the product's bucket is `ygg-<slug>-files`. */
  name: string;
}

/** Converts `TemplateBucket` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplateBucketSerializer = {
  parse(json: any, path = "$"): TemplateBucket {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name"]),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: TemplateBucket): any {
    return {
      ...extraProperties(value, ["name"]),
      name: value.name,
    };
  },
};
