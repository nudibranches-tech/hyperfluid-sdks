// this file is @generated
import { extraProperties } from "../json.js";
import { decodeNumber, decodeObject, decodePath } from "../decode.js";
import { type StyleToken, StyleTokenSerializer } from "./styleToken.js";

export interface ContrastPair {
  bg: StyleToken | (string & {});
  fg: StyleToken | (string & {});
  min: number;
}

/** Converts `ContrastPair` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContrastPairSerializer = {
  parse(json: any, path = "$"): ContrastPair {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bg", "fg", "min"]),
      bg: StyleTokenSerializer.parse(json["bg"], decodePath(path, "bg")),
      fg: StyleTokenSerializer.parse(json["fg"], decodePath(path, "fg")),
      min: decodeNumber(json["min"], path, "min"),
    };
  },

  serialize(value: ContrastPair): any {
    return {
      ...extraProperties(value, ["bg", "fg", "min"]),
      bg: StyleTokenSerializer.serialize(value.bg),
      fg: StyleTokenSerializer.serialize(value.fg),
      min: value.min,
    };
  },
};
