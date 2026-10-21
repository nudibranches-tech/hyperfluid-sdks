// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Metric names an app exposes on its own `spec.metrics` endpoint. */
export interface CustomMetricNamesResponse {
  /** Names with at least one sample in the range, sorted. */
  names: string[];
  range: string;
  resourceId: string;
}

/** Converts `CustomMetricNamesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomMetricNamesResponseSerializer = {
  parse(json: any, path = "$"): CustomMetricNamesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["names", "range", "resource_id"]),
      names: decodeList(json["names"], path, "names", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      range: decodeString(json["range"], path, "range"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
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
