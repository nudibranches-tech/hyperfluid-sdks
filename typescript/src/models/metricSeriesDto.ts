// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type MetricPointDto, MetricPointDtoSerializer } from "./metricPointDto.js";

export interface MetricSeriesDto {
  label: string;
  points: MetricPointDto[];
}

/** Converts `MetricSeriesDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MetricSeriesDtoSerializer = {
  parse(json: any, path = "$"): MetricSeriesDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["label", "points"]),
      label: decodeString(json["label"], path, "label"),
      points: decodeList(
        json["points"],
        path,
        "points",
        (item: any, p: string, i: number) =>
          MetricPointDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: MetricSeriesDto): any {
    return {
      ...extraProperties(value, ["label", "points"]),
      label: value.label,
      points: value.points.map((item: any) => MetricPointDtoSerializer.serialize(item)),
    };
  },
};
