// this file is @generated
import { decodeString } from "../decode.js";
/** The state of a Build's capture. */
export const CaptureStatus = {
  Requested: "requested",
  Captured: "captured",
  Failed: "failed",
  Skipped: "skipped",
} as const;
export type CaptureStatus = (typeof CaptureStatus)[keyof typeof CaptureStatus];

/** Converts `CaptureStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const CaptureStatusSerializer = {
  parse(json: any, path = "$"): CaptureStatus {
    return decodeString(json, path) as CaptureStatus;
  },

  serialize(value: CaptureStatus | (string & {})): any {
    return value;
  },
};
