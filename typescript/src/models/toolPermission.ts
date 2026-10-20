// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PermissionAction, PermissionActionSerializer } from "./permissionAction.js";
/**
 * One tool's standing permission. `tool` is an opencode tool key (e.g. `bash`,
 * `edit`, `read`).
 */
export interface ToolPermission {
  action: PermissionAction;
  tool: string;
}

/** Converts `ToolPermission` values from (`parse`) and to (`serialize`) their JSON form. */
export const ToolPermissionSerializer = {
  parse(json: any, path = "$"): ToolPermission {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "tool"]),
      action: PermissionActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      tool: decodeString(json["tool"], path, "tool"),
    };
  },

  serialize(value: ToolPermission): any {
    return {
      ...extraProperties(value, ["action", "tool"]),
      action: PermissionActionSerializer.serialize(value.action),
      tool: value.tool,
    };
  },
};
