// this file is @generated
import { decodeString } from "../decode.js";
/** A compacted SQL query (`query_traces`) or a single audited event (`access_events`). */
export const AuditEntryKind = {
  Query: "query",
  Event: "event",
} as const;
export type AuditEntryKind = (typeof AuditEntryKind)[keyof typeof AuditEntryKind];

/** Converts `AuditEntryKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditEntryKindSerializer = {
  parse(json: any, path = "$"): AuditEntryKind {
    return decodeString(json, path) as AuditEntryKind;
  },

  serialize(value: AuditEntryKind | (string & {})): any {
    return value;
  },
};
