// this file is @generated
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
  | (typeof RuntimeAlertPriority)[keyof typeof RuntimeAlertPriority]
  | (string & {});

/** Converts `RuntimeAlertPriority` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuntimeAlertPrioritySerializer = {
  parse(json: any): RuntimeAlertPriority {
    return json;
  },

  serialize(value: RuntimeAlertPriority): any {
    return value;
  },
};
