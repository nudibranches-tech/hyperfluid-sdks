// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PermissionKey, PermissionKeySerializer } from "./permissionKey.js";
/** The verdict for one checked pair (echoed back so the client can map results). */
export interface AccessCheckResult {
  action: PermissionKey | (string & {});
  allowed: boolean;
  resourceId: string;
}

/** Converts `AccessCheckResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessCheckResultSerializer = {
  parse(json: any, path = "$"): AccessCheckResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "allowed", "resource_id"]),
      action: PermissionKeySerializer.parse(json["action"], decodePath(path, "action")),
      allowed: decodeBoolean(json["allowed"], path, "allowed"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
    };
  },

  serialize(value: AccessCheckResult): any {
    return {
      ...extraProperties(value, ["action", "allowed", "resourceId"]),
      action: PermissionKeySerializer.serialize(value.action),
      allowed: value.allowed,
      resource_id: value.resourceId,
    };
  },
};
