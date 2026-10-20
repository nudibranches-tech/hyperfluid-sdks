// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** ADR-0008 path: resolve via Harbor-scoped HFBucket CRD. */
export interface CopyS3SourceConfigHarborBucketVariant {
  /** HFBucket CRD name (must be Ready) */
  bucketName: string;
  /** Harbor UUID that owns the bucket */
  harborId: string;
  /** Optional prefix to filter source files (stripped during copy) */
  sourcePrefix?: string | null | undefined;
  type: "harbor_bucket";
}

/** Converts `CopyS3SourceConfigHarborBucketVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopyS3SourceConfigHarborBucketVariantSerializer = {
  parse(json: any, path = "$"): CopyS3SourceConfigHarborBucketVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket_name", "harbor_id", "source_prefix", "type"]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      sourcePrefix:
        json["source_prefix"] != null
          ? decodeString(json["source_prefix"], path, "source_prefix")
          : json["source_prefix"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "harbor_bucket")
          : "harbor_bucket",
    };
  },

  serialize(value: CopyS3SourceConfigHarborBucketVariant): any {
    return {
      ...extraProperties(value, ["bucketName", "harborId", "sourcePrefix", "type"]),
      bucket_name: value.bucketName,
      harbor_id: value.harborId,
      source_prefix: value.sourcePrefix,
      type: value.type ?? "harbor_bucket",
    };
  },
};
