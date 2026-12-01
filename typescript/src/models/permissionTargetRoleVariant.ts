// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A role of the organization: every permission of its bundle. */
export interface PermissionTargetRoleVariant {
  roleId: string;
  type: "role";
}

/** Converts `PermissionTargetRoleVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionTargetRoleVariantSerializer = {
  parse(json: any, path = "$"): PermissionTargetRoleVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["role_id", "type"]),
      roleId: decodeString(json["role_id"], path, "role_id"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "role")
          : "role",
    };
  },

  serialize(value: PermissionTargetRoleVariant): any {
    return {
      ...extraProperties(value, ["roleId", "type"]),
      role_id: value.roleId,
      type: value.type ?? "role",
    };
  },
};
