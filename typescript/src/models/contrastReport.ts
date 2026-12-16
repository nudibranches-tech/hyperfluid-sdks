// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type ContrastResult, ContrastResultSerializer } from "./contrastResult.js";

export interface ContrastReport {
  pairs: ContrastResult[];
  pass: boolean;
}

/** Converts `ContrastReport` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContrastReportSerializer = {
  parse(json: any, path = "$"): ContrastReport {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["pairs", "pass"]),
      pairs: decodeList(json["pairs"], path, "pairs", (item: any, p: string, i: number) =>
        ContrastResultSerializer.parse(item, decodePath(p, i))
      ),
      pass: decodeBoolean(json["pass"], path, "pass"),
    };
  },

  serialize(value: ContrastReport): any {
    return {
      ...extraProperties(value, ["pairs", "pass"]),
      pairs: value.pairs.map((item: any) => ContrastResultSerializer.serialize(item)),
      pass: value.pass,
    };
  },
};
