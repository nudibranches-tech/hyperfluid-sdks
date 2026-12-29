// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type McpCallCounts, McpCallCountsSerializer } from "./mcpCallCounts.js";
/** One point of the chart. A bucket without a call has none. */
export interface McpUsagePoint {
  counts: McpCallCounts;
  server?: string | null | undefined;
  start: Date;
}

/** Converts `McpUsagePoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpUsagePointSerializer = {
  parse(json: any, path = "$"): McpUsagePoint {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["counts", "server", "start"]),
      counts: McpCallCountsSerializer.parse(json["counts"], decodePath(path, "counts")),
      server:
        json["server"] != null
          ? decodeString(json["server"], path, "server")
          : json["server"],
      start: decodeDateTime(json["start"], path, "start"),
    };
  },

  serialize(value: McpUsagePoint): any {
    return {
      ...extraProperties(value, ["counts", "server", "start"]),
      counts: McpCallCountsSerializer.serialize(value.counts),
      server: value.server,
      start: value.start,
    };
  },
};
