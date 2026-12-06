// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AccessOrigin, AccessOriginSerializer } from "./accessOrigin.js";
import { type AccessThrough, AccessThroughSerializer } from "./accessThrough.js";
import { type GroupRef, GroupRefSerializer } from "./groupRef.js";
import { type PrincipalRef, PrincipalRefSerializer } from "./principalRef.js";
import { type RoleRef, RoleRefSerializer } from "./roleRef.js";
/** One source of a principal's access. */
export interface AccessLine {
  /** The caller can give this access back (a request wrote it and they hold it). */
  canRelinquish: boolean;
  /** The caller can ask for more time on this access. */
  canRenew: boolean;
  createdAt?: Date | null | undefined;
  /** When the access ends; `None` lasts until revoked. */
  expiresAt?: Date | null | undefined;
  /** The grant row; `None` for an organization role, which is not a grant. */
  grantId?: string | null | undefined;
  group?: GroupRef | null | undefined;
  origin: AccessOrigin;
  /** The permission key, for a direct grant. */
  permissionKey?: string | null | undefined;
  principal: PrincipalRef;
  /** The resource a grant is pinned to. */
  resourceUuid?: string | null | undefined;
  role?: RoleRef | null | undefined;
  /** `None` is organization-wide. */
  scopePath?: string | null | undefined;
  through: AccessThrough | (string & {});
}

/** Converts `AccessLine` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessLineSerializer = {
  parse(json: any, path = "$"): AccessLine {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_relinquish",
        "can_renew",
        "created_at",
        "expires_at",
        "grant_id",
        "group",
        "origin",
        "permission_key",
        "principal",
        "resource_uuid",
        "role",
        "scope_path",
        "through",
      ]),
      canRelinquish: decodeBoolean(json["can_relinquish"], path, "can_relinquish"),
      canRenew: decodeBoolean(json["can_renew"], path, "can_renew"),
      createdAt:
        json["created_at"] != null
          ? decodeDateTime(json["created_at"], path, "created_at")
          : json["created_at"],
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
          ? GroupRefSerializer.parse(json["group"], decodePath(path, "group"))
          : json["group"],
      origin: AccessOriginSerializer.parse(json["origin"], decodePath(path, "origin")),
      permissionKey:
        json["permission_key"] != null
          ? decodeString(json["permission_key"], path, "permission_key")
          : json["permission_key"],
      principal: PrincipalRefSerializer.parse(
        json["principal"],
        decodePath(path, "principal")
      ),
      resourceUuid:
        json["resource_uuid"] != null
          ? decodeString(json["resource_uuid"], path, "resource_uuid")
          : json["resource_uuid"],
      role:
        json["role"] != null
          ? RoleRefSerializer.parse(json["role"], decodePath(path, "role"))
          : json["role"],
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
      through: AccessThroughSerializer.parse(
        json["through"],
        decodePath(path, "through")
      ),
    };
  },

  serialize(value: AccessLine): any {
    return {
      ...extraProperties(value, [
        "canRelinquish",
        "canRenew",
        "createdAt",
        "expiresAt",
        "grantId",
        "group",
        "origin",
        "permissionKey",
        "principal",
        "resourceUuid",
        "role",
        "scopePath",
        "through",
      ]),
      can_relinquish: value.canRelinquish,
      can_renew: value.canRenew,
      created_at: value.createdAt,
      expires_at: value.expiresAt,
      grant_id: value.grantId,
      group:
        value.group != null ? GroupRefSerializer.serialize(value.group) : value.group,
      origin: AccessOriginSerializer.serialize(value.origin),
      permission_key: value.permissionKey,
      principal: PrincipalRefSerializer.serialize(value.principal),
      resource_uuid: value.resourceUuid,
      role: value.role != null ? RoleRefSerializer.serialize(value.role) : value.role,
      scope_path: value.scopePath,
      through: AccessThroughSerializer.serialize(value.through),
    };
  },
};
