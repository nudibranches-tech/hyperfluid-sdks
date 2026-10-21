// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for an import started into a managed PostgreSQL instance.
 * The actor is the enclosing request's `oauth_id`.
 *
 * Identifies what was loaded and as whom; never the object's contents or a
 * presigned URL.
 */
export interface ManagedPostgresqlImportCreatedLog {
  bucketName: string;
  /** `none` or `gzip`. */
  compression: string;
  /** PostgreSQL role the import runs as. */
  dbUsername: string;
  /** `plain`, `custom` or `tar`. */
  format: string;
  importId: string;
  managedPostgresqlId: string;
  objectKey: string;
  /**
   * `<harbor_slug>/<managed_postgresql_id>/<import_id>`, the import's HRN
   * path, named `resource_id` so the audit-log API's existing
   * `event->'data'->>'resource_id'` filter reaches this event.
   */
  resourceId: string;
  sizeBytes: number;
  /** Database the import writes into. */
  targetDatabase: string;
}

/** Converts `ManagedPostgresqlImportCreatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportCreatedLogSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportCreatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "compression",
        "db_username",
        "format",
        "import_id",
        "managed_postgresql_id",
        "object_key",
        "resource_id",
        "size_bytes",
        "target_database",
      ]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      compression: decodeString(json["compression"], path, "compression"),
      dbUsername: decodeString(json["db_username"], path, "db_username"),
      format: decodeString(json["format"], path, "format"),
      importId: decodeString(json["import_id"], path, "import_id"),
      managedPostgresqlId: decodeString(
        json["managed_postgresql_id"],
        path,
        "managed_postgresql_id"
      ),
      objectKey: decodeString(json["object_key"], path, "object_key"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      sizeBytes: decodeInteger(json["size_bytes"], path, "size_bytes"),
      targetDatabase: decodeString(json["target_database"], path, "target_database"),
    };
  },

  serialize(value: ManagedPostgresqlImportCreatedLog): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "compression",
        "dbUsername",
        "format",
        "importId",
        "managedPostgresqlId",
        "objectKey",
        "resourceId",
        "sizeBytes",
        "targetDatabase",
      ]),
      bucket_name: value.bucketName,
      compression: value.compression,
      db_username: value.dbUsername,
      format: value.format,
      import_id: value.importId,
      managed_postgresql_id: value.managedPostgresqlId,
      object_key: value.objectKey,
      resource_id: value.resourceId,
      size_bytes: value.sizeBytes,
      target_database: value.targetDatabase,
    };
  },
};
