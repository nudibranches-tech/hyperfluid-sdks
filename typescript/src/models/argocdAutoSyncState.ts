// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdAutoSyncState = {
  Enabled: "enabled",
  Paused: "paused",
  Manual: "manual",
} as const;
export type ArgocdAutoSyncState =
  (typeof ArgocdAutoSyncState)[keyof typeof ArgocdAutoSyncState];

/** Converts `ArgocdAutoSyncState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdAutoSyncStateSerializer = {
  parse(json: any, path = "$"): ArgocdAutoSyncState {
    return decodeString(json, path) as ArgocdAutoSyncState;
  },

  serialize(value: ArgocdAutoSyncState | (string & {})): any {
    return value;
  },
};
