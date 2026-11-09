// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Log severity filter (ADR-0020, Decision 3).
 *
 * Maps to a STATIC LogsQL clause (see `logsql::level_clause`) — it never
 * interpolates user text, so it adds zero injection surface. The mapping is a
 * case-insensitive prefix-token heuristic over the unstructured message text
 * (platform binaries do not emit structured levels — see the ADR non-goals),
 * so false positives (a line merely containing the word "error") are accepted.
 */
export const LogLevel = {
  Error: "error",
  Warn: "warn",
  Info: "info",
  Debug: "debug",
} as const;
export type LogLevel = (typeof LogLevel)[keyof typeof LogLevel];

/** Converts `LogLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogLevelSerializer = {
  parse(json: any, path = "$"): LogLevel {
    return decodeString(json, path) as LogLevel;
  },

  serialize(value: LogLevel | (string & {})): any {
    return value;
  },
};
