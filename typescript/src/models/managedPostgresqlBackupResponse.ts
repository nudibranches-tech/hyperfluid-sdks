// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type BackupOrigin, BackupOriginSerializer } from "./backupOrigin.js";

export interface ManagedPostgresqlBackupResponse {
  backupId?: string | null | undefined;
  backupName?: string | null | undefined;
  cnpgBackupName?: string | null | undefined;
  conditions?: unknown | undefined;
  createdAt: Date;
  error?: string | null | undefined;
  harborId: string;
  id: string;
  managedPostgresqlId: string;
  method: string;
  name: string;
  organizationId: string;
  origin: BackupOrigin;
  phase: string;
  scheduledBackupName?: string | null | undefined;
  sizeBytes?: number | null | undefined;
  slug: string;
  startedAt?: Date | null | undefined;
  stoppedAt?: Date | null | undefined;
  target?: string | null | undefined;
  updatedAt: Date;
}

/** Converts `ManagedPostgresqlBackupResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlBackupResponseSerializer = {
  parse(json: any): ManagedPostgresqlBackupResponse {
    return {
      ...extraProperties(json, [
        "backup_id",
        "backup_name",
        "cnpg_backup_name",
        "conditions",
        "created_at",
        "error",
        "harbor_id",
        "id",
        "managed_postgresql_id",
        "method",
        "name",
        "organization_id",
        "origin",
        "phase",
        "scheduled_backup_name",
        "size_bytes",
        "slug",
        "started_at",
        "stopped_at",
        "target",
        "updated_at",
      ]),
      backupId: json["backup_id"],
      backupName: json["backup_name"],
      cnpgBackupName: json["cnpg_backup_name"],
      conditions: json["conditions"],
      createdAt: parseDateTime(json["created_at"]),
      error: json["error"],
      harborId: json["harbor_id"],
      id: json["id"],
      managedPostgresqlId: json["managed_postgresql_id"],
      method: json["method"],
      name: json["name"],
      organizationId: json["organization_id"],
      origin: BackupOriginSerializer.parse(json["origin"]),
      phase: json["phase"],
      scheduledBackupName: json["scheduled_backup_name"],
      sizeBytes: json["size_bytes"],
      slug: json["slug"],
      startedAt:
        json["started_at"] != null
          ? parseDateTime(json["started_at"])
          : json["started_at"],
      stoppedAt:
        json["stopped_at"] != null
          ? parseDateTime(json["stopped_at"])
          : json["stopped_at"],
      target: json["target"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: ManagedPostgresqlBackupResponse): any {
    return {
      ...extraProperties(value, [
        "backupId",
        "backupName",
        "cnpgBackupName",
        "conditions",
        "createdAt",
        "error",
        "harborId",
        "id",
        "managedPostgresqlId",
        "method",
        "name",
        "organizationId",
        "origin",
        "phase",
        "scheduledBackupName",
        "sizeBytes",
        "slug",
        "startedAt",
        "stoppedAt",
        "target",
        "updatedAt",
      ]),
      backup_id: value.backupId,
      backup_name: value.backupName,
      cnpg_backup_name: value.cnpgBackupName,
      conditions: value.conditions,
      created_at: value.createdAt,
      error: value.error,
      harbor_id: value.harborId,
      id: value.id,
      managed_postgresql_id: value.managedPostgresqlId,
      method: value.method,
      name: value.name,
      organization_id: value.organizationId,
      origin: BackupOriginSerializer.serialize(value.origin),
      phase: value.phase,
      scheduled_backup_name: value.scheduledBackupName,
      size_bytes: value.sizeBytes,
      slug: value.slug,
      started_at: value.startedAt,
      stopped_at: value.stoppedAt,
      target: value.target,
      updated_at: value.updatedAt,
    };
  },
};
