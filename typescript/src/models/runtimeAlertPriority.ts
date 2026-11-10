// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Falco's `priority` field, ordered most to least severe — the same order
 * syslog/RFC 5424 uses, which is what Falco itself follows.
 */
export const RuntimeAlertPriority = {
  Emergency: "emergency",
  Alert: "alert",
  Critical: "critical",
  Error: "error",
  Warning: "warning",
  Notice: "notice",
  Informational: "informational",
  Debug: "debug",
} as const;
export type RuntimeAlertPriority =
  (typeof RuntimeAlertPriority)[keyof typeof RuntimeAlertPriority];

/** Converts `RuntimeAlertPriority` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuntimeAlertPrioritySerializer = {
  parse(json: any, path = "$"): RuntimeAlertPriority {
    return decodeString(json, path) as RuntimeAlertPriority;
  },

  serialize(value: RuntimeAlertPriority | (string & {})): any {
    return value;
  },
};
