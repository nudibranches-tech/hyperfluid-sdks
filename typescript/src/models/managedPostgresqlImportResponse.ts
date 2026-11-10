// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  compression: ManagedPostgresqlImportCompression | (string & {});
  conditions?: unknown | undefined;
  createdAt: Date;
  dbUsername: string;
  error?: string | null | undefined;
  /** Stable machine-readable failure code, for clients to translate. */
  errorCode?: string | null | undefined;
  etag?: string | null | undefined;
  fileName: string;
  format: ManagedPostgresqlImportFormat | (string & {});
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
  phase: ManagedPostgresqlImportPhase | (string & {});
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
  parse(json: any, path = "$"): ManagedPostgresqlImportResponse {
    decodeObject(json, path);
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
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      compression: ManagedPostgresqlImportCompressionSerializer.parse(
        json["compression"],
        decodePath(path, "compression")
      ),
      conditions: json["conditions"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dbUsername: decodeString(json["db_username"], path, "db_username"),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      errorCode:
        json["error_code"] != null
          ? decodeString(json["error_code"], path, "error_code")
          : json["error_code"],
      etag:
        json["etag"] != null ? decodeString(json["etag"], path, "etag") : json["etag"],
      fileName: decodeString(json["file_name"], path, "file_name"),
      format: ManagedPostgresqlImportFormatSerializer.parse(
        json["format"],
        decodePath(path, "format")
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      managedPostgresqlId: decodeString(
        json["managed_postgresql_id"],
        path,
        "managed_postgresql_id"
      ),
      managedPostgresqlUserId:
        json["managed_postgresql_user_id"] != null
          ? decodeString(
              json["managed_postgresql_user_id"],
              path,
              "managed_postgresql_user_id"
            )
          : json["managed_postgresql_user_id"],
      name: decodeString(json["name"], path, "name"),
      objectKey: decodeString(json["object_key"], path, "object_key"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase: ManagedPostgresqlImportPhaseSerializer.parse(
        json["phase"],
        decodePath(path, "phase")
      ),
      sizeBytes: decodeInteger(json["size_bytes"], path, "size_bytes"),
      slug: decodeString(json["slug"], path, "slug"),
      sourceDeletedAt:
        json["source_deleted_at"] != null
          ? decodeDateTime(json["source_deleted_at"], path, "source_deleted_at")
          : json["source_deleted_at"],
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
      stoppedAt:
        json["stopped_at"] != null
          ? decodeDateTime(json["stopped_at"], path, "stopped_at")
          : json["stopped_at"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
