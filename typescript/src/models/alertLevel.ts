// this file is @generated
import { decodeString } from "../decode.js";

export const AlertLevel = {
  Warning: "warning",
  Critical: "critical",
} as const;
export type AlertLevel = (typeof AlertLevel)[keyof typeof AlertLevel];

/** Converts `AlertLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const AlertLevelSerializer = {
  parse(json: any, path = "$"): AlertLevel {
    return decodeString(json, path) as AlertLevel;
  },

  serialize(value: AlertLevel | (string & {})): any {
    return value;
  },
};
