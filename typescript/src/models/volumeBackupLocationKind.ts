// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Where points are kept: the environment's own object storage, the platform's external
 * backup target, or the backup target the app or workstation picked.
 */
export const VolumeBackupLocationKind = {
  InCluster: "InCluster",
  External: "External",
  Target: "Target",
} as const;
export type VolumeBackupLocationKind =
  (typeof VolumeBackupLocationKind)[keyof typeof VolumeBackupLocationKind];

/** Converts `VolumeBackupLocationKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupLocationKindSerializer = {
  parse(json: any, path = "$"): VolumeBackupLocationKind {
    return decodeString(json, path) as VolumeBackupLocationKind;
  },

  serialize(value: VolumeBackupLocationKind | (string & {})): any {
    return value;
  },
};
