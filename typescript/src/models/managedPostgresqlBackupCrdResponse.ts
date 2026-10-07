// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): ManagedPostgresqlBackupCrdResponse {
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
      backupId: json["backup_id"],
      backupName: json["backup_name"],
      clusterName: json["cluster_name"],
      cnpgBackupName: json["cnpg_backup_name"],
      error: json["error"],
      method: json["method"],
      phase: json["phase"],
      startedAt: json["started_at"],
      stoppedAt: json["stopped_at"],
      target: json["target"],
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
