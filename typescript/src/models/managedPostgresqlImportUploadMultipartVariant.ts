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
  parse(json: any, path = "$"): ManagedPostgresqlImportUploadMultipartVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["part_size", "part_urls", "upload_id", "upload_type"]),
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
