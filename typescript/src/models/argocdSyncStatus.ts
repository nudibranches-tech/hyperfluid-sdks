// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdSyncStatus = {
  Synced: "synced",
  OutOfSync: "out_of_sync",
  Unknown: "unknown",
} as const;
export type ArgocdSyncStatus = (typeof ArgocdSyncStatus)[keyof typeof ArgocdSyncStatus];

/** Converts `ArgocdSyncStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdSyncStatusSerializer = {
  parse(json: any, path = "$"): ArgocdSyncStatus {
    return decodeString(json, path) as ArgocdSyncStatus;
  },

  serialize(value: ArgocdSyncStatus | (string & {})): any {
    return value;
  },
};
