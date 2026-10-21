// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface PrepareManagedPostgresqlImportUploadRequestBody {
  /** One of the instance's harbor's buckets, where the file is staged. */
  bucketName: string;
  /**
   * Name of the file being uploaded. Sanitised server-side: the returned
   * `file_name` is what the object key actually carries.
   */
  fileName: string;
  /**
   * Exact size of the file in bytes (at most 2 GiB). Decides between a
   * single PUT and a multipart upload.
   */
  sizeBytes: number;
}

/** Converts `PrepareManagedPostgresqlImportUploadRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrepareManagedPostgresqlImportUploadRequestBodySerializer = {
  parse(json: any, path = "$"): PrepareManagedPostgresqlImportUploadRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket_name", "file_name", "size_bytes"]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      fileName: decodeString(json["file_name"], path, "file_name"),
      sizeBytes: decodeInteger(json["size_bytes"], path, "size_bytes"),
    };
  },

  serialize(value: PrepareManagedPostgresqlImportUploadRequestBody): any {
    return {
      ...extraProperties(value, ["bucketName", "fileName", "sizeBytes"]),
      bucket_name: value.bucketName,
      file_name: value.fileName,
      size_bytes: value.sizeBytes,
    };
  },
};
