// this file is @generated
import { decodeString } from "../decode.js";
/** What one part of a logs answer holds (ADR-0064 §4.1). */
export const PartStatus = {
  Ok: "ok",
  Skipped: "skipped",
  Failed: "failed",
  Timeout: "timeout",
  Busy: "busy",
} as const;
export type PartStatus = (typeof PartStatus)[keyof typeof PartStatus];

/** Converts `PartStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const PartStatusSerializer = {
  parse(json: any, path = "$"): PartStatus {
    return decodeString(json, path) as PartStatus;
  },

  serialize(value: PartStatus | (string & {})): any {
    return value;
  },
};
