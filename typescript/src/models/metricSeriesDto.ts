// this file is @generated
import { extraProperties } from "../json.js";
import { type MetricPointDto, MetricPointDtoSerializer } from "./metricPointDto.js";

export interface MetricSeriesDto {
  label: string;
  points: MetricPointDto[];
}

/** Converts `MetricSeriesDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MetricSeriesDtoSerializer = {
  parse(json: any): MetricSeriesDto {
    return {
      ...extraProperties(json, ["label", "points"]),
      label: json["label"],
      points: json["points"].map((item: any) => MetricPointDtoSerializer.parse(item)),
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
