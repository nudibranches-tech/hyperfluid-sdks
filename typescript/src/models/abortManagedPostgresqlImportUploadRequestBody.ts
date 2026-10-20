// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AbortManagedPostgresqlImportUploadRequestBody {
  bucketName: string;
  /** The `object_key` prepare-upload returned. */
  objectKey: string;
  uploadId: string;
}

/** Converts `AbortManagedPostgresqlImportUploadRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AbortManagedPostgresqlImportUploadRequestBodySerializer = {
  parse(json: any, path = "$"): AbortManagedPostgresqlImportUploadRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket_name", "object_key", "upload_id"]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      objectKey: decodeString(json["object_key"], path, "object_key"),
      uploadId: decodeString(json["upload_id"], path, "upload_id"),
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
