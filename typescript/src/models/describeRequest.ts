// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type DescribeArea, DescribeAreaSerializer } from "./describeArea.js";
/** `POST …/products/{id}/describe`: which drift chip asked (it only filters the page). */
export interface DescribeRequest {
  area?: DescribeArea | null | undefined;
}

/** Converts `DescribeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeRequestSerializer = {
  parse(json: any, path = "$"): DescribeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["area"]),
      area:
        json["area"] != null
          ? DescribeAreaSerializer.parse(json["area"], decodePath(path, "area"))
          : json["area"],
    };
  },

  serialize(value: DescribeRequest): any {
    return {
      ...extraProperties(value, ["area"]),
      area:
        value.area != null ? DescribeAreaSerializer.serialize(value.area) : value.area,
    };
  },
};
