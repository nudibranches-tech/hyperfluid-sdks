// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface HelmConversionRenderResponse {
  chartName: string;
  chartVersion: string;
  objects: number;
}

/** Converts `HelmConversionRenderResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRenderResponseSerializer = {
  parse(json: any, path = "$"): HelmConversionRenderResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["chart_name", "chart_version", "objects"]),
      chartName: decodeString(json["chart_name"], path, "chart_name"),
      chartVersion: decodeString(json["chart_version"], path, "chart_version"),
      objects: decodeInteger(json["objects"], path, "objects"),
    };
  },

  serialize(value: HelmConversionRenderResponse): any {
    return {
      ...extraProperties(value, ["chartName", "chartVersion", "objects"]),
      chart_name: value.chartName,
      chart_version: value.chartVersion,
      objects: value.objects,
    };
  },
};
