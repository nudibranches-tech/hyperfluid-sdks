// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodePath } from "../decode.js";
import {
  type BucketOptionUnavailable,
  BucketOptionUnavailableSerializer,
} from "./bucketOptionUnavailable.js";
import {
  type BucketVersioningSetting,
  BucketVersioningSettingSerializer,
} from "./bucketVersioningSetting.js";
import {
  type BucketVersioningStatus,
  BucketVersioningStatusSerializer,
} from "./bucketVersioningStatus.js";

export interface BucketVersioningResponse {
  /** Whether versioning can be changed on this bucket. */
  available: boolean;
  /**
   * Bytes held by versions that are no longer the current one, as of the
   * last usage sweep. Absent while no recent reading exists.
   */
  noncurrentBytes?: number | null | undefined;
  pending?: (BucketVersioningSetting | (string & {})) | null | undefined;
  status: BucketVersioningStatus | (string & {});
  unavailableReason?: (BucketOptionUnavailable | (string & {})) | null | undefined;
}

/** Converts `BucketVersioningResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketVersioningResponseSerializer = {
  parse(json: any, path = "$"): BucketVersioningResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "noncurrent_bytes",
        "pending",
        "status",
        "unavailable_reason",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      noncurrentBytes:
        json["noncurrent_bytes"] != null
          ? decodeInteger(json["noncurrent_bytes"], path, "noncurrent_bytes")
          : json["noncurrent_bytes"],
      pending:
        json["pending"] != null
          ? BucketVersioningSettingSerializer.parse(
              json["pending"],
              decodePath(path, "pending")
            )
          : json["pending"],
      status: BucketVersioningStatusSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      unavailableReason:
        json["unavailable_reason"] != null
          ? BucketOptionUnavailableSerializer.parse(
              json["unavailable_reason"],
              decodePath(path, "unavailable_reason")
            )
          : json["unavailable_reason"],
    };
  },

  serialize(value: BucketVersioningResponse): any {
    return {
      ...extraProperties(value, [
        "available",
        "noncurrentBytes",
        "pending",
        "status",
        "unavailableReason",
      ]),
      available: value.available,
      noncurrent_bytes: value.noncurrentBytes,
      pending:
        value.pending != null
          ? BucketVersioningSettingSerializer.serialize(value.pending)
          : value.pending,
      status: BucketVersioningStatusSerializer.serialize(value.status),
      unavailable_reason:
        value.unavailableReason != null
          ? BucketOptionUnavailableSerializer.serialize(value.unavailableReason)
          : value.unavailableReason,
    };
  },
};
