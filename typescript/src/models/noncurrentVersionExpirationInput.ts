// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** "Delete previous versions", optionally keeping the newest ones. */
export interface NoncurrentVersionExpirationInput {
  newerNoncurrentVersions?: number | null | undefined;
  noncurrentDays?: number | null | undefined;
}

/** Converts `NoncurrentVersionExpirationInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const NoncurrentVersionExpirationInputSerializer = {
  parse(json: any, path = "$"): NoncurrentVersionExpirationInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["newer_noncurrent_versions", "noncurrent_days"]),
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
    };
  },

  serialize(value: NoncurrentVersionExpirationInput): any {
    return {
      ...extraProperties(value, ["newerNoncurrentVersions", "noncurrentDays"]),
      newer_noncurrent_versions: value.newerNoncurrentVersions,
      noncurrent_days: value.noncurrentDays,
    };
  },
};
