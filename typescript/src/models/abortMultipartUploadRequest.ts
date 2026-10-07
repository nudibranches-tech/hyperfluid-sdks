// this file is @generated
import { extraProperties } from "../json.js";

export interface AbortMultipartUploadRequest {
  bucket: string;
  key: string;
  uploadId: string;
}

/** Converts `AbortMultipartUploadRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AbortMultipartUploadRequestSerializer = {
  parse(json: any): AbortMultipartUploadRequest {
    return {
      ...extraProperties(json, ["bucket", "key", "upload_id"]),
      bucket: json["bucket"],
      key: json["key"],
      uploadId: json["upload_id"],
    };
  },

  serialize(value: AbortMultipartUploadRequest): any {
    return {
      ...extraProperties(value, ["bucket", "key", "uploadId"]),
      bucket: value.bucket,
      key: value.key,
      upload_id: value.uploadId,
    };
  },
};
