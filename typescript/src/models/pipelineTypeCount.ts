// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): PipelineTypeCount {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["count", "type"]),
      count: decodeInteger(json["count"], path, "count"),
      type: decodeString(json["type"], path, "type"),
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
