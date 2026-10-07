// this file is @generated
import { extraProperties } from "../json.js";
import {
  type CompletedPartInfo,
  CompletedPartInfoSerializer,
} from "./completedPartInfo.js";

export interface CompleteManagedPostgresqlImportUploadRequestBody {
  bucketName: string;
  /** The `object_key` prepare-upload returned. */
  objectKey: string;
  parts: CompletedPartInfo[];
  uploadId: string;
}

/** Converts `CompleteManagedPostgresqlImportUploadRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CompleteManagedPostgresqlImportUploadRequestBodySerializer = {
  parse(json: any): CompleteManagedPostgresqlImportUploadRequestBody {
    return {
      ...extraProperties(json, ["bucket_name", "object_key", "parts", "upload_id"]),
      bucketName: json["bucket_name"],
      objectKey: json["object_key"],
      parts: json["parts"].map((item: any) => CompletedPartInfoSerializer.parse(item)),
      uploadId: json["upload_id"],
    };
  },

  serialize(value: CompleteManagedPostgresqlImportUploadRequestBody): any {
    return {
      ...extraProperties(value, ["bucketName", "objectKey", "parts", "uploadId"]),
      bucket_name: value.bucketName,
      object_key: value.objectKey,
      parts: value.parts.map((item: any) => CompletedPartInfoSerializer.serialize(item)),
      upload_id: value.uploadId,
    };
  },
};
