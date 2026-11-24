// this file is @generated
import { decodeString } from "../decode.js";

export const VolumeRestorePhase = {
  Pending: "Pending",
  SafetyBackup: "SafetyBackup",
  Restoring: "Restoring",
  Database: "Database",
  Binding: "Binding",
  Verifying: "Verifying",
  Completed: "Completed",
  Failed: "Failed",
} as const;
export type VolumeRestorePhase =
  (typeof VolumeRestorePhase)[keyof typeof VolumeRestorePhase];

/** Converts `VolumeRestorePhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeRestorePhaseSerializer = {
  parse(json: any, path = "$"): VolumeRestorePhase {
    return decodeString(json, path) as VolumeRestorePhase;
  },

  serialize(value: VolumeRestorePhase | (string & {})): any {
    return value;
  },
};
