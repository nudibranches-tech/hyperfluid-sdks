// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): PrepareArchiveImportResponseMultipartVariant {
    decodeObject(json, path);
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
      bucket: decodeString(json["bucket"], path, "bucket"),
      filePath: decodeString(json["file_path"], path, "file_path"),
      key: decodeString(json["key"], path, "key"),
      partSize: decodeInteger(json["part_size"], path, "part_size"),
      partUrls: decodeList(
        json["part_urls"],
        path,
        "part_urls",
        (item: any, p: string, i: number) =>
          MultipartPartUrlSerializer.parse(item, decodePath(p, i))
      ),
      uploadId: decodeString(json["upload_id"], path, "upload_id"),
      uploadType:
        json["upload_type"] != null
          ? (decodeString(json["upload_type"], path, "upload_type") as "multipart")
          : "multipart",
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
