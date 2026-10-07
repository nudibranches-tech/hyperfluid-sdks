// this file is @generated
import { extraProperties } from "../json.js";
import { type BifrostTopRowDto, BifrostTopRowDtoSerializer } from "./bifrostTopRowDto.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";
import { type TopDimension, TopDimensionSerializer } from "./topDimension.js";

export interface BifrostTopResponse {
  dimension: TopDimension;
  end: number;
  range: MetricsRange;
  rows: BifrostTopRowDto[];
  start: number;
}

/** Converts `BifrostTopResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostTopResponseSerializer = {
  parse(json: any): BifrostTopResponse {
    return {
      ...extraProperties(json, ["dimension", "end", "range", "rows", "start"]),
      dimension: TopDimensionSerializer.parse(json["dimension"]),
      end: json["end"],
      range: MetricsRangeSerializer.parse(json["range"]),
      rows: json["rows"].map((item: any) => BifrostTopRowDtoSerializer.parse(item)),
      start: json["start"],
    };
  },

  serialize(value: BifrostTopResponse): any {
    return {
      ...extraProperties(value, ["dimension", "end", "range", "rows", "start"]),
      dimension: TopDimensionSerializer.serialize(value.dimension),
      end: value.end,
      range: MetricsRangeSerializer.serialize(value.range),
      rows: value.rows.map((item: any) => BifrostTopRowDtoSerializer.serialize(item)),
      start: value.start,
    };
  },
};
