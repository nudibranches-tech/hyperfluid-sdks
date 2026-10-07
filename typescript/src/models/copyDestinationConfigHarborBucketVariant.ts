// this file is @generated
import { extraProperties } from "../json.js";
/** ADR-0008 path: resolve via Harbor-scoped HFBucket CRD. */
export interface CopyDestinationConfigHarborBucketVariant {
  /** HFBucket CRD name (must be Ready) */
  bucketName: string;
  /** Optional prefix path within the destination bucket */
  destinationPrefix?: string | null | undefined;
  /** Harbor UUID that owns the bucket */
  harborId: string;
  type: "harbor_bucket";
}

/** Converts `CopyDestinationConfigHarborBucketVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopyDestinationConfigHarborBucketVariantSerializer = {
  parse(json: any): CopyDestinationConfigHarborBucketVariant {
    return {
      ...extraProperties(json, [
        "bucket_name",
        "destination_prefix",
        "harbor_id",
        "type",
      ]),
      bucketName: json["bucket_name"],
      destinationPrefix: json["destination_prefix"],
      harborId: json["harbor_id"],
      type: json["type"] ?? "harbor_bucket",
    };
  },

  serialize(value: CopyDestinationConfigHarborBucketVariant): any {
    return {
      ...extraProperties(value, ["bucketName", "destinationPrefix", "harborId", "type"]),
      bucket_name: value.bucketName,
      destination_prefix: value.destinationPrefix,
      harbor_id: value.harborId,
      type: value.type ?? "harbor_bucket",
    };
  },
};
