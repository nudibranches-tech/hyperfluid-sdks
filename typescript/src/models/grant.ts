// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A persisted authorization grant. Exactly one of `role_id` / `permission_id`
 * is set (role-bundle grant vs fine-grained grant). The resource *type* is not
 * stored: it is derived from each permission's family at projection time, so a
 * grant can't drift from the permission it gates.
 */
export interface Grant {
  /** Optional principal-attribute condition (JSONB), echoed verbatim. */
  condition?: unknown | undefined;
  /** `"allow"` | `"deny"`. */
  effect: string;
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
}

/** Converts `Grant` values from (`parse`) and to (`serialize`) their JSON form. */
export const GrantSerializer = {
  parse(json: any, path = "$"): Grant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "condition",
        "effect",
        "id",
        "organization_id",
        "permission_id",
        "principal_id",
        "principal_type",
        "resource_uuid",
        "role_id",
        "scope_path",
      ]),
      condition: json["condition"],
      effect: decodeString(json["effect"], path, "effect"),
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
    };
  },

  serialize(value: Grant): any {
    return {
      ...extraProperties(value, [
        "condition",
        "effect",
        "id",
        "organizationId",
        "permissionId",
        "principalId",
        "principalType",
        "resourceUuid",
        "roleId",
        "scopePath",
      ]),
      condition: value.condition,
      effect: value.effect,
      id: value.id,
      organization_id: value.organizationId,
      permission_id: value.permissionId,
      principal_id: value.principalId,
      principal_type: value.principalType,
      resource_uuid: value.resourceUuid,
      role_id: value.roleId,
      scope_path: value.scopePath,
    };
  },
};
