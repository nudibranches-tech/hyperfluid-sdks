// this file is @generated
import { extraProperties } from "../json.js";
import { type MultipartPartUrl, MultipartPartUrlSerializer } from "./multipartPartUrl.js";
/** Multipart upload for large files. */
export interface PrepareArchiveImportResponseMultipartVariant {
  bucket: string;
  filePath: string;
  key: string;
  partSize: number;
  partUrls: MultipartPartUrl[];
  uploadId: string;
  uploadType: "multipart";
}

/** Converts `PrepareArchiveImportResponseMultipartVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrepareArchiveImportResponseMultipartVariantSerializer = {
  parse(json: any): PrepareArchiveImportResponseMultipartVariant {
    return {
      ...extraProperties(json, [
        "bucket",
        "file_path",
        "key",
        "part_size",
        "part_urls",
        "upload_id",
        "upload_type",
      ]),
      bucket: json["bucket"],
      filePath: json["file_path"],
      key: json["key"],
      partSize: json["part_size"],
      partUrls: json["part_urls"].map((item: any) =>
        MultipartPartUrlSerializer.parse(item)
      ),
      uploadId: json["upload_id"],
      uploadType: json["upload_type"] ?? "multipart",
    };
  },

  serialize(value: PrepareArchiveImportResponseMultipartVariant): any {
    return {
      ...extraProperties(value, [
        "bucket",
        "filePath",
        "key",
        "partSize",
        "partUrls",
        "uploadId",
        "uploadType",
      ]),
      bucket: value.bucket,
      file_path: value.filePath,
      key: value.key,
      part_size: value.partSize,
      part_urls: value.partUrls.map((item: any) =>
        MultipartPartUrlSerializer.serialize(item)
      ),
      upload_id: value.uploadId,
      upload_type: value.uploadType ?? "multipart",
    };
  },
};
