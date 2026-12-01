// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type BifrostTimeseriesPointDto,
  BifrostTimeseriesPointDtoSerializer,
} from "./bifrostTimeseriesPointDto.js";
import { type TimeseriesMetric, TimeseriesMetricSerializer } from "./timeseriesMetric.js";

export interface BifrostTimeseriesResponse {
  /** Seconds one point covers: each `ts` is the start of a bucket this long. */
  bucketSeconds: number;
  end: number;
  metric: TimeseriesMetric | (string & {});
  points: BifrostTimeseriesPointDto[];
  /** The preset read (`1h`…), or `custom` for an explicit `from`/`to`. */
  range: string;
  start: number;
}

/** Converts `BifrostTimeseriesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostTimeseriesResponseSerializer = {
  parse(json: any, path = "$"): BifrostTimeseriesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_seconds",
        "end",
        "metric",
        "points",
        "range",
        "start",
      ]),
      bucketSeconds: decodeInteger(json["bucket_seconds"], path, "bucket_seconds"),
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
      range: decodeString(json["range"], path, "range"),
      start: decodeInteger(json["start"], path, "start"),
    };
  },

  serialize(value: BifrostTimeseriesResponse): any {
    return {
      ...extraProperties(value, [
        "bucketSeconds",
        "end",
        "metric",
        "points",
        "range",
        "start",
      ]),
      bucket_seconds: value.bucketSeconds,
      end: value.end,
      metric: TimeseriesMetricSerializer.serialize(value.metric),
      points: value.points.map((item: any) =>
        BifrostTimeseriesPointDtoSerializer.serialize(item)
      ),
      range: value.range,
      start: value.start,
    };
  },
};
