// this file is @generated
import { extraProperties } from "../json.js";
/** Count of denials for a resource. */
export interface ResourceDenialCount {
  count: number;
  resourcePath: string;
}

/** Converts `ResourceDenialCount` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceDenialCountSerializer = {
  parse(json: any): ResourceDenialCount {
    return {
      ...extraProperties(json, ["count", "resource_path"]),
      count: json["count"],
      resourcePath: json["resource_path"],
    };
  },

  serialize(value: ResourceDenialCount): any {
    return {
      ...extraProperties(value, ["count", "resourcePath"]),
      count: value.count,
      resource_path: value.resourcePath,
    };
  },
};
