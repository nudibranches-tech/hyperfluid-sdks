// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type McpCallCounts, McpCallCountsSerializer } from "./mcpCallCounts.js";

export interface McpToolUsage {
  counts: McpCallCounts;
  server?: string | null | undefined;
  /** Absent for the calls refused before the tool was found among the approved ones. */
  tool?: string | null | undefined;
}

/** Converts `McpToolUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpToolUsageSerializer = {
  parse(json: any, path = "$"): McpToolUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["counts", "server", "tool"]),
      counts: McpCallCountsSerializer.parse(json["counts"], decodePath(path, "counts")),
      server:
        json["server"] != null
          ? decodeString(json["server"], path, "server")
          : json["server"],
      tool:
        json["tool"] != null ? decodeString(json["tool"], path, "tool") : json["tool"],
    };
  },

  serialize(value: McpToolUsage): any {
    return {
      ...extraProperties(value, ["counts", "server", "tool"]),
      counts: McpCallCountsSerializer.serialize(value.counts),
      server: value.server,
      tool: value.tool,
    };
  },
};
