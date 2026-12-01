// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type PermissionTargetPermissionVariant,
  PermissionTargetPermissionVariantSerializer,
} from "./permissionTargetPermissionVariant.js";
import {
  type PermissionTargetRoleVariant,
  PermissionTargetRoleVariantSerializer,
} from "./permissionTargetRoleVariant.js";

export interface PermissionTargetPermission extends PermissionTargetPermissionVariant {
  type: "permission";
}
export interface PermissionTargetRole extends PermissionTargetRoleVariant {
  type: "role";
}

/** What a permission request asks for. */
export type PermissionTarget = PermissionTargetPermission | PermissionTargetRole;

/** Converts `PermissionTarget` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionTargetSerializer = {
  parse(json: any, path = "$"): PermissionTarget {
    decodeObject(json, path);
    switch (json["type"]) {
      case "permission":
        return {
          ...PermissionTargetPermissionVariantSerializer.parse(json, path),
          type: "permission",
        };
      case "role":
        return {
          ...PermissionTargetRoleVariantSerializer.parse(json, path),
          type: "role",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: PermissionTarget): any {
    switch (value.type) {
      case "permission":
        return {
          ...PermissionTargetPermissionVariantSerializer.serialize(value),
          type: "permission",
        };
      case "role":
        return {
          ...PermissionTargetRoleVariantSerializer.serialize(value),
          type: "role",
        };
      default:
        return value;
    }
  },
};
