// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CompletedPartInfo,
  CompletedPartInfoSerializer,
} from "./completedPartInfo.js";

export interface CompleteMultipartUploadRequest {
  /** Staging bucket (same Harbor) holding the parts; absent for transit. */
  bucket?: string | null | undefined;
  key: string;
  parts: CompletedPartInfo[];
  uploadId: string;
}

/** Converts `CompleteMultipartUploadRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CompleteMultipartUploadRequestSerializer = {
  parse(json: any, path = "$"): CompleteMultipartUploadRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket", "key", "parts", "upload_id"]),
      bucket:
        json["bucket"] != null
          ? decodeString(json["bucket"], path, "bucket")
          : json["bucket"],
      key: decodeString(json["key"], path, "key"),
      parts: decodeList(json["parts"], path, "parts", (item: any, p: string, i: number) =>
        CompletedPartInfoSerializer.parse(item, decodePath(p, i))
      ),
      uploadId: decodeString(json["upload_id"], path, "upload_id"),
    };
  },

  serialize(value: CompleteMultipartUploadRequest): any {
    return {
      ...extraProperties(value, ["bucket", "key", "parts", "uploadId"]),
      bucket: value.bucket,
      key: value.key,
      parts: value.parts.map((item: any) => CompletedPartInfoSerializer.serialize(item)),
      upload_id: value.uploadId,
    };
  },
};
