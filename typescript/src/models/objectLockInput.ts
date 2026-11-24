// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type DefaultRetentionInput,
  DefaultRetentionInputSerializer,
} from "./defaultRetentionInput.js";
/**
 * Object Lock at creation. Present: the bucket is created locked, forever,
 * with versioning enabled.
 */
export interface ObjectLockInput {
  defaultRetention?: DefaultRetentionInput | null | undefined;
}

/** Converts `ObjectLockInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObjectLockInputSerializer = {
  parse(json: any, path = "$"): ObjectLockInput {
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

  serialize(value: ObjectLockInput): any {
    return {
      ...extraProperties(value, ["defaultRetention"]),
      default_retention:
        value.defaultRetention != null
          ? DefaultRetentionInputSerializer.serialize(value.defaultRetention)
          : value.defaultRetention,
    };
  },
};
