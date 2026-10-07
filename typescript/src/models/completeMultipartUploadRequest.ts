// this file is @generated
import { extraProperties } from "../json.js";
import {
  type CompletedPartInfo,
  CompletedPartInfoSerializer,
} from "./completedPartInfo.js";

export interface CompleteMultipartUploadRequest {
  /** Staging bucket (same Harbor) holding the parts. */
  bucket: string;
  key: string;
  parts: CompletedPartInfo[];
  uploadId: string;
}

/** Converts `CompleteMultipartUploadRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CompleteMultipartUploadRequestSerializer = {
  parse(json: any): CompleteMultipartUploadRequest {
    return {
      ...extraProperties(json, ["bucket", "key", "parts", "upload_id"]),
      bucket: json["bucket"],
      key: json["key"],
      parts: json["parts"].map((item: any) => CompletedPartInfoSerializer.parse(item)),
      uploadId: json["upload_id"],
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
