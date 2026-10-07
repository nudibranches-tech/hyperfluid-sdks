// this file is @generated
/** A compacted SQL query (`query_traces`) or a single audited event (`access_events`). */
export const AuditEntryKind = {
  Query: "query",
  Event: "event",
} as const;
export type AuditEntryKind =
  | (typeof AuditEntryKind)[keyof typeof AuditEntryKind]
  | (string & {});

/** Converts `AuditEntryKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditEntryKindSerializer = {
  parse(json: any): AuditEntryKind {
    return json;
  },

  serialize(value: AuditEntryKind): any {
    return value;
  },
};
