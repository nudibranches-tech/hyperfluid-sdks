// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Why a volume is not backed up, in the tenant's terms: every reason the platform has to fix
 * is `PausedByPlatform`, so no operator detail (classes, repositories) leaks.
 */
export const VolumeBackupUncoveredReason = {
  NotEnabled: "NotEnabled",
  DatabaseVolume: "DatabaseVolume",
  BlockVolume: "BlockVolume",
  PausedByPlatform: "PausedByPlatform",
  BackupTargetUnavailable: "BackupTargetUnavailable",
} as const;
export type VolumeBackupUncoveredReason =
  (typeof VolumeBackupUncoveredReason)[keyof typeof VolumeBackupUncoveredReason];

/** Converts `VolumeBackupUncoveredReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupUncoveredReasonSerializer = {
  parse(json: any, path = "$"): VolumeBackupUncoveredReason {
    return decodeString(json, path) as VolumeBackupUncoveredReason;
  },

  serialize(value: VolumeBackupUncoveredReason | (string & {})): any {
    return value;
  },
};
