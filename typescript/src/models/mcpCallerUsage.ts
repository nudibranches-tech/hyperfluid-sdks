// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type McpCallCounts, McpCallCountsSerializer } from "./mcpCallCounts.js";
import { type McpCaller, McpCallerSerializer } from "./mcpCaller.js";

export interface McpCallerUsage {
  caller: McpCaller;
  counts: McpCallCounts;
}

/** Converts `McpCallerUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCallerUsageSerializer = {
  parse(json: any, path = "$"): McpCallerUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["caller", "counts"]),
      caller: McpCallerSerializer.parse(json["caller"], decodePath(path, "caller")),
      counts: McpCallCountsSerializer.parse(json["counts"], decodePath(path, "counts")),
    };
  },

  serialize(value: McpCallerUsage): any {
    return {
      ...extraProperties(value, ["caller", "counts"]),
      caller: McpCallerSerializer.serialize(value.caller),
      counts: McpCallCountsSerializer.serialize(value.counts),
    };
  },
};
