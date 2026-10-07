// this file is @generated
import { extraProperties } from "../json.js";
/**
 * One pipeline type's share of the organization's pipelines, for the "types
 * in use" breakdown on the pipelines overview page.
 */
export interface PipelineTypeCount {
  /** Pipelines of this type, in the organization. */
  count: number;
  type: string;
}

/** Converts `PipelineTypeCount` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineTypeCountSerializer = {
  parse(json: any): PipelineTypeCount {
    return {
      ...extraProperties(json, ["count", "type"]),
      count: json["count"],
      type: json["type"],
    };
  },

  serialize(value: PipelineTypeCount): any {
    return {
      ...extraProperties(value, ["count", "type"]),
      count: value.count,
      type: value.type,
    };
  },
};
