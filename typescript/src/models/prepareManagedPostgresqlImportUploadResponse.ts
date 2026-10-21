// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): PrepareManagedPostgresqlImportUploadResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "expires_at",
        "file_name",
        "object_key",
        "upload",
      ]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      fileName: decodeString(json["file_name"], path, "file_name"),
      objectKey: decodeString(json["object_key"], path, "object_key"),
      upload: ManagedPostgresqlImportUploadSerializer.parse(
        json["upload"],
        decodePath(path, "upload")
      ),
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
