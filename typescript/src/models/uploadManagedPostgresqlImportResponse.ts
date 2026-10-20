// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface UploadManagedPostgresqlImportResponse {
  bucketName: string;
  /** ETag of the stored object. */
  etag?: string | null | undefined;
  /** The sanitised file name the key ends with. */
  fileName: string;
  /** Key to pass as `object_key` when creating the import. */
  objectKey: string;
  /** Bytes written, equal to the declared `size_bytes`. */
  sizeBytes: number;
}

/** Converts `UploadManagedPostgresqlImportResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const UploadManagedPostgresqlImportResponseSerializer = {
  parse(json: any, path = "$"): UploadManagedPostgresqlImportResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "etag",
        "file_name",
        "object_key",
        "size_bytes",
      ]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      etag:
        json["etag"] != null ? decodeString(json["etag"], path, "etag") : json["etag"],
      fileName: decodeString(json["file_name"], path, "file_name"),
      objectKey: decodeString(json["object_key"], path, "object_key"),
      sizeBytes: decodeInteger(json["size_bytes"], path, "size_bytes"),
    };
  },

  serialize(value: UploadManagedPostgresqlImportResponse): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "etag",
        "fileName",
        "objectKey",
        "sizeBytes",
      ]),
      bucket_name: value.bucketName,
      etag: value.etag,
      file_name: value.fileName,
      object_key: value.objectKey,
      size_bytes: value.sizeBytes,
    };
  },
};
