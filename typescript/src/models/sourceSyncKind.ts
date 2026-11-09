// this file is @generated
import { decodeString } from "../decode.js";
/** What happened to a Git source. Only events are recorded, never every check. */
export const SourceSyncKind = {
  Applied: "applied",
  NoChange: "no_change",
  Failed: "failed",
  Recovered: "recovered",
  Warning: "warning",
  Available: "available",
  Attached: "attached",
  Edited: "edited",
  Detached: "detached",
} as const;
export type SourceSyncKind = (typeof SourceSyncKind)[keyof typeof SourceSyncKind];

/** Converts `SourceSyncKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const SourceSyncKindSerializer = {
  parse(json: any, path = "$"): SourceSyncKind {
    return decodeString(json, path) as SourceSyncKind;
  },

  serialize(value: SourceSyncKind | (string & {})): any {
    return value;
  },
};
