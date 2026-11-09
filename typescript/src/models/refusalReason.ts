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
  AgentVerdict: "agent_verdict",
} as const;
export type RefusalReason = (typeof RefusalReason)[keyof typeof RefusalReason];

/** Converts `RefusalReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefusalReasonSerializer = {
  parse(json: any, path = "$"): RefusalReason {
    return decodeString(json, path) as RefusalReason;
  },

  serialize(value: RefusalReason | (string & {})): any {
    return value;
  },
};
