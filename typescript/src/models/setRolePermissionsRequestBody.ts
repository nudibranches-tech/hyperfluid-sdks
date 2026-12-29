// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Replace a role's whole permission bundle in one request. */
export interface SetRolePermissionsRequestBody {
  /** The complete set of permission ids the role should hold after the save. */
  permissionIds: string[];
}

/** Converts `SetRolePermissionsRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetRolePermissionsRequestBodySerializer = {
  parse(json: any, path = "$"): SetRolePermissionsRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["permission_ids"]),
      permissionIds: decodeList(
        json["permission_ids"],
        path,
        "permission_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: SetRolePermissionsRequestBody): any {
    return {
      ...extraProperties(value, ["permissionIds"]),
      permission_ids: value.permissionIds,
    };
  },
};
