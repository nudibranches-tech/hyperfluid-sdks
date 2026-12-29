// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type McpServerCall, McpServerCallSerializer } from "./mcpServerCall.js";
import {
  type McpUsageFreshness,
  McpUsageFreshnessSerializer,
} from "./mcpUsageFreshness.js";
/** Recent calls of one server, newest first. */
export interface McpServerCallsView {
  calls: McpServerCall[];
  /** Calls made after may be missing. */
  completeThrough: Date;
  freshness: McpUsageFreshness | (string & {});
  /** Give it as `cursor` for the next page. Absent on the last one. */
  nextCursor?: string | null | undefined;
  /** Calls made before are not listed. */
  since: Date;
}

/** Converts `McpServerCallsView` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerCallsViewSerializer = {
  parse(json: any, path = "$"): McpServerCallsView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "calls",
        "complete_through",
        "freshness",
        "next_cursor",
        "since",
      ]),
      calls: decodeList(json["calls"], path, "calls", (item: any, p: string, i: number) =>
        McpServerCallSerializer.parse(item, decodePath(p, i))
      ),
      completeThrough: decodeDateTime(json["complete_through"], path, "complete_through"),
      freshness: McpUsageFreshnessSerializer.parse(
        json["freshness"],
        decodePath(path, "freshness")
      ),
      nextCursor:
        json["next_cursor"] != null
          ? decodeString(json["next_cursor"], path, "next_cursor")
          : json["next_cursor"],
      since: decodeDateTime(json["since"], path, "since"),
    };
  },

  serialize(value: McpServerCallsView): any {
    return {
      ...extraProperties(value, [
        "calls",
        "completeThrough",
        "freshness",
        "nextCursor",
        "since",
      ]),
      calls: value.calls.map((item: any) => McpServerCallSerializer.serialize(item)),
      complete_through: value.completeThrough,
      freshness: McpUsageFreshnessSerializer.serialize(value.freshness),
      next_cursor: value.nextCursor,
      since: value.since,
    };
  },
};
