// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * A persisted authorization grant. Exactly one of `role_id` / `permission_id`
 * is set (role-bundle grant vs fine-grained grant). The resource *type* is not
 * stored: it is derived from each permission's family at projection time, so a
 * grant can't drift from the permission it gates.
 */
export interface Grant {
  /** Optional principal-attribute condition (JSONB), echoed verbatim. */
  condition?: unknown | undefined;
  /** When the row was written. */
  createdAt: Date;
  /**
   * Who wrote it: `user:<id>`, `service_account:<id>`, `request:<id>` or
   * `system`. `None` for a row that predates the column.
   */
  createdBy?: string | null | undefined;
  /** `"allow"` | `"deny"`. */
  effect: string;
  /**
   * When set, the grant is temporary: every reader ignores it from this
   * instant on and a job deletes it afterwards. Only a plain, unconditional
   * allow can expire (`grants_expiring_is_plain_allow`).
   */
  expiresAt?: Date | null | undefined;
  id: string;
  organizationId: string;
  permissionId?: string | null | undefined;
  principalId: string;
  /** `"user"` | `"service_account"`. */
  principalType: string;
  /**
   * Two-tier key. `Some` = ATTACHED tier: bound to one concrete resource by
   * its immutable DB id, so it survives a slug rename and is cascade-GC'd by
   * exact uuid match on that resource's delete (and `scope_path` is that
   * resource's exact path, never a wildcard). `None` = PATTERN tier: keyed
   * only by `scope_path`. Never enters the OPA projection — GC/identity only.
   */
  resourceUuid?: string | null | undefined;
  roleId?: string | null | undefined;
  /**
   * A path in the org's resource tree the grant is scoped to: exact, an
   * ancestor folder (matches descendants), or a `*`-suffixed wildcard. `None`
   * = org-wide. The enforcement key the OPA projection composes into an HRN.
   */
  scopePath?: string | null | undefined;
  /** The access request (ADR-0077) that produced this grant, if any. */
  sourceRequestId?: string | null | undefined;
}

/** Converts `Grant` values from (`parse`) and to (`serialize`) their JSON form. */
export const GrantSerializer = {
  parse(json: any, path = "$"): Grant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "condition",
        "created_at",
        "created_by",
        "effect",
        "expires_at",
        "id",
        "organization_id",
        "permission_id",
        "principal_id",
        "principal_type",
        "resource_uuid",
        "role_id",
        "scope_path",
        "source_request_id",
      ]),
      condition: json["condition"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy:
        json["created_by"] != null
          ? decodeString(json["created_by"], path, "created_by")
          : json["created_by"],
      effect: decodeString(json["effect"], path, "effect"),
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      id: decodeString(json["id"], path, "id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      permissionId:
        json["permission_id"] != null
          ? decodeString(json["permission_id"], path, "permission_id")
          : json["permission_id"],
      principalId: decodeString(json["principal_id"], path, "principal_id"),
      principalType: decodeString(json["principal_type"], path, "principal_type"),
      resourceUuid:
        json["resource_uuid"] != null
          ? decodeString(json["resource_uuid"], path, "resource_uuid")
          : json["resource_uuid"],
      roleId:
        json["role_id"] != null
          ? decodeString(json["role_id"], path, "role_id")
          : json["role_id"],
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
      sourceRequestId:
        json["source_request_id"] != null
          ? decodeString(json["source_request_id"], path, "source_request_id")
          : json["source_request_id"],
    };
  },

  serialize(value: Grant): any {
    return {
      ...extraProperties(value, [
        "condition",
        "createdAt",
        "createdBy",
        "effect",
        "expiresAt",
        "id",
        "organizationId",
        "permissionId",
        "principalId",
        "principalType",
        "resourceUuid",
        "roleId",
        "scopePath",
        "sourceRequestId",
      ]),
      condition: value.condition,
      created_at: value.createdAt,
      created_by: value.createdBy,
      effect: value.effect,
      expires_at: value.expiresAt,
      id: value.id,
      organization_id: value.organizationId,
      permission_id: value.permissionId,
      principal_id: value.principalId,
      principal_type: value.principalType,
      resource_uuid: value.resourceUuid,
      role_id: value.roleId,
      scope_path: value.scopePath,
      source_request_id: value.sourceRequestId,
    };
  },
};
