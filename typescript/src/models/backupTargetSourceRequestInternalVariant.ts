// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Backup written to the harbor's default per-org Ceph bucket. The operator
 * resolves the endpoint, bucket name, and credentials at reconcile time from
 * the OrgStorage → HarborStorageBinding chain. The named HFBucket CR must
 * exist in the harbor's org namespace.
 */
export interface BackupTargetSourceRequestInternalVariant {
  /**
   * Name of the HFBucket CR in the harbor's org namespace
   * (e.g. `"my-harbor-backup"`). The bucket must already exist.
   */
  bucketName: string;
  mode: "internal";
}

/** Converts `BackupTargetSourceRequestInternalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetSourceRequestInternalVariantSerializer = {
  parse(json: any): BackupTargetSourceRequestInternalVariant {
    return {
      ...extraProperties(json, ["bucket_name", "mode"]),
      bucketName: json["bucket_name"],
      mode: json["mode"] ?? "internal",
    };
  },

  serialize(value: BackupTargetSourceRequestInternalVariant): any {
    return {
      ...extraProperties(value, ["bucketName", "mode"]),
      bucket_name: value.bucketName,
      mode: value.mode ?? "internal",
    };
  },
};
