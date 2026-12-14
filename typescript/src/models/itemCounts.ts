// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** How many Spec items the version adds, rewrites and removes. */
export interface ItemCounts {
  added: number;
  modified: number;
  removed: number;
}

/** Converts `ItemCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const ItemCountsSerializer = {
  parse(json: any, path = "$"): ItemCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["added", "modified", "removed"]),
      added: decodeInteger(json["added"], path, "added"),
      modified: decodeInteger(json["modified"], path, "modified"),
      removed: decodeInteger(json["removed"], path, "removed"),
    };
  },

  serialize(value: ItemCounts): any {
    return {
      ...extraProperties(value, ["added", "modified", "removed"]),
      added: value.added,
      modified: value.modified,
      removed: value.removed,
    };
  },
};
