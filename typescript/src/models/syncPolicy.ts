// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether a check rolls a changed entry out on its own (Argo CD's automated
 * vs manual sync). Absent means `auto`.
 */
export const SyncPolicy = {
  Auto: "auto",
  Manual: "manual",
} as const;
export type SyncPolicy = (typeof SyncPolicy)[keyof typeof SyncPolicy];

/** Converts `SyncPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const SyncPolicySerializer = {
  parse(json: any, path = "$"): SyncPolicy {
    return decodeString(json, path) as SyncPolicy;
  },

  serialize(value: SyncPolicy | (string & {})): any {
    return value;
  },
};
