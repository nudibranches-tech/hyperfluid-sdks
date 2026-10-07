// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): UploadManagedPostgresqlImportResponse {
    return {
      ...extraProperties(json, [
        "bucket_name",
        "etag",
        "file_name",
        "object_key",
        "size_bytes",
      ]),
      bucketName: json["bucket_name"],
      etag: json["etag"],
      fileName: json["file_name"],
      objectKey: json["object_key"],
      sizeBytes: json["size_bytes"],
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
