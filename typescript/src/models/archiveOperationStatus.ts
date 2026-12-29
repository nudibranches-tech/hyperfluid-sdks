// this file is @generated
import { decodeString } from "../decode.js";

export const ArchiveOperationStatus = {
  Pending: "pending",
  Processing: "processing",
  Completed: "completed",
  Failed: "failed",
  Expired: "expired",
} as const;
export type ArchiveOperationStatus =
  (typeof ArchiveOperationStatus)[keyof typeof ArchiveOperationStatus];

/** Converts `ArchiveOperationStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveOperationStatusSerializer = {
  parse(json: any, path = "$"): ArchiveOperationStatus {
    return decodeString(json, path) as ArchiveOperationStatus;
  },

  serialize(value: ArchiveOperationStatus | (string & {})): any {
    return value;
  },
};
