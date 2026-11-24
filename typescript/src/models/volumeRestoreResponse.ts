// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type VolumeBackupSourceKind,
  VolumeBackupSourceKindSerializer,
} from "./volumeBackupSourceKind.js";
import {
  type VolumeRestoreMode,
  VolumeRestoreModeSerializer,
} from "./volumeRestoreMode.js";
import {
  type VolumeRestorePhase,
  VolumeRestorePhaseSerializer,
} from "./volumeRestorePhase.js";
/** One restore. */
export interface VolumeRestoreResponse {
  /** The restore point it brings back. */
  backupName: string;
  /** The volume (`PersistentVolumeClaim`) it creates or replaces. */
  claimName: string;
  completedAt?: Date | null | undefined;
  consumerKind: VolumeBackupSourceKind | (string & {});
  consumerName: string;
  createdAt?: Date | null | undefined;
  /** The forge: its database, brought back with the volume. */
  databaseName?: string | null | undefined;
  /** The forge: the instant the volume and the database come back to. */
  databaseTarget?: Date | null | undefined;
  /** Why a failed restore failed, in plain words. */
  error?: string | null | undefined;
  /**
   * The restore failed after the old volume was deleted: the volume stays held, and
   * `DELETE /volume-restores/{name}` releases it to start with an empty volume.
   */
  holdRetained: boolean;
  /** The restore is not finished yet. */
  inFlight: boolean;
  mode: VolumeRestoreMode | (string & {});
  /** The restore's name, unique in its environment. */
  name: string;
  phase?: (VolumeRestorePhase | (string & {})) | null | undefined;
  /** The point taken of the volume before an `InPlace` restore replaced it. */
  safetyBackupName?: string | null | undefined;
  /** The forge: what the check found when it did not pass. */
  verification?: string | null | undefined;
  /** The forge: whether `forgejo doctor` and `git fsck` passed; `null` until checked. */
  verified?: boolean | null | undefined;
  /** A workstation's restore: only the user who asked sees it. */
  workspace: boolean;
}

/** Converts `VolumeRestoreResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeRestoreResponseSerializer = {
  parse(json: any, path = "$"): VolumeRestoreResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backup_name",
        "claim_name",
        "completed_at",
        "consumer_kind",
        "consumer_name",
        "created_at",
        "database_name",
        "database_target",
        "error",
        "hold_retained",
        "in_flight",
        "mode",
        "name",
        "phase",
        "safety_backup_name",
        "verification",
        "verified",
        "workspace",
      ]),
      backupName: decodeString(json["backup_name"], path, "backup_name"),
      claimName: decodeString(json["claim_name"], path, "claim_name"),
      completedAt:
        json["completed_at"] != null
          ? decodeDateTime(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      consumerKind: VolumeBackupSourceKindSerializer.parse(
        json["consumer_kind"],
        decodePath(path, "consumer_kind")
      ),
      consumerName: decodeString(json["consumer_name"], path, "consumer_name"),
      createdAt:
        json["created_at"] != null
          ? decodeDateTime(json["created_at"], path, "created_at")
          : json["created_at"],
      databaseName:
        json["database_name"] != null
          ? decodeString(json["database_name"], path, "database_name")
          : json["database_name"],
      databaseTarget:
        json["database_target"] != null
          ? decodeDateTime(json["database_target"], path, "database_target")
          : json["database_target"],
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      holdRetained: decodeBoolean(json["hold_retained"], path, "hold_retained"),
      inFlight: decodeBoolean(json["in_flight"], path, "in_flight"),
      mode: VolumeRestoreModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      name: decodeString(json["name"], path, "name"),
      phase:
        json["phase"] != null
          ? VolumeRestorePhaseSerializer.parse(json["phase"], decodePath(path, "phase"))
          : json["phase"],
      safetyBackupName:
        json["safety_backup_name"] != null
          ? decodeString(json["safety_backup_name"], path, "safety_backup_name")
          : json["safety_backup_name"],
      verification:
        json["verification"] != null
          ? decodeString(json["verification"], path, "verification")
          : json["verification"],
      verified:
        json["verified"] != null
          ? decodeBoolean(json["verified"], path, "verified")
          : json["verified"],
      workspace: decodeBoolean(json["workspace"], path, "workspace"),
    };
  },

  serialize(value: VolumeRestoreResponse): any {
    return {
      ...extraProperties(value, [
        "backupName",
        "claimName",
        "completedAt",
        "consumerKind",
        "consumerName",
        "createdAt",
        "databaseName",
        "databaseTarget",
        "error",
        "holdRetained",
        "inFlight",
        "mode",
        "name",
        "phase",
        "safetyBackupName",
        "verification",
        "verified",
        "workspace",
      ]),
      backup_name: value.backupName,
      claim_name: value.claimName,
      completed_at: value.completedAt,
      consumer_kind: VolumeBackupSourceKindSerializer.serialize(value.consumerKind),
      consumer_name: value.consumerName,
      created_at: value.createdAt,
      database_name: value.databaseName,
      database_target: value.databaseTarget,
      error: value.error,
      hold_retained: value.holdRetained,
      in_flight: value.inFlight,
      mode: VolumeRestoreModeSerializer.serialize(value.mode),
      name: value.name,
      phase:
        value.phase != null
          ? VolumeRestorePhaseSerializer.serialize(value.phase)
          : value.phase,
      safety_backup_name: value.safetyBackupName,
      verification: value.verification,
      verified: value.verified,
      workspace: value.workspace,
    };
  },
};
