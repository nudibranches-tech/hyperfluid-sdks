// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type MatchedFinding, MatchedFindingSerializer } from "./matchedFinding.js";

export interface RuleMatch {
  cvssMax?: number | null | undefined;
  matchCount: number;
  /** The most severe matched findings, highest CVSS first. */
  sample: MatchedFinding[];
}

/** Converts `RuleMatch` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleMatchSerializer = {
  parse(json: any, path = "$"): RuleMatch {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cvss_max", "match_count", "sample"]),
      cvssMax:
        json["cvss_max"] != null
          ? decodeNumber(json["cvss_max"], path, "cvss_max")
          : json["cvss_max"],
      matchCount: decodeInteger(json["match_count"], path, "match_count"),
      sample: decodeList(
        json["sample"],
        path,
        "sample",
        (item: any, p: string, i: number) =>
          MatchedFindingSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: RuleMatch): any {
    return {
      ...extraProperties(value, ["cvssMax", "matchCount", "sample"]),
      cvss_max: value.cvssMax,
      match_count: value.matchCount,
      sample: value.sample.map((item: any) => MatchedFindingSerializer.serialize(item)),
    };
  },
};
