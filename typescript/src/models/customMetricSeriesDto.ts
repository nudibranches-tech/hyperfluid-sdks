// this file is @generated
import { extraProperties } from "../json.js";
import { type MetricPointDto, MetricPointDtoSerializer } from "./metricPointDto.js";
/**
 * One series of a custom-metrics query: a panel series (`label` + `points`)
 * plus the labels the store returned, for the legend.
 */
export interface CustomMetricSeriesDto {
  /** Legend text, without the platform's own scope labels. */
  label: string;
  /** Every label of the series (`__name__` included when present). */
  labels: { [key: string]: string };
  points: MetricPointDto[];
}

/** Converts `CustomMetricSeriesDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomMetricSeriesDtoSerializer = {
  parse(json: any): CustomMetricSeriesDto {
    return {
      ...extraProperties(json, ["label", "labels", "points"]),
      label: json["label"],
      labels: json["labels"],
      points: json["points"].map((item: any) => MetricPointDtoSerializer.parse(item)),
    };
  },

  serialize(value: CustomMetricSeriesDto): any {
    return {
      ...extraProperties(value, ["label", "labels", "points"]),
      label: value.label,
      labels: value.labels,
      points: value.points.map((item: any) => MetricPointDtoSerializer.serialize(item)),
    };
  },
};
