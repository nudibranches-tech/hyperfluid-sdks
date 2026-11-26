// this file is @generated
import { decodeString } from "../decode.js";
/** Why a restore point exists. */
export const VolumeBackupPointOrigin = {
  Scheduled: "Scheduled",
  Manual: "Manual",
  PreRestore: "PreRestore",
  Final: "Final",
  PreUpdate: "PreUpdate",
  Stopped: "Stopped",
} as const;
export type VolumeBackupPointOrigin =
  (typeof VolumeBackupPointOrigin)[keyof typeof VolumeBackupPointOrigin];

/** Converts `VolumeBackupPointOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupPointOriginSerializer = {
  parse(json: any, path = "$"): VolumeBackupPointOrigin {
    return decodeString(json, path) as VolumeBackupPointOrigin;
  },

  serialize(value: VolumeBackupPointOrigin | (string & {})): any {
    return value;
  },
};
