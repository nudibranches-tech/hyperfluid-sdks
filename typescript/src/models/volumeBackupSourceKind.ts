// this file is @generated
import { decodeString } from "../decode.js";
/** What a volume belongs to. */
export const VolumeBackupSourceKind = {
  ContainerApp: "ContainerApp",
  DevWorkstation: "DevWorkstation",
  ComputeDock: "ComputeDock",
  HfVirtualMachine: "HfVirtualMachine",
  HfVolume: "HfVolume",
} as const;
export type VolumeBackupSourceKind =
  (typeof VolumeBackupSourceKind)[keyof typeof VolumeBackupSourceKind];

/** Converts `VolumeBackupSourceKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupSourceKindSerializer = {
  parse(json: any, path = "$"): VolumeBackupSourceKind {
    return decodeString(json, path) as VolumeBackupSourceKind;
  },

  serialize(value: VolumeBackupSourceKind | (string & {})): any {
    return value;
  },
};
