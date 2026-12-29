// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Calls by how they ended. Refusals are in `calls`. */
export interface McpCallCounts {
  calls: number;
  /** The server returned an error, or could not be reached. */
  failed: number;
  /** Stopped by the gateway. */
  refused: number;
  succeeded: number;
  /** The tool may have run. */
  unknown: number;
}

/** Converts `McpCallCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCallCountsSerializer = {
  parse(json: any, path = "$"): McpCallCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["calls", "failed", "refused", "succeeded", "unknown"]),
      calls: decodeInteger(json["calls"], path, "calls"),
      failed: decodeInteger(json["failed"], path, "failed"),
      refused: decodeInteger(json["refused"], path, "refused"),
      succeeded: decodeInteger(json["succeeded"], path, "succeeded"),
      unknown: decodeInteger(json["unknown"], path, "unknown"),
    };
  },

  serialize(value: McpCallCounts): any {
    return {
      ...extraProperties(value, ["calls", "failed", "refused", "succeeded", "unknown"]),
      calls: value.calls,
      failed: value.failed,
      refused: value.refused,
      succeeded: value.succeeded,
      unknown: value.unknown,
    };
  },
};
