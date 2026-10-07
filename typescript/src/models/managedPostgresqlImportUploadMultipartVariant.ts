// this file is @generated
import { extraProperties } from "../json.js";
import { type MultipartPartUrl, MultipartPartUrlSerializer } from "./multipartPartUrl.js";
/**
 * `PUT` each `part_size` slice to its part URL, then call
 * complete-multipart with the returned ETags (or abort-multipart).
 */
export interface ManagedPostgresqlImportUploadMultipartVariant {
  partSize: number;
  partUrls: MultipartPartUrl[];
  uploadId: string;
  uploadType: "multipart";
}

/** Converts `ManagedPostgresqlImportUploadMultipartVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportUploadMultipartVariantSerializer = {
  parse(json: any): ManagedPostgresqlImportUploadMultipartVariant {
    return {
      ...extraProperties(json, ["part_size", "part_urls", "upload_id", "upload_type"]),
      partSize: json["part_size"],
      partUrls: json["part_urls"].map((item: any) =>
        MultipartPartUrlSerializer.parse(item)
      ),
      uploadId: json["upload_id"],
      uploadType: json["upload_type"] ?? "multipart",
    };
  },

  serialize(value: ManagedPostgresqlImportUploadMultipartVariant): any {
    return {
      ...extraProperties(value, ["partSize", "partUrls", "uploadId", "uploadType"]),
      part_size: value.partSize,
      part_urls: value.partUrls.map((item: any) =>
        MultipartPartUrlSerializer.serialize(item)
      ),
      upload_id: value.uploadId,
      upload_type: value.uploadType ?? "multipart",
    };
  },
};
