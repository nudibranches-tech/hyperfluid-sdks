// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): CompleteManagedPostgresqlImportUploadRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket_name", "object_key", "parts", "upload_id"]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      objectKey: decodeString(json["object_key"], path, "object_key"),
      parts: decodeList(json["parts"], path, "parts", (item: any, p: string, i: number) =>
        CompletedPartInfoSerializer.parse(item, decodePath(p, i))
      ),
      uploadId: decodeString(json["upload_id"], path, "upload_id"),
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
