// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AssignmentScopeView,
  AssignmentScopeViewSerializer,
} from "./assignmentScopeView.js";

export interface AssignmentView {
  /** Who put the role there (the earliest author when the rows of its environments differ). */
  addedBy?: string | null | undefined;
  /** A platform administrator put it there. */
  byPlatform: boolean;
  /** Converted from a legacy `role_id` by an edit. */
  fromLegacy: boolean;
  roleId: string;
  roleName: string;
  scope: AssignmentScopeView;
}

/** Converts `AssignmentView` values from (`parse`) and to (`serialize`) their JSON form. */
export const AssignmentViewSerializer = {
  parse(json: any, path = "$"): AssignmentView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "added_by",
        "by_platform",
        "from_legacy",
        "role_id",
        "role_name",
        "scope",
      ]),
      addedBy:
        json["added_by"] != null
          ? decodeString(json["added_by"], path, "added_by")
          : json["added_by"],
      byPlatform: decodeBoolean(json["by_platform"], path, "by_platform"),
      fromLegacy: decodeBoolean(json["from_legacy"], path, "from_legacy"),
      roleId: decodeString(json["role_id"], path, "role_id"),
      roleName: decodeString(json["role_name"], path, "role_name"),
      scope: AssignmentScopeViewSerializer.parse(
        json["scope"],
        decodePath(path, "scope")
      ),
    };
  },

  serialize(value: AssignmentView): any {
    return {
      ...extraProperties(value, [
        "addedBy",
        "byPlatform",
        "fromLegacy",
        "roleId",
        "roleName",
        "scope",
      ]),
      added_by: value.addedBy,
      by_platform: value.byPlatform,
      from_legacy: value.fromLegacy,
      role_id: value.roleId,
      role_name: value.roleName,
      scope: AssignmentScopeViewSerializer.serialize(value.scope),
    };
  },
};
