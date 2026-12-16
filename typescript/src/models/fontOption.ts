// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One entry of the font picker. */
export interface FontOption {
  family: string;
}

/** Converts `FontOption` values from (`parse`) and to (`serialize`) their JSON form. */
export const FontOptionSerializer = {
  parse(json: any, path = "$"): FontOption {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["family"]),
      family: decodeString(json["family"], path, "family"),
    };
  },

  serialize(value: FontOption): any {
    return {
      ...extraProperties(value, ["family"]),
      family: value.family,
    };
  },
};
