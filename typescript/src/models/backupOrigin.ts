// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether the backup was user-initiated or produced by a scheduled run that
 * the operator adopted. Mirrored into the DB column `origin` (VARCHAR(16)
 * with a CHECK constraint on the same vocabulary) and into the OpenAPI spec
 * as an `enum`, so every consumer (operator via progenitor, frontend via
 * hey-api, SDK users) sees the same closed set.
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
