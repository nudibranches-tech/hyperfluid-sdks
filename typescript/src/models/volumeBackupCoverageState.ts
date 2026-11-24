// this file is @generated
import { decodeString } from "../decode.js";

export const VolumeBackupCoverageState = {
  Covered: "Covered",
  Uncovered: "Uncovered",
} as const;
export type VolumeBackupCoverageState =
  (typeof VolumeBackupCoverageState)[keyof typeof VolumeBackupCoverageState];

/** Converts `VolumeBackupCoverageState` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupCoverageStateSerializer = {
  parse(json: any, path = "$"): VolumeBackupCoverageState {
    return decodeString(json, path) as VolumeBackupCoverageState;
  },

  serialize(value: VolumeBackupCoverageState | (string & {})): any {
    return value;
  },
};
