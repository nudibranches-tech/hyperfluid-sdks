// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** "Clean up unfinished uploads". */
export interface AbortIncompleteMultipartUploadInput {
  daysAfterInitiation?: number | null | undefined;
}

/** Converts `AbortIncompleteMultipartUploadInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const AbortIncompleteMultipartUploadInputSerializer = {
  parse(json: any, path = "$"): AbortIncompleteMultipartUploadInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["days_after_initiation"]),
      daysAfterInitiation:
        json["days_after_initiation"] != null
          ? decodeInteger(json["days_after_initiation"], path, "days_after_initiation")
          : json["days_after_initiation"],
    };
  },

  serialize(value: AbortIncompleteMultipartUploadInput): any {
    return {
      ...extraProperties(value, ["daysAfterInitiation"]),
      days_after_initiation: value.daysAfterInitiation,
    };
  },
};
