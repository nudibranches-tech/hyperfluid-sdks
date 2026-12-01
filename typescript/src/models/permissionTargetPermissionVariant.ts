// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One catalog permission, by key (`secret:read`). */
export interface PermissionTargetPermissionVariant {
  key: string;
  type: "permission";
}

/** Converts `PermissionTargetPermissionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionTargetPermissionVariantSerializer = {
  parse(json: any, path = "$"): PermissionTargetPermissionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "type"]),
      key: decodeString(json["key"], path, "key"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "permission")
          : "permission",
    };
  },

  serialize(value: PermissionTargetPermissionVariant): any {
    return {
      ...extraProperties(value, ["key", "type"]),
      key: value.key,
      type: value.type ?? "permission",
    };
  },
};
