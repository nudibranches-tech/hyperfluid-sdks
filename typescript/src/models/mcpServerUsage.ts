// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type McpCallCounts, McpCallCountsSerializer } from "./mcpCallCounts.js";

export interface McpServerUsage {
  counts: McpCallCounts;
  /** Absent for the calls refused before the server was known. */
  server?: string | null | undefined;
}

/** Converts `McpServerUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerUsageSerializer = {
  parse(json: any, path = "$"): McpServerUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["counts", "server"]),
      counts: McpCallCountsSerializer.parse(json["counts"], decodePath(path, "counts")),
      server:
        json["server"] != null
          ? decodeString(json["server"], path, "server")
          : json["server"],
    };
  },

  serialize(value: McpServerUsage): any {
    return {
      ...extraProperties(value, ["counts", "server"]),
      counts: McpCallCountsSerializer.serialize(value.counts),
      server: value.server,
    };
  },
};
