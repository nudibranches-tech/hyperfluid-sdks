// this file is @generated
import { extraProperties } from "../json.js";

export interface AbortManagedPostgresqlImportUploadRequestBody {
  bucketName: string;
  /** The `object_key` prepare-upload returned. */
  objectKey: string;
  uploadId: string;
}

/** Converts `AbortManagedPostgresqlImportUploadRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AbortManagedPostgresqlImportUploadRequestBodySerializer = {
  parse(json: any): AbortManagedPostgresqlImportUploadRequestBody {
    return {
      ...extraProperties(json, ["bucket_name", "object_key", "upload_id"]),
      bucketName: json["bucket_name"],
      objectKey: json["object_key"],
      uploadId: json["upload_id"],
    };
  },

  serialize(value: AbortManagedPostgresqlImportUploadRequestBody): any {
    return {
      ...extraProperties(value, ["bucketName", "objectKey", "uploadId"]),
      bucket_name: value.bucketName,
      object_key: value.objectKey,
      upload_id: value.uploadId,
    };
  },
};
