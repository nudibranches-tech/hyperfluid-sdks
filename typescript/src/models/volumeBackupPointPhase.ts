// this file is @generated
import { decodeString } from "../decode.js";

export const VolumeBackupPointPhase = {
  Pending: "Pending",
  Snapshotting: "Snapshotting",
  Uploading: "Uploading",
  Completed: "Completed",
  Failed: "Failed",
  Expired: "Expired",
} as const;
export type VolumeBackupPointPhase =
  (typeof VolumeBackupPointPhase)[keyof typeof VolumeBackupPointPhase];

/** Converts `VolumeBackupPointPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupPointPhaseSerializer = {
  parse(json: any, path = "$"): VolumeBackupPointPhase {
    return decodeString(json, path) as VolumeBackupPointPhase;
  },

  serialize(value: VolumeBackupPointPhase | (string & {})): any {
    return value;
  },
};
