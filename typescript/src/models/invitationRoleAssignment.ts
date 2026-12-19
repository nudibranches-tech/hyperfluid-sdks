// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type InvitationScope, InvitationScopeSerializer } from "./invitationScope.js";

export interface InvitationRoleAssignment {
  roleId: string;
  scope: InvitationScope;
}

/** Converts `InvitationRoleAssignment` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationRoleAssignmentSerializer = {
  parse(json: any, path = "$"): InvitationRoleAssignment {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["role_id", "scope"]),
      roleId: decodeString(json["role_id"], path, "role_id"),
      scope: InvitationScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
    };
  },

  serialize(value: InvitationRoleAssignment): any {
    return {
      ...extraProperties(value, ["roleId", "scope"]),
      role_id: value.roleId,
      scope: InvitationScopeSerializer.serialize(value.scope),
    };
  },
};
