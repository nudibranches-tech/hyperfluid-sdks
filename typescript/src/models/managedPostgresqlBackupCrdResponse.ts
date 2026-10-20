// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ManagedPostgresqlBackupCrdResponse {
  backupId?: string | null | undefined;
  backupName?: string | null | undefined;
  clusterName: string;
  cnpgBackupName?: string | null | undefined;
  error?: string | null | undefined;
  method: string;
  phase?: string | null | undefined;
  startedAt?: string | null | undefined;
  stoppedAt?: string | null | undefined;
  target?: string | null | undefined;
}

/** Converts `ManagedPostgresqlBackupCrdResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlBackupCrdResponseSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlBackupCrdResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backup_id",
        "backup_name",
        "cluster_name",
        "cnpg_backup_name",
        "error",
        "method",
        "phase",
        "started_at",
        "stopped_at",
        "target",
      ]),
      backupId:
        json["backup_id"] != null
          ? decodeString(json["backup_id"], path, "backup_id")
          : json["backup_id"],
      backupName:
        json["backup_name"] != null
          ? decodeString(json["backup_name"], path, "backup_name")
          : json["backup_name"],
      clusterName: decodeString(json["cluster_name"], path, "cluster_name"),
      cnpgBackupName:
        json["cnpg_backup_name"] != null
          ? decodeString(json["cnpg_backup_name"], path, "cnpg_backup_name")
          : json["cnpg_backup_name"],
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      method: decodeString(json["method"], path, "method"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      startedAt:
        json["started_at"] != null
          ? decodeString(json["started_at"], path, "started_at")
          : json["started_at"],
      stoppedAt:
        json["stopped_at"] != null
          ? decodeString(json["stopped_at"], path, "stopped_at")
          : json["stopped_at"],
      target:
        json["target"] != null
          ? decodeString(json["target"], path, "target")
          : json["target"],
    };
  },

  serialize(value: ManagedPostgresqlBackupCrdResponse): any {
    return {
      ...extraProperties(value, [
        "backupId",
        "backupName",
        "clusterName",
        "cnpgBackupName",
        "error",
        "method",
        "phase",
        "startedAt",
        "stoppedAt",
        "target",
      ]),
      backup_id: value.backupId,
      backup_name: value.backupName,
      cluster_name: value.clusterName,
      cnpg_backup_name: value.cnpgBackupName,
      error: value.error,
      method: value.method,
      phase: value.phase,
      started_at: value.startedAt,
      stopped_at: value.stoppedAt,
      target: value.target,
    };
  },
};
