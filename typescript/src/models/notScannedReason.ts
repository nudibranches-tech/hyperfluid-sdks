// this file is @generated
import { decodeString } from "../decode.js";

export const NotScannedReason = {
  ImageNotPulled: "image_not_pulled",
  NeverScanned: "never_scanned",
  ScanPending: "scan_pending",
  ScanFailed: "scan_failed",
} as const;
export type NotScannedReason = (typeof NotScannedReason)[keyof typeof NotScannedReason];

/** Converts `NotScannedReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const NotScannedReasonSerializer = {
  parse(json: any, path = "$"): NotScannedReason {
    return decodeString(json, path) as NotScannedReason;
  },

  serialize(value: NotScannedReason | (string & {})): any {
    return value;
  },
};
