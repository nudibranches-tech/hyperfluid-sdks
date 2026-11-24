// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import {
  type BucketObjectLockStatus,
  BucketObjectLockStatusSerializer,
} from "./bucketObjectLockStatus.js";
import {
  type BucketOptionUnavailable,
  BucketOptionUnavailableSerializer,
} from "./bucketOptionUnavailable.js";
import {
  type DefaultRetentionInput,
  DefaultRetentionInputSerializer,
} from "./defaultRetentionInput.js";

export interface BucketObjectLockResponse {
  /** Whether the default retention can be changed now. */
  available: boolean;
  defaultRetention?: DefaultRetentionInput | null | undefined;
  /**
   * Whether Hyperfluid manages this bucket's lock (it was created locked
   * through Hyperfluid); a lock set outside Hyperfluid is shown, not
   * changed.
   */
  managed: boolean;
  /** The retention asked for differs from what the backend holds yet. */
  pending: boolean;
  status: BucketObjectLockStatus | (string & {});
  unavailableReason?: (BucketOptionUnavailable | (string & {})) | null | undefined;
}

/** Converts `BucketObjectLockResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketObjectLockResponseSerializer = {
  parse(json: any, path = "$"): BucketObjectLockResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "default_retention",
        "managed",
        "pending",
        "status",
        "unavailable_reason",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      defaultRetention:
        json["default_retention"] != null
          ? DefaultRetentionInputSerializer.parse(
              json["default_retention"],
              decodePath(path, "default_retention")
            )
          : json["default_retention"],
      managed: decodeBoolean(json["managed"], path, "managed"),
      pending: decodeBoolean(json["pending"], path, "pending"),
      status: BucketObjectLockStatusSerializer.parse(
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

  serialize(value: BucketObjectLockResponse): any {
    return {
      ...extraProperties(value, [
        "available",
        "defaultRetention",
        "managed",
        "pending",
        "status",
        "unavailableReason",
      ]),
      available: value.available,
      default_retention:
        value.defaultRetention != null
          ? DefaultRetentionInputSerializer.serialize(value.defaultRetention)
          : value.defaultRetention,
      managed: value.managed,
      pending: value.pending,
      status: BucketObjectLockStatusSerializer.serialize(value.status),
      unavailable_reason:
        value.unavailableReason != null
          ? BucketOptionUnavailableSerializer.serialize(value.unavailableReason)
          : value.unavailableReason,
    };
  },
};
