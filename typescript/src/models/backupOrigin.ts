// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether the backup was user-initiated or produced by a scheduled run that
 * the platform adopted.
 */
export const BackupOrigin = {
  Manual: "manual",
  Scheduled: "scheduled",
} as const;
export type BackupOrigin = (typeof BackupOrigin)[keyof typeof BackupOrigin];

/** Converts `BackupOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupOriginSerializer = {
  parse(json: any, path = "$"): BackupOrigin {
    return decodeString(json, path) as BackupOrigin;
  },

  serialize(value: BackupOrigin | (string & {})): any {
    return value;
  },
};
