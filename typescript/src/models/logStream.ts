// this file is @generated
import { decodeString } from "../decode.js";
/** CRI log stream a line was emitted on. */
export const LogStream = {
  Stdout: "stdout",
  Stderr: "stderr",
} as const;
export type LogStream = (typeof LogStream)[keyof typeof LogStream];

/** Converts `LogStream` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogStreamSerializer = {
  parse(json: any, path = "$"): LogStream {
    return decodeString(json, path) as LogStream;
  },

  serialize(value: LogStream | (string & {})): any {
    return value;
  },
};
