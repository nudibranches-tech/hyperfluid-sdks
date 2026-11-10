// this file is @generated
import { decodeString } from "../decode.js";

export const BackupTargetInstance = {
  Primary: "primary",
  PreferStandby: "preferStandby",
} as const;
export type BackupTargetInstance =
  (typeof BackupTargetInstance)[keyof typeof BackupTargetInstance];

/** Converts `BackupTargetInstance` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetInstanceSerializer = {
  parse(json: any, path = "$"): BackupTargetInstance {
    return decodeString(json, path) as BackupTargetInstance;
  },

  serialize(value: BackupTargetInstance | (string & {})): any {
    return value;
  },
};
