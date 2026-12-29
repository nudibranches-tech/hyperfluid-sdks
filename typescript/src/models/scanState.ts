// this file is @generated
import { decodeString } from "../decode.js";
/** Where the scan of an image stands. */
export const ScanState = {
  NeverScanned: "never_scanned",
  Queued: "queued",
  Scanning: "scanning",
  Fresh: "fresh",
  Stale: "stale",
  Failed: "failed",
} as const;
export type ScanState = (typeof ScanState)[keyof typeof ScanState];

/** Converts `ScanState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScanStateSerializer = {
  parse(json: any, path = "$"): ScanState {
    return decodeString(json, path) as ScanState;
  },

  serialize(value: ScanState | (string & {})): any {
    return value;
  },
};
