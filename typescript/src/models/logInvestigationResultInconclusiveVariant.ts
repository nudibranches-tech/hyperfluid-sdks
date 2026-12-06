// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type NextAction, NextActionSerializer } from "./nextAction.js";
import { type RuledOut, RuledOutSerializer } from "./ruledOut.js";

export interface LogInvestigationResultInconclusiveVariant {
  next: NextAction[];
  /** 0 to 4 entries, at most 160 characters each. */
  notCovered: string[];
  outcome: "inconclusive";
  /** 0 to 8 entries. */
  ruledOut: RuledOut[];
  /** At most 600 characters. */
  summary: string;
}

/** Converts `LogInvestigationResultInconclusiveVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationResultInconclusiveVariantSerializer = {
  parse(json: any, path = "$"): LogInvestigationResultInconclusiveVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "next",
        "not_covered",
        "outcome",
        "ruled_out",
        "summary",
      ]),
      next: decodeList(json["next"], path, "next", (item: any, p: string, i: number) =>
        NextActionSerializer.parse(item, decodePath(p, i))
      ),
      notCovered: decodeList(
        json["not_covered"],
        path,
        "not_covered",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      outcome:
        json["outcome"] != null
          ? (decodeString(json["outcome"], path, "outcome") as "inconclusive")
          : "inconclusive",
      ruledOut: decodeList(
        json["ruled_out"],
        path,
        "ruled_out",
        (item: any, p: string, i: number) =>
          RuledOutSerializer.parse(item, decodePath(p, i))
      ),
      summary: decodeString(json["summary"], path, "summary"),
    };
  },

  serialize(value: LogInvestigationResultInconclusiveVariant): any {
    return {
      ...extraProperties(value, ["next", "notCovered", "outcome", "ruledOut", "summary"]),
      next: value.next.map((item: any) => NextActionSerializer.serialize(item)),
      not_covered: value.notCovered,
      outcome: value.outcome ?? "inconclusive",
      ruled_out: value.ruledOut.map((item: any) => RuledOutSerializer.serialize(item)),
      summary: value.summary,
    };
  },
};
