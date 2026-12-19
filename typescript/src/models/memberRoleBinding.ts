// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type MemberRoleGroup, MemberRoleGroupSerializer } from "./memberRoleGroup.js";
import { type MemberRoleScope, MemberRoleScopeSerializer } from "./memberRoleScope.js";
/** One role binding of a member of an organization. */
export interface MemberRoleBinding {
  createdAt?: Date | null | undefined;
  /**
   * Who wrote it: `user:<id>`, `service_account:<id>`, `request:<id>` or
   * `system`; `None` when unknown.
   */
  createdBy?: string | null | undefined;
  /** When the binding ends; `None` lasts until revoked. */
  expiresAt?: Date | null | undefined;
  /** The grant row; `None` for a `user_roles` membership that has no grant. */
  grantId?: string | null | undefined;
  group?: MemberRoleGroup | null | undefined;
  /** The invitation that gave the binding, when one did. */
  invitationId?: string | null | undefined;
  roleId: string;
  roleIsSystem: boolean;
  roleName: string;
  scope: MemberRoleScope;
  /**
   * `user_role` (an organization-wide role, with its mirror grant),
   * `role_binding` (a role bound to the user at a scope) or
   * `group_role_binding` (a role bound to a group the user belongs to).
   */
  source: string;
}

/** Converts `MemberRoleBinding` values from (`parse`) and to (`serialize`) their JSON form. */
export const MemberRoleBindingSerializer = {
  parse(json: any, path = "$"): MemberRoleBinding {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "expires_at",
        "grant_id",
        "group",
        "invitation_id",
        "role_id",
        "role_is_system",
        "role_name",
        "scope",
        "source",
      ]),
      createdAt:
        json["created_at"] != null
          ? decodeDateTime(json["created_at"], path, "created_at")
          : json["created_at"],
      createdBy:
        json["created_by"] != null
          ? decodeString(json["created_by"], path, "created_by")
          : json["created_by"],
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      grantId:
        json["grant_id"] != null
          ? decodeString(json["grant_id"], path, "grant_id")
          : json["grant_id"],
      group:
        json["group"] != null
          ? MemberRoleGroupSerializer.parse(json["group"], decodePath(path, "group"))
          : json["group"],
      invitationId:
        json["invitation_id"] != null
          ? decodeString(json["invitation_id"], path, "invitation_id")
          : json["invitation_id"],
      roleId: decodeString(json["role_id"], path, "role_id"),
      roleIsSystem: decodeBoolean(json["role_is_system"], path, "role_is_system"),
      roleName: decodeString(json["role_name"], path, "role_name"),
      scope: MemberRoleScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
      source: decodeString(json["source"], path, "source"),
    };
  },

  serialize(value: MemberRoleBinding): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "createdBy",
        "expiresAt",
        "grantId",
        "group",
        "invitationId",
        "roleId",
        "roleIsSystem",
        "roleName",
        "scope",
        "source",
      ]),
      created_at: value.createdAt,
      created_by: value.createdBy,
      expires_at: value.expiresAt,
      grant_id: value.grantId,
      group:
        value.group != null
          ? MemberRoleGroupSerializer.serialize(value.group)
          : value.group,
      invitation_id: value.invitationId,
      role_id: value.roleId,
      role_is_system: value.roleIsSystem,
      role_name: value.roleName,
      scope: MemberRoleScopeSerializer.serialize(value.scope),
      source: value.source,
    };
  },
};
