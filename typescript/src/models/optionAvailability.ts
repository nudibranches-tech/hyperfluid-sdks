// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import {
  type BucketOptionUnavailable,
  BucketOptionUnavailableSerializer,
} from "./bucketOptionUnavailable.js";
/** Whether an option can be set on a bucket of a zone, and why not. */
export interface OptionAvailability {
  available: boolean;
  unavailableReason?: (BucketOptionUnavailable | (string & {})) | null | undefined;
}

/** Converts `OptionAvailability` values from (`parse`) and to (`serialize`) their JSON form. */
export const OptionAvailabilitySerializer = {
  parse(json: any, path = "$"): OptionAvailability {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["available", "unavailable_reason"]),
      available: decodeBoolean(json["available"], path, "available"),
      unavailableReason:
        json["unavailable_reason"] != null
          ? BucketOptionUnavailableSerializer.parse(
              json["unavailable_reason"],
              decodePath(path, "unavailable_reason")
            )
          : json["unavailable_reason"],
    };
  },

  serialize(value: OptionAvailability): any {
    return {
      ...extraProperties(value, ["available", "unavailableReason"]),
      available: value.available,
      unavailable_reason:
        value.unavailableReason != null
          ? BucketOptionUnavailableSerializer.serialize(value.unavailableReason)
          : value.unavailableReason,
    };
  },
};
