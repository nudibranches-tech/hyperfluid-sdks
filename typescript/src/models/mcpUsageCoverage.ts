// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath } from "../decode.js";
import {
  type McpUsageFreshness,
  McpUsageFreshnessSerializer,
} from "./mcpUsageFreshness.js";
/**
 * The part of the period the numbers stand for. Outside of it nothing is known:
 * show no zero there.
 */
export interface McpUsageCoverage {
  countedFrom: Date;
  countedThrough: Date;
  freshness: McpUsageFreshness | (string & {});
}

/** Converts `McpUsageCoverage` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpUsageCoverageSerializer = {
  parse(json: any, path = "$"): McpUsageCoverage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["counted_from", "counted_through", "freshness"]),
      countedFrom: decodeDateTime(json["counted_from"], path, "counted_from"),
      countedThrough: decodeDateTime(json["counted_through"], path, "counted_through"),
      freshness: McpUsageFreshnessSerializer.parse(
        json["freshness"],
        decodePath(path, "freshness")
      ),
    };
  },

  serialize(value: McpUsageCoverage): any {
    return {
      ...extraProperties(value, ["countedFrom", "countedThrough", "freshness"]),
      counted_from: value.countedFrom,
      counted_through: value.countedThrough,
      freshness: McpUsageFreshnessSerializer.serialize(value.freshness),
    };
  },
};
