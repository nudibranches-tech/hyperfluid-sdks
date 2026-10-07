// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ManagedPostgresqlImportCompression,
  ManagedPostgresqlImportCompressionSerializer,
} from "./managedPostgresqlImportCompression.js";
import {
  type ManagedPostgresqlImportFormat,
  ManagedPostgresqlImportFormatSerializer,
} from "./managedPostgresqlImportFormat.js";

export interface CreateManagedPostgresqlImportCrdRequestBody {
  /** Bucket the file was staged in (one of the instance's harbor's). */
  bucketName: string;
  compression?: ManagedPostgresqlImportCompression | null | undefined;
  format: ManagedPostgresqlImportFormat;
  /**
   * The database user the import runs as. Must be a Ready `editor` of this
   * instance: every object the import creates is owned by that role.
   */
  managedPostgresqlUserId: string;
  /** The `object_key` prepare-upload returned. */
  objectKey: string;
}

/** Converts `CreateManagedPostgresqlImportCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateManagedPostgresqlImportCrdRequestBodySerializer = {
  parse(json: any): CreateManagedPostgresqlImportCrdRequestBody {
    return {
      ...extraProperties(json, [
        "bucket_name",
        "compression",
        "format",
        "managed_postgresql_user_id",
        "object_key",
      ]),
      bucketName: json["bucket_name"],
      compression:
        json["compression"] != null
          ? ManagedPostgresqlImportCompressionSerializer.parse(json["compression"])
          : json["compression"],
      format: ManagedPostgresqlImportFormatSerializer.parse(json["format"]),
      managedPostgresqlUserId: json["managed_postgresql_user_id"],
      objectKey: json["object_key"],
    };
  },

  serialize(value: CreateManagedPostgresqlImportCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "compression",
        "format",
        "managedPostgresqlUserId",
        "objectKey",
      ]),
      bucket_name: value.bucketName,
      compression:
        value.compression != null
          ? ManagedPostgresqlImportCompressionSerializer.serialize(value.compression)
          : value.compression,
      format: ManagedPostgresqlImportFormatSerializer.serialize(value.format),
      managed_postgresql_user_id: value.managedPostgresqlUserId,
      object_key: value.objectKey,
    };
  },
};
