// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type BifrostTimeseriesPointDto,
  BifrostTimeseriesPointDtoSerializer,
} from "./bifrostTimeseriesPointDto.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";
import { type TimeseriesMetric, TimeseriesMetricSerializer } from "./timeseriesMetric.js";

export interface BifrostTimeseriesResponse {
  end: number;
  metric: TimeseriesMetric | (string & {});
  points: BifrostTimeseriesPointDto[];
  range: MetricsRange | (string & {});
  start: number;
}

/** Converts `BifrostTimeseriesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostTimeseriesResponseSerializer = {
  parse(json: any, path = "$"): BifrostTimeseriesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["end", "metric", "points", "range", "start"]),
      end: decodeInteger(json["end"], path, "end"),
      metric: TimeseriesMetricSerializer.parse(
        json["metric"],
        decodePath(path, "metric")
      ),
      points: decodeList(
        json["points"],
        path,
        "points",
        (item: any, p: string, i: number) =>
          BifrostTimeseriesPointDtoSerializer.parse(item, decodePath(p, i))
      ),
      range: MetricsRangeSerializer.parse(json["range"], decodePath(path, "range")),
      start: decodeInteger(json["start"], path, "start"),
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
