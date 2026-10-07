// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): AnalyticsTrends {
    return {
      ...extraProperties(json, ["granularity", "points"]),
      granularity: json["granularity"],
      points: json["points"].map((item: any) =>
        AnalyticsTrendPointSerializer.parse(item)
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
