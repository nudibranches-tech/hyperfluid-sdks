// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CustomMetricSeriesDto,
  CustomMetricSeriesDtoSerializer,
} from "./customMetricSeriesDto.js";

export interface CustomMetricsQueryResponse {
  end: number;
  range: string;
  resourceId: string;
  series: CustomMetricSeriesDto[];
  start: number;
  stepSeconds: number;
  /**
   * `true` when more series matched than the cap and the rest were dropped:
   * aggregate (`sum by (…)`) to see them all.
   */
  truncated: boolean;
}

/** Converts `CustomMetricsQueryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomMetricsQueryResponseSerializer = {
  parse(json: any, path = "$"): CustomMetricsQueryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "end",
        "range",
        "resource_id",
        "series",
        "start",
        "step_seconds",
        "truncated",
      ]),
      end: decodeInteger(json["end"], path, "end"),
      range: decodeString(json["range"], path, "range"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      series: decodeList(
        json["series"],
        path,
        "series",
        (item: any, p: string, i: number) =>
          CustomMetricSeriesDtoSerializer.parse(item, decodePath(p, i))
      ),
      start: decodeInteger(json["start"], path, "start"),
      stepSeconds: decodeInteger(json["step_seconds"], path, "step_seconds"),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: CustomMetricsQueryResponse): any {
    return {
      ...extraProperties(value, [
        "end",
        "range",
        "resourceId",
        "series",
        "start",
        "stepSeconds",
        "truncated",
      ]),
      end: value.end,
      range: value.range,
      resource_id: value.resourceId,
      series: value.series.map((item: any) =>
        CustomMetricSeriesDtoSerializer.serialize(item)
      ),
      start: value.start,
      step_seconds: value.stepSeconds,
      truncated: value.truncated,
    };
  },
};
