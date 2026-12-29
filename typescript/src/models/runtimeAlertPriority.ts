// this file is @generated
import { decodeString } from "../decode.js";
/** Priority of a runtime alert, from the most to the least severe. */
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
