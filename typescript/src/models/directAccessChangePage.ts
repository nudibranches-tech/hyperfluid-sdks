// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type DirectAccessChangeResponse,
  DirectAccessChangeResponseSerializer,
} from "./directAccessChangeResponse.js";
/** One page of the direct changes, newest first. */
export interface DirectAccessChangePage {
  changes: DirectAccessChangeResponse[];
  nextCursor?: string | null | undefined;
  /** Changes nobody acknowledged yet, over every page. */
  unacknowledged: number;
}

/** Converts `DirectAccessChangePage` values from (`parse`) and to (`serialize`) their JSON form. */
export const DirectAccessChangePageSerializer = {
  parse(json: any, path = "$"): DirectAccessChangePage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["changes", "next_cursor", "unacknowledged"]),
      changes: decodeList(
        json["changes"],
        path,
        "changes",
        (item: any, p: string, i: number) =>
          DirectAccessChangeResponseSerializer.parse(item, decodePath(p, i))
      ),
      nextCursor:
        json["next_cursor"] != null
          ? decodeString(json["next_cursor"], path, "next_cursor")
          : json["next_cursor"],
      unacknowledged: decodeInteger(json["unacknowledged"], path, "unacknowledged"),
    };
  },

  serialize(value: DirectAccessChangePage): any {
    return {
      ...extraProperties(value, ["changes", "nextCursor", "unacknowledged"]),
      changes: value.changes.map((item: any) =>
        DirectAccessChangeResponseSerializer.serialize(item)
      ),
      next_cursor: value.nextCursor,
      unacknowledged: value.unacknowledged,
    };
  },
};
