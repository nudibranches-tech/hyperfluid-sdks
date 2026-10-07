// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type ManagedPostgresqlImportCompression,
  ManagedPostgresqlImportCompressionSerializer,
} from "./managedPostgresqlImportCompression.js";
import {
  type ManagedPostgresqlImportFormat,
  ManagedPostgresqlImportFormatSerializer,
} from "./managedPostgresqlImportFormat.js";
import {
  type ManagedPostgresqlImportPhase,
  ManagedPostgresqlImportPhaseSerializer,
} from "./managedPostgresqlImportPhase.js";

export interface ManagedPostgresqlImportResponse {
  bucketName: string;
  compression: ManagedPostgresqlImportCompression;
  conditions?: unknown | undefined;
  createdAt: Date;
  dbUsername: string;
  error?: string | null | undefined;
  /** Stable machine-readable failure code, for clients to translate. */
  errorCode?: string | null | undefined;
  etag?: string | null | undefined;
  fileName: string;
  format: ManagedPostgresqlImportFormat;
  harborId: string;
  id: string;
  managedPostgresqlId: string;
  /**
   * The `ManagedPostgreSQLUser` the import runs as; null once that user
   * has been deleted (`db_username` still names the role).
   */
  managedPostgresqlUserId?: string | null | undefined;
  name: string;
  objectKey: string;
  organizationId: string;
  phase: ManagedPostgresqlImportPhase;
  sizeBytes: number;
  slug: string;
  /** When the staged object was removed from the bucket. */
  sourceDeletedAt?: Date | null | undefined;
  startedAt?: Date | null | undefined;
  stoppedAt?: Date | null | undefined;
  updatedAt: Date;
}

/** Converts `ManagedPostgresqlImportResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportResponseSerializer = {
  parse(json: any): ManagedPostgresqlImportResponse {
    return {
      ...extraProperties(json, [
        "bucket_name",
        "compression",
        "conditions",
        "created_at",
        "db_username",
        "error",
        "error_code",
        "etag",
        "file_name",
        "format",
        "harbor_id",
        "id",
        "managed_postgresql_id",
        "managed_postgresql_user_id",
        "name",
        "object_key",
        "organization_id",
        "phase",
        "size_bytes",
        "slug",
        "source_deleted_at",
        "started_at",
        "stopped_at",
        "updated_at",
      ]),
      bucketName: json["bucket_name"],
      compression: ManagedPostgresqlImportCompressionSerializer.parse(
        json["compression"]
      ),
      conditions: json["conditions"],
      createdAt: parseDateTime(json["created_at"]),
      dbUsername: json["db_username"],
      error: json["error"],
      errorCode: json["error_code"],
      etag: json["etag"],
      fileName: json["file_name"],
      format: ManagedPostgresqlImportFormatSerializer.parse(json["format"]),
      harborId: json["harbor_id"],
      id: json["id"],
      managedPostgresqlId: json["managed_postgresql_id"],
      managedPostgresqlUserId: json["managed_postgresql_user_id"],
      name: json["name"],
      objectKey: json["object_key"],
      organizationId: json["organization_id"],
      phase: ManagedPostgresqlImportPhaseSerializer.parse(json["phase"]),
      sizeBytes: json["size_bytes"],
      slug: json["slug"],
      sourceDeletedAt:
        json["source_deleted_at"] != null
          ? parseDateTime(json["source_deleted_at"])
          : json["source_deleted_at"],
      startedAt:
        json["started_at"] != null
          ? parseDateTime(json["started_at"])
          : json["started_at"],
      stoppedAt:
        json["stopped_at"] != null
          ? parseDateTime(json["stopped_at"])
          : json["stopped_at"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: ManagedPostgresqlImportResponse): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "compression",
        "conditions",
        "createdAt",
        "dbUsername",
        "error",
        "errorCode",
        "etag",
        "fileName",
        "format",
        "harborId",
        "id",
        "managedPostgresqlId",
        "managedPostgresqlUserId",
        "name",
        "objectKey",
        "organizationId",
        "phase",
        "sizeBytes",
        "slug",
        "sourceDeletedAt",
        "startedAt",
        "stoppedAt",
        "updatedAt",
      ]),
      bucket_name: value.bucketName,
      compression: ManagedPostgresqlImportCompressionSerializer.serialize(
        value.compression
      ),
      conditions: value.conditions,
      created_at: value.createdAt,
      db_username: value.dbUsername,
      error: value.error,
      error_code: value.errorCode,
      etag: value.etag,
      file_name: value.fileName,
      format: ManagedPostgresqlImportFormatSerializer.serialize(value.format),
      harbor_id: value.harborId,
      id: value.id,
      managed_postgresql_id: value.managedPostgresqlId,
      managed_postgresql_user_id: value.managedPostgresqlUserId,
      name: value.name,
      object_key: value.objectKey,
      organization_id: value.organizationId,
      phase: ManagedPostgresqlImportPhaseSerializer.serialize(value.phase),
      size_bytes: value.sizeBytes,
      slug: value.slug,
      source_deleted_at: value.sourceDeletedAt,
      started_at: value.startedAt,
      stopped_at: value.stoppedAt,
      updated_at: value.updatedAt,
    };
  },
};
