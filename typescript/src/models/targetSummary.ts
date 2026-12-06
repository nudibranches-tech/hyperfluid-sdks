// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type TargetLine, TargetLineSerializer } from "./targetLine.js";
/** What the requester holds today and how they asked before. */
export interface TargetSummary {
  approved90d: number;
  /** Bindings in environments the viewer cannot read, counted and not named. */
  hiddenLines: number;
  /**
   * The requester's own bindings in the organization and in the environments
   * the viewer can read.
   */
  lines: TargetLine[];
  rejected90d: number;
  /** Requests the requester opened in the last 90 days, this one excluded. */
  requests90d: number;
}

/** Converts `TargetSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const TargetSummarySerializer = {
  parse(json: any, path = "$"): TargetSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approved_90d",
        "hidden_lines",
        "lines",
        "rejected_90d",
        "requests_90d",
      ]),
      approved90d: decodeInteger(json["approved_90d"], path, "approved_90d"),
      hiddenLines: decodeInteger(json["hidden_lines"], path, "hidden_lines"),
      lines: decodeList(json["lines"], path, "lines", (item: any, p: string, i: number) =>
        TargetLineSerializer.parse(item, decodePath(p, i))
      ),
      rejected90d: decodeInteger(json["rejected_90d"], path, "rejected_90d"),
      requests90d: decodeInteger(json["requests_90d"], path, "requests_90d"),
    };
  },

  serialize(value: TargetSummary): any {
    return {
      ...extraProperties(value, [
        "approved90d",
        "hiddenLines",
        "lines",
        "rejected90d",
        "requests90d",
      ]),
      approved_90d: value.approved90d,
      hidden_lines: value.hiddenLines,
      lines: value.lines.map((item: any) => TargetLineSerializer.serialize(item)),
      rejected_90d: value.rejected90d,
      requests_90d: value.requests90d,
    };
  },
};
