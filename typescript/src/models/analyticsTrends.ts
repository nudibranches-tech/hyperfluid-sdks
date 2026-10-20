// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AnalyticsTrendPoint,
  AnalyticsTrendPointSerializer,
} from "./analyticsTrendPoint.js";

export interface AnalyticsTrends {
  granularity: string;
  points: AnalyticsTrendPoint[];
}

/** Converts `AnalyticsTrends` values from (`parse`) and to (`serialize`) their JSON form. */
export const AnalyticsTrendsSerializer = {
  parse(json: any, path = "$"): AnalyticsTrends {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["granularity", "points"]),
      granularity: decodeString(json["granularity"], path, "granularity"),
      points: decodeList(
        json["points"],
        path,
        "points",
        (item: any, p: string, i: number) =>
          AnalyticsTrendPointSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: AnalyticsTrends): any {
    return {
      ...extraProperties(value, ["granularity", "points"]),
      granularity: value.granularity,
      points: value.points.map((item: any) =>
        AnalyticsTrendPointSerializer.serialize(item)
      ),
    };
  },
};
