// this file is @generated
import { extraProperties } from "../json.js";
/** ADR-0008 path: resolve via Harbor-scoped HFBucket CRD. */
export interface FileSorterSourceConfigHarborBucketVariant {
  /** HFBucket CRD name (must be Ready) */
  bucketName: string;
  /** Optional folder prefix within the bucket */
  folderPrefix?: string | null | undefined;
  /** Harbor UUID that owns the bucket */
  harborId: string;
  type: "harbor_bucket";
}

/** Converts `FileSorterSourceConfigHarborBucketVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileSorterSourceConfigHarborBucketVariantSerializer = {
  parse(json: any): FileSorterSourceConfigHarborBucketVariant {
    return {
      ...extraProperties(json, ["bucket_name", "folder_prefix", "harbor_id", "type"]),
      bucketName: json["bucket_name"],
      folderPrefix: json["folder_prefix"],
      harborId: json["harbor_id"],
      type: json["type"] ?? "harbor_bucket",
    };
  },

  serialize(value: FileSorterSourceConfigHarborBucketVariant): any {
    return {
      ...extraProperties(value, ["bucketName", "folderPrefix", "harborId", "type"]),
      bucket_name: value.bucketName,
      folder_prefix: value.folderPrefix,
      harbor_id: value.harborId,
      type: value.type ?? "harbor_bucket",
    };
  },
};
