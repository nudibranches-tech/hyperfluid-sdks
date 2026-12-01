// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type MetricPanelDto, MetricPanelDtoSerializer } from "./metricPanelDto.js";

export interface ResourceMetricsResponse {
  /** End of the window read, unix seconds. */
  end: number;
  panels: MetricPanelDto[];
  /** The preset read (`1h`…), or `custom` for an explicit `from`/`to`. */
  range: string;
  resourceId: string;
  resourceType: string;
  /** Start of the window read, unix seconds. */
  start: number;
  stepSeconds: number;
}

/** Converts `ResourceMetricsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceMetricsResponseSerializer = {
  parse(json: any, path = "$"): ResourceMetricsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "end",
        "panels",
        "range",
        "resource_id",
        "resource_type",
        "start",
        "step_seconds",
      ]),
      end: decodeInteger(json["end"], path, "end"),
      panels: decodeList(
        json["panels"],
        path,
        "panels",
        (item: any, p: string, i: number) =>
          MetricPanelDtoSerializer.parse(item, decodePath(p, i))
      ),
      range: decodeString(json["range"], path, "range"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      resourceType: decodeString(json["resource_type"], path, "resource_type"),
      start: decodeInteger(json["start"], path, "start"),
      stepSeconds: decodeInteger(json["step_seconds"], path, "step_seconds"),
    };
  },

  serialize(value: ResourceMetricsResponse): any {
    return {
      ...extraProperties(value, [
        "end",
        "panels",
        "range",
        "resourceId",
        "resourceType",
        "start",
        "stepSeconds",
      ]),
      end: value.end,
      panels: value.panels.map((item: any) => MetricPanelDtoSerializer.serialize(item)),
      range: value.range,
      resource_id: value.resourceId,
      resource_type: value.resourceType,
      start: value.start,
      step_seconds: value.stepSeconds,
    };
  },
};
