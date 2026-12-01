// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type AiUsageSeries, AiUsageSeriesSerializer } from "./aiUsageSeries.js";
import { type UsageSource, UsageSourceSerializer } from "./usageSource.js";

export interface AiUsageTimeseriesResponse {
  series: AiUsageSeries[];
  source: UsageSource | (string & {});
  stepSeconds: number;
}

/** Converts `AiUsageTimeseriesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiUsageTimeseriesResponseSerializer = {
  parse(json: any, path = "$"): AiUsageTimeseriesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["series", "source", "step_seconds"]),
      series: decodeList(
        json["series"],
        path,
        "series",
        (item: any, p: string, i: number) =>
          AiUsageSeriesSerializer.parse(item, decodePath(p, i))
      ),
      source: UsageSourceSerializer.parse(json["source"], decodePath(path, "source")),
      stepSeconds: decodeInteger(json["step_seconds"], path, "step_seconds"),
    };
  },

  serialize(value: AiUsageTimeseriesResponse): any {
    return {
      ...extraProperties(value, ["series", "source", "stepSeconds"]),
      series: value.series.map((item: any) => AiUsageSeriesSerializer.serialize(item)),
      source: UsageSourceSerializer.serialize(value.source),
      step_seconds: value.stepSeconds,
    };
  },
};
