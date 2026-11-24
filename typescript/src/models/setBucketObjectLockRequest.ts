// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type DefaultRetentionInput,
  DefaultRetentionInputSerializer,
} from "./defaultRetentionInput.js";

export interface SetBucketObjectLockRequest {
  defaultRetention?: DefaultRetentionInput | null | undefined;
}

/** Converts `SetBucketObjectLockRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetBucketObjectLockRequestSerializer = {
  parse(json: any, path = "$"): SetBucketObjectLockRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["default_retention"]),
      defaultRetention:
        json["default_retention"] != null
          ? DefaultRetentionInputSerializer.parse(
              json["default_retention"],
              decodePath(path, "default_retention")
            )
          : json["default_retention"],
    };
  },

  serialize(value: SetBucketObjectLockRequest): any {
    return {
      ...extraProperties(value, ["defaultRetention"]),
      default_retention:
        value.defaultRetention != null
          ? DefaultRetentionInputSerializer.serialize(value.defaultRetention)
          : value.defaultRetention,
    };
  },
};
