// this file is @generated
import { decodeString } from "../decode.js";

export const BackupPolicy = {
  Automated: "automated",
  Manual: "manual",
} as const;
export type BackupPolicy = (typeof BackupPolicy)[keyof typeof BackupPolicy];

/** Converts `BackupPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupPolicySerializer = {
  parse(json: any, path = "$"): BackupPolicy {
    return decodeString(json, path) as BackupPolicy;
  },

  serialize(value: BackupPolicy | (string & {})): any {
    return value;
  },
};
