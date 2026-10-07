// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CopyS3SourceConfigHarborBucketVariant {
    return {
      ...extraProperties(json, ["bucket_name", "harbor_id", "source_prefix", "type"]),
      bucketName: json["bucket_name"],
      harborId: json["harbor_id"],
      sourcePrefix: json["source_prefix"],
      type: json["type"] ?? "harbor_bucket",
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
