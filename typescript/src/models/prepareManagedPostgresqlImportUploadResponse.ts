// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type ManagedPostgresqlImportUpload,
  ManagedPostgresqlImportUploadSerializer,
} from "./managedPostgresqlImportUpload.js";

export interface PrepareManagedPostgresqlImportUploadResponse {
  bucketName: string;
  /** When the upload URLs stop working. */
  expiresAt: Date;
  /** The sanitised file name the key ends with. */
  fileName: string;
  /** Key to pass as `object_key` when creating the import. */
  objectKey: string;
  upload: ManagedPostgresqlImportUpload;
}

/** Converts `PrepareManagedPostgresqlImportUploadResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrepareManagedPostgresqlImportUploadResponseSerializer = {
  parse(json: any): PrepareManagedPostgresqlImportUploadResponse {
    return {
      ...extraProperties(json, [
        "bucket_name",
        "expires_at",
        "file_name",
        "object_key",
        "upload",
      ]),
      bucketName: json["bucket_name"],
      expiresAt: parseDateTime(json["expires_at"]),
      fileName: json["file_name"],
      objectKey: json["object_key"],
      upload: ManagedPostgresqlImportUploadSerializer.parse(json["upload"]),
    };
  },

  serialize(value: PrepareManagedPostgresqlImportUploadResponse): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "expiresAt",
        "fileName",
        "objectKey",
        "upload",
      ]),
      bucket_name: value.bucketName,
      expires_at: value.expiresAt,
      file_name: value.fileName,
      object_key: value.objectKey,
      upload: ManagedPostgresqlImportUploadSerializer.serialize(value.upload),
    };
  },
};
