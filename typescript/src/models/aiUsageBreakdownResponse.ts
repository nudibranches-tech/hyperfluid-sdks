// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type AiUsageBreakdownRow,
  AiUsageBreakdownRowSerializer,
} from "./aiUsageBreakdownRow.js";
import { type UsageSource, UsageSourceSerializer } from "./usageSource.js";

export interface AiUsageBreakdownResponse {
  /** By total tokens, descending; at most 500. */
  rows: AiUsageBreakdownRow[];
  source: UsageSource | (string & {});
}

/** Converts `AiUsageBreakdownResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiUsageBreakdownResponseSerializer = {
  parse(json: any, path = "$"): AiUsageBreakdownResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["rows", "source"]),
      rows: decodeList(json["rows"], path, "rows", (item: any, p: string, i: number) =>
        AiUsageBreakdownRowSerializer.parse(item, decodePath(p, i))
      ),
      source: UsageSourceSerializer.parse(json["source"], decodePath(path, "source")),
    };
  },

  serialize(value: AiUsageBreakdownResponse): any {
    return {
      ...extraProperties(value, ["rows", "source"]),
      rows: value.rows.map((item: any) => AiUsageBreakdownRowSerializer.serialize(item)),
      source: UsageSourceSerializer.serialize(value.source),
    };
  },
};
