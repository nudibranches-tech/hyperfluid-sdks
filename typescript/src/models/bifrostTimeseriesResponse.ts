// this file is @generated
import { extraProperties } from "../json.js";
import {
  type BifrostTimeseriesPointDto,
  BifrostTimeseriesPointDtoSerializer,
} from "./bifrostTimeseriesPointDto.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";
import { type TimeseriesMetric, TimeseriesMetricSerializer } from "./timeseriesMetric.js";

export interface BifrostTimeseriesResponse {
  end: number;
  metric: TimeseriesMetric;
  points: BifrostTimeseriesPointDto[];
  range: MetricsRange;
  start: number;
}

/** Converts `BifrostTimeseriesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostTimeseriesResponseSerializer = {
  parse(json: any): BifrostTimeseriesResponse {
    return {
      ...extraProperties(json, ["end", "metric", "points", "range", "start"]),
      end: json["end"],
      metric: TimeseriesMetricSerializer.parse(json["metric"]),
      points: json["points"].map((item: any) =>
        BifrostTimeseriesPointDtoSerializer.parse(item)
      ),
      range: MetricsRangeSerializer.parse(json["range"]),
      start: json["start"],
    };
  },

  serialize(value: BifrostTimeseriesResponse): any {
    return {
      ...extraProperties(value, ["end", "metric", "points", "range", "start"]),
      end: value.end,
      metric: TimeseriesMetricSerializer.serialize(value.metric),
      points: value.points.map((item: any) =>
        BifrostTimeseriesPointDtoSerializer.serialize(item)
      ),
      range: MetricsRangeSerializer.serialize(value.range),
      start: value.start,
    };
  },
};
