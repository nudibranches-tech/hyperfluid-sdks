// this file is @generated
import { decodeString } from "../decode.js";

export const McpUsageFreshness = {
  Current: "current",
  Late: "late",
} as const;
export type McpUsageFreshness =
  (typeof McpUsageFreshness)[keyof typeof McpUsageFreshness];

/** Converts `McpUsageFreshness` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpUsageFreshnessSerializer = {
  parse(json: any, path = "$"): McpUsageFreshness {
    return decodeString(json, path) as McpUsageFreshness;
  },

  serialize(value: McpUsageFreshness | (string & {})): any {
    return value;
  },
};
