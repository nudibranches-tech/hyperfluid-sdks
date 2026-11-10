// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  origin: BackupOrigin | (string & {});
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
  parse(json: any, path = "$"): ManagedPostgresqlBackupResponse {
    decodeObject(json, path);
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
      backupId:
        json["backup_id"] != null
          ? decodeString(json["backup_id"], path, "backup_id")
          : json["backup_id"],
      backupName:
        json["backup_name"] != null
          ? decodeString(json["backup_name"], path, "backup_name")
          : json["backup_name"],
      cnpgBackupName:
        json["cnpg_backup_name"] != null
          ? decodeString(json["cnpg_backup_name"], path, "cnpg_backup_name")
          : json["cnpg_backup_name"],
      conditions: json["conditions"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      managedPostgresqlId: decodeString(
        json["managed_postgresql_id"],
        path,
        "managed_postgresql_id"
      ),
      method: decodeString(json["method"], path, "method"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      origin: BackupOriginSerializer.parse(json["origin"], decodePath(path, "origin")),
      phase: decodeString(json["phase"], path, "phase"),
      scheduledBackupName:
        json["scheduled_backup_name"] != null
          ? decodeString(json["scheduled_backup_name"], path, "scheduled_backup_name")
          : json["scheduled_backup_name"],
      sizeBytes:
        json["size_bytes"] != null
          ? decodeInteger(json["size_bytes"], path, "size_bytes")
          : json["size_bytes"],
      slug: decodeString(json["slug"], path, "slug"),
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
      stoppedAt:
        json["stopped_at"] != null
          ? decodeDateTime(json["stopped_at"], path, "stopped_at")
          : json["stopped_at"],
      target:
        json["target"] != null
          ? decodeString(json["target"], path, "target")
          : json["target"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
