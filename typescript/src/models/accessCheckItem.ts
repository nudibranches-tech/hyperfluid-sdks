// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PermissionKey, PermissionKeySerializer } from "./permissionKey.js";
/** One `(action, resource)` pair to test for the caller. */
export interface AccessCheckItem {
  action: PermissionKey;
  /** Resource scope path / HRN id; empty for an org- or collection-level action. */
  resourceId?: string | undefined;
}

/** Converts `AccessCheckItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessCheckItemSerializer = {
  parse(json: any, path = "$"): AccessCheckItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "resource_id"]),
      action: PermissionKeySerializer.parse(json["action"], decodePath(path, "action")),
      resourceId:
        json["resource_id"] != null
          ? decodeString(json["resource_id"], path, "resource_id")
          : undefined,
    };
  },

  serialize(value: AccessCheckItem): any {
    return {
      ...extraProperties(value, ["action", "resourceId"]),
      action: PermissionKeySerializer.serialize(value.action),
      resource_id: value.resourceId,
    };
  },
};
