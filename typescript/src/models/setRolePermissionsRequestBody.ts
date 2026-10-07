// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Replace a role's whole permission bundle in one request. The role editor
 * stages adds/removes locally and saves the final set here, so a save is one
 * round-trip + one projection refresh instead of one per toggle.
 */
export interface SetRolePermissionsRequestBody {
  /** The complete set of permission ids the role should hold after the save. */
  permissionIds: string[];
}

/** Converts `SetRolePermissionsRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetRolePermissionsRequestBodySerializer = {
  parse(json: any): SetRolePermissionsRequestBody {
    return {
      ...extraProperties(json, ["permission_ids"]),
      permissionIds: json["permission_ids"],
    };
  },

  serialize(value: SetRolePermissionsRequestBody): any {
    return {
      ...extraProperties(value, ["permissionIds"]),
      permission_ids: value.permissionIds,
    };
  },
};
