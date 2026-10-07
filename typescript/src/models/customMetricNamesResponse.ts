// this file is @generated
import { extraProperties } from "../json.js";
/** Metric names an app exposes on its own `spec.metrics` endpoint. */
export interface CustomMetricNamesResponse {
  /** Names with at least one sample in the range, sorted. */
  names: string[];
  range: string;
  resourceId: string;
}

/** Converts `CustomMetricNamesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomMetricNamesResponseSerializer = {
  parse(json: any): CustomMetricNamesResponse {
    return {
      ...extraProperties(json, ["names", "range", "resource_id"]),
      names: json["names"],
      range: json["range"],
      resourceId: json["resource_id"],
    };
  },

  serialize(value: CustomMetricNamesResponse): any {
    return {
      ...extraProperties(value, ["names", "range", "resourceId"]),
      names: value.names,
      range: value.range,
      resource_id: value.resourceId,
    };
  },
};
