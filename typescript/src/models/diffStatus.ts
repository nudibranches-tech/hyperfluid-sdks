// this file is @generated
import { decodeString } from "../decode.js";
/** How a screen-state at one width moved. */
export const DiffStatus = {
  Changed: "changed",
  Added: "added",
  Removed: "removed",
  Unchanged: "unchanged",
  NotCompared: "not_compared",
} as const;
export type DiffStatus = (typeof DiffStatus)[keyof typeof DiffStatus];

/** Converts `DiffStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const DiffStatusSerializer = {
  parse(json: any, path = "$"): DiffStatus {
    return decodeString(json, path) as DiffStatus;
  },

  serialize(value: DiffStatus | (string & {})): any {
    return value;
  },
};
