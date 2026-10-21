// this file is @generated
import { decodeString } from "../decode.js";
/** Why the dock's policy refuses a request. */
export const RefusalReason = {
  Grant: "grant",
  ReadOnly: "read_only",
  Exposure: "exposure",
  Sensitivity: "sensitivity",
  Labels: "labels",
  OfficeHours: "office_hours",
  Impersonation: "impersonation",
  Maintenance: "maintenance",
  AgentScope: "agent_scope",
} as const;
export type RefusalReason =
  | (typeof RefusalReason)[keyof typeof RefusalReason]
  | (string & {});

/** Converts `RefusalReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefusalReasonSerializer = {
  parse(json: any, path = "$"): RefusalReason {
    return decodeString(json, path);
  },

  serialize(value: RefusalReason): any {
    return value;
  },
};
