// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath } from "../decode.js";
import { type AiUsageTotals, AiUsageTotalsSerializer } from "./aiUsageTotals.js";
import { type UsageSource, UsageSourceSerializer } from "./usageSource.js";

export interface AiUsageSummaryResponse {
  current: AiUsageTotals;
  from: Date;
  previous?: AiUsageTotals | null | undefined;
  source: UsageSource | (string & {});
  to: Date;
}

/** Converts `AiUsageSummaryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiUsageSummaryResponseSerializer = {
  parse(json: any, path = "$"): AiUsageSummaryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["current", "from", "previous", "source", "to"]),
      current: AiUsageTotalsSerializer.parse(
        json["current"],
        decodePath(path, "current")
      ),
      from: decodeDateTime(json["from"], path, "from"),
      previous:
        json["previous"] != null
          ? AiUsageTotalsSerializer.parse(json["previous"], decodePath(path, "previous"))
          : json["previous"],
      source: UsageSourceSerializer.parse(json["source"], decodePath(path, "source")),
      to: decodeDateTime(json["to"], path, "to"),
    };
  },

  serialize(value: AiUsageSummaryResponse): any {
    return {
      ...extraProperties(value, ["current", "from", "previous", "source", "to"]),
      current: AiUsageTotalsSerializer.serialize(value.current),
      from: value.from,
      previous:
        value.previous != null
          ? AiUsageTotalsSerializer.serialize(value.previous)
          : value.previous,
      source: UsageSourceSerializer.serialize(value.source),
      to: value.to,
    };
  },
};
