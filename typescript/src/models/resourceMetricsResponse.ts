// this file is @generated
import { extraProperties } from "../json.js";
import { type MetricPanelDto, MetricPanelDtoSerializer } from "./metricPanelDto.js";

export interface ResourceMetricsResponse {
  end: number;
  panels: MetricPanelDto[];
  range: string;
  resourceId: string;
  resourceType: string;
  start: number;
  stepSeconds: number;
}

/** Converts `ResourceMetricsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceMetricsResponseSerializer = {
  parse(json: any): ResourceMetricsResponse {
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
      end: json["end"],
      panels: json["panels"].map((item: any) => MetricPanelDtoSerializer.parse(item)),
      range: json["range"],
      resourceId: json["resource_id"],
      resourceType: json["resource_type"],
      start: json["start"],
      stepSeconds: json["step_seconds"],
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
