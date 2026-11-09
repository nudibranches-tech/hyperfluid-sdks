// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type BifrostTopRowDto, BifrostTopRowDtoSerializer } from "./bifrostTopRowDto.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";
import { type TopDimension, TopDimensionSerializer } from "./topDimension.js";

export interface BifrostTopResponse {
  dimension: TopDimension | (string & {});
  end: number;
  range: MetricsRange | (string & {});
  rows: BifrostTopRowDto[];
  start: number;
}

/** Converts `BifrostTopResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostTopResponseSerializer = {
  parse(json: any, path = "$"): BifrostTopResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["dimension", "end", "range", "rows", "start"]),
      dimension: TopDimensionSerializer.parse(
        json["dimension"],
        decodePath(path, "dimension")
      ),
      end: decodeInteger(json["end"], path, "end"),
      range: MetricsRangeSerializer.parse(json["range"], decodePath(path, "range")),
      rows: decodeList(json["rows"], path, "rows", (item: any, p: string, i: number) =>
        BifrostTopRowDtoSerializer.parse(item, decodePath(p, i))
      ),
      start: decodeInteger(json["start"], path, "start"),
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
