// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AbortMultipartUploadRequest {
  /** Staging bucket (same Harbor) holding the parts; absent for transit. */
  bucket?: string | null | undefined;
  key: string;
  uploadId: string;
}

/** Converts `AbortMultipartUploadRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AbortMultipartUploadRequestSerializer = {
  parse(json: any, path = "$"): AbortMultipartUploadRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket", "key", "upload_id"]),
      bucket:
        json["bucket"] != null
          ? decodeString(json["bucket"], path, "bucket")
          : json["bucket"],
      key: decodeString(json["key"], path, "key"),
      uploadId: decodeString(json["upload_id"], path, "upload_id"),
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
