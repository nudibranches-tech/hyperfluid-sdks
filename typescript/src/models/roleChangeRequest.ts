// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Permissions added to a custom role (ADR-0077 cycle 2, D-C2-15). Additions
 * only: a role is live, so the keys reach every holder at the moment of apply.
 */
export interface RoleChangeRequest {
  /** Catalog keys to add, 1 to 50, each once. */
  addPermissionKeys: string[];
  roleId: string;
}

/** Converts `RoleChangeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RoleChangeRequestSerializer = {
  parse(json: any, path = "$"): RoleChangeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["add_permission_keys", "role_id"]),
      addPermissionKeys: decodeList(
        json["add_permission_keys"],
        path,
        "add_permission_keys",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      roleId: decodeString(json["role_id"], path, "role_id"),
    };
  },

  serialize(value: RoleChangeRequest): any {
    return {
      ...extraProperties(value, ["addPermissionKeys", "roleId"]),
      add_permission_keys: value.addPermissionKeys,
      role_id: value.roleId,
    };
  },
};
