// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CustomMetricsQueryResponse {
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
      end: json["end"],
      range: json["range"],
      resourceId: json["resource_id"],
      series: json["series"].map((item: any) =>
        CustomMetricSeriesDtoSerializer.parse(item)
      ),
      start: json["start"],
      stepSeconds: json["step_seconds"],
      truncated: json["truncated"],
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
