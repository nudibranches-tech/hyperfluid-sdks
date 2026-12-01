// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * A temporary grant reached its end and was deleted. Enforcement stopped at
 * `expired_at` whether or not this record exists: every reader ignores an
 * expired row.
 */
export interface TemporaryGrantExpiredLog {
  expiredAt: Date;
  grantId: string;
  organizationId: string;
  permissionKey?: string | null | undefined;
  principalId: string;
  principalType: string;
  /** The request that produced the grant, when it still exists. */
  requestId?: string | null | undefined;
  roleId?: string | null | undefined;
  scopePath?: string | null | undefined;
}

/** Converts `TemporaryGrantExpiredLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemporaryGrantExpiredLogSerializer = {
  parse(json: any, path = "$"): TemporaryGrantExpiredLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "expired_at",
        "grant_id",
        "organization_id",
        "permission_key",
        "principal_id",
        "principal_type",
        "request_id",
        "role_id",
        "scope_path",
      ]),
      expiredAt: decodeDateTime(json["expired_at"], path, "expired_at"),
      grantId: decodeString(json["grant_id"], path, "grant_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      permissionKey:
        json["permission_key"] != null
          ? decodeString(json["permission_key"], path, "permission_key")
          : json["permission_key"],
      principalId: decodeString(json["principal_id"], path, "principal_id"),
      principalType: decodeString(json["principal_type"], path, "principal_type"),
      requestId:
        json["request_id"] != null
          ? decodeString(json["request_id"], path, "request_id")
          : json["request_id"],
      roleId:
        json["role_id"] != null
          ? decodeString(json["role_id"], path, "role_id")
          : json["role_id"],
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
    };
  },

  serialize(value: TemporaryGrantExpiredLog): any {
    return {
      ...extraProperties(value, [
        "expiredAt",
        "grantId",
        "organizationId",
        "permissionKey",
        "principalId",
        "principalType",
        "requestId",
        "roleId",
        "scopePath",
      ]),
      expired_at: value.expiredAt,
      grant_id: value.grantId,
      organization_id: value.organizationId,
      permission_key: value.permissionKey,
      principal_id: value.principalId,
      principal_type: value.principalType,
      request_id: value.requestId,
      role_id: value.roleId,
      scope_path: value.scopePath,
    };
  },
};
