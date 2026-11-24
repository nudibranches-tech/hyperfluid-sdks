// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VolumeBackupSourceKind,
  VolumeBackupSourceKindSerializer,
} from "./volumeBackupSourceKind.js";
import {
  type VolumeRestoreMode,
  VolumeRestoreModeSerializer,
} from "./volumeRestoreMode.js";
/** `POST /volume-restores`. */
export interface CreateVolumeRestoreRequest {
  /**
   * The platform forge only, `InPlace`: its database comes back to the point's time with the
   * volume. The forge is stopped by the restore and started again after it.
   */
  alignDatabase?: boolean | undefined;
  /** The restore point to bring back. */
  backupName: string;
  consumerKind: VolumeBackupSourceKind;
  /** The app or workstation. `InPlace`: the app the point was taken from. */
  consumerName: string;
  mode: VolumeRestoreMode;
  /**
   * `InPlace` only: `false` skips the point taken before the volume is replaced. Omitted,
   * it is taken.
   */
  safetyBackup?: boolean | null | undefined;
  /**
   * An app's `NewClaim`: the name of the new persistence entry, whose volume is
   * `<app>-<volume_name>`. Ignored otherwise.
   */
  volumeName?: string | null | undefined;
}

/** Converts `CreateVolumeRestoreRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateVolumeRestoreRequestSerializer = {
  parse(json: any, path = "$"): CreateVolumeRestoreRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "align_database",
        "backup_name",
        "consumer_kind",
        "consumer_name",
        "mode",
        "safety_backup",
        "volume_name",
      ]),
      alignDatabase:
        json["align_database"] != null
          ? decodeBoolean(json["align_database"], path, "align_database")
          : undefined,
      backupName: decodeString(json["backup_name"], path, "backup_name"),
      consumerKind: VolumeBackupSourceKindSerializer.parse(
        json["consumer_kind"],
        decodePath(path, "consumer_kind")
      ),
      consumerName: decodeString(json["consumer_name"], path, "consumer_name"),
      mode: VolumeRestoreModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      safetyBackup:
        json["safety_backup"] != null
          ? decodeBoolean(json["safety_backup"], path, "safety_backup")
          : json["safety_backup"],
      volumeName:
        json["volume_name"] != null
          ? decodeString(json["volume_name"], path, "volume_name")
          : json["volume_name"],
    };
  },

  serialize(value: CreateVolumeRestoreRequest): any {
    return {
      ...extraProperties(value, [
        "alignDatabase",
        "backupName",
        "consumerKind",
        "consumerName",
        "mode",
        "safetyBackup",
        "volumeName",
      ]),
      align_database: value.alignDatabase,
      backup_name: value.backupName,
      consumer_kind: VolumeBackupSourceKindSerializer.serialize(value.consumerKind),
      consumer_name: value.consumerName,
      mode: VolumeRestoreModeSerializer.serialize(value.mode),
      safety_backup: value.safetyBackup,
      volume_name: value.volumeName,
    };
  },
};
