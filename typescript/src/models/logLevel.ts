// this file is @generated
import { decodeString } from "../decode.js";
/** Log severity filter. */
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
