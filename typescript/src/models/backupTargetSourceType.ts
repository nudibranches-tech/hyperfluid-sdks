// this file is @generated
import { decodeString } from "../decode.js";
/** Where a backup target writes, as its creation named it. */
export const BackupTargetSourceType = {
  Internal: "internal",
  External: "external",
  Platform: "platform",
} as const;
export type BackupTargetSourceType =
  (typeof BackupTargetSourceType)[keyof typeof BackupTargetSourceType];

/** Converts `BackupTargetSourceType` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetSourceTypeSerializer = {
  parse(json: any, path = "$"): BackupTargetSourceType {
    return decodeString(json, path) as BackupTargetSourceType;
  },

  serialize(value: BackupTargetSourceType | (string & {})): any {
    return value;
  },
};
