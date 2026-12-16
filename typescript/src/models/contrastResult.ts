// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeNumber, decodeObject, decodePath } from "../decode.js";
import { type StyleToken, StyleTokenSerializer } from "./styleToken.js";

export interface ContrastResult {
  bg: StyleToken | (string & {});
  fg: StyleToken | (string & {});
  min: number;
  pass: boolean;
  /** Floored to two decimals. */
  ratio: number;
}

/** Converts `ContrastResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContrastResultSerializer = {
  parse(json: any, path = "$"): ContrastResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bg", "fg", "min", "pass", "ratio"]),
      bg: StyleTokenSerializer.parse(json["bg"], decodePath(path, "bg")),
      fg: StyleTokenSerializer.parse(json["fg"], decodePath(path, "fg")),
      min: decodeNumber(json["min"], path, "min"),
      pass: decodeBoolean(json["pass"], path, "pass"),
      ratio: decodeNumber(json["ratio"], path, "ratio"),
    };
  },

  serialize(value: ContrastResult): any {
    return {
      ...extraProperties(value, ["bg", "fg", "min", "pass", "ratio"]),
      bg: StyleTokenSerializer.serialize(value.bg),
      fg: StyleTokenSerializer.serialize(value.fg),
      min: value.min,
      pass: value.pass,
      ratio: value.ratio,
    };
  },
};
