// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** "Move previous versions" to another storage class of the zone. */
export interface NoncurrentVersionTransitionInput {
  newerNoncurrentVersions?: number | null | undefined;
  noncurrentDays?: number | null | undefined;
  storageClass: string;
}

/** Converts `NoncurrentVersionTransitionInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const NoncurrentVersionTransitionInputSerializer = {
  parse(json: any, path = "$"): NoncurrentVersionTransitionInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "newer_noncurrent_versions",
        "noncurrent_days",
        "storage_class",
      ]),
      newerNoncurrentVersions:
        json["newer_noncurrent_versions"] != null
          ? decodeInteger(
              json["newer_noncurrent_versions"],
              path,
              "newer_noncurrent_versions"
            )
          : json["newer_noncurrent_versions"],
      noncurrentDays:
        json["noncurrent_days"] != null
          ? decodeInteger(json["noncurrent_days"], path, "noncurrent_days")
          : json["noncurrent_days"],
      storageClass: decodeString(json["storage_class"], path, "storage_class"),
    };
  },

  serialize(value: NoncurrentVersionTransitionInput): any {
    return {
      ...extraProperties(value, [
        "newerNoncurrentVersions",
        "noncurrentDays",
        "storageClass",
      ]),
      newer_noncurrent_versions: value.newerNoncurrentVersions,
      noncurrent_days: value.noncurrentDays,
      storage_class: value.storageClass,
    };
  },
};
