// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type BucketVersioningRequestStatus,
  BucketVersioningRequestStatusSerializer,
} from "./bucketVersioningRequestStatus.js";

export interface SetBucketVersioningRequest {
  status: BucketVersioningRequestStatus;
}

/** Converts `SetBucketVersioningRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetBucketVersioningRequestSerializer = {
  parse(json: any, path = "$"): SetBucketVersioningRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["status"]),
      status: BucketVersioningRequestStatusSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
    };
  },

  serialize(value: SetBucketVersioningRequest): any {
    return {
      ...extraProperties(value, ["status"]),
      status: BucketVersioningRequestStatusSerializer.serialize(value.status),
    };
  },
};
