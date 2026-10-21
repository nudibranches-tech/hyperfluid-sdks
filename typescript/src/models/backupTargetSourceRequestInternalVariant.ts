// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Backup written to a bucket of this environment, on whichever storage
 * backend the bucket lives. The operator resolves the endpoint, bucket
 * name, and credentials at reconcile time, through the bucket's own
 * storage gateway. The bucket must already exist, belong to this
 * environment, and sit on a backend the organization's grant covers for
 * it (403 otherwise).
 */
export interface BackupTargetSourceRequestInternalVariant {
  /**
   * The bucket's object name (e.g. `"my-harbor-backup"`), as the
   * bucket routes and `HFBucket` name it. The bucket must already exist.
   */
  bucketName: string;
  mode: "internal";
}

/** Converts `BackupTargetSourceRequestInternalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetSourceRequestInternalVariantSerializer = {
  parse(json: any, path = "$"): BackupTargetSourceRequestInternalVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket_name", "mode"]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      mode:
        json["mode"] != null
          ? (decodeString(json["mode"], path, "mode") as "internal")
          : "internal",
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
