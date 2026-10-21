// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * One access binding at a resource scope, for the resource-anchored "Access"
 * view (who can do what *here*). A flattened `grants` row joined with the
 * principal's display name and the role/permission name, so the UI can list
 * bindings on a resource without N per-principal lookups. Each binding is a
 * `grants` row, so `grant_id` is what the delete-grant endpoint revokes.
 */
export interface AccessBinding {
  /** `"allow"` | `"deny"`. */
  effect: string;
  /** The `grants` row id — pass to the delete-grant endpoint to revoke. */
  grantId: string;
  /**
   * `true` when the binding is not attached to exactly this resource but
   * reaches it through inheritance — an org-wide grant, an ancestor folder,
   * or a covering wildcard. Inherited bindings are read-only on this resource
   * (managed on the ancestor they are attached to). Only populated by the
   * inheritance-aware listing; defaults to `false` for the exact-scope list.
   */
  inherited?: boolean | undefined;
  /**
   * Set when the binding confers a single permission; `permission_key` is its
   * `resource:action` label.
   */
  permissionId?: string | null | undefined;
  permissionKey?: string | null | undefined;
  principalId: string;
  /**
   * Human-readable principal: a user's email or a service account's name
   * (falls back to the id for an orphaned row).
   */
  principalName: string;
  /** `"user"` | `"service_account"`. */
  principalType: string;
  /**
   * Attached-tier anchor: the concrete resource id when bound from the
   * resource itself (survives a slug rename). `None` = pattern-tier.
   */
  resourceUuid?: string | null | undefined;
  /** Set when the binding confers a whole role bundle; `role_name` is its label. */
  roleId?: string | null | undefined;
  roleName?: string | null | undefined;
  /** The resource path the binding is scoped to (matches the query `scope_path`). */
  scopePath?: string | null | undefined;
}

/** Converts `AccessBinding` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessBindingSerializer = {
  parse(json: any, path = "$"): AccessBinding {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "effect",
        "grant_id",
        "inherited",
        "permission_id",
        "permission_key",
        "principal_id",
        "principal_name",
        "principal_type",
        "resource_uuid",
        "role_id",
        "role_name",
        "scope_path",
      ]),
      effect: decodeString(json["effect"], path, "effect"),
      grantId: decodeString(json["grant_id"], path, "grant_id"),
      inherited:
        json["inherited"] != null
          ? decodeBoolean(json["inherited"], path, "inherited")
          : undefined,
      permissionId:
        json["permission_id"] != null
          ? decodeString(json["permission_id"], path, "permission_id")
          : json["permission_id"],
      permissionKey:
        json["permission_key"] != null
          ? decodeString(json["permission_key"], path, "permission_key")
          : json["permission_key"],
      principalId: decodeString(json["principal_id"], path, "principal_id"),
      principalName: decodeString(json["principal_name"], path, "principal_name"),
      principalType: decodeString(json["principal_type"], path, "principal_type"),
      resourceUuid:
        json["resource_uuid"] != null
          ? decodeString(json["resource_uuid"], path, "resource_uuid")
          : json["resource_uuid"],
      roleId:
        json["role_id"] != null
          ? decodeString(json["role_id"], path, "role_id")
          : json["role_id"],
      roleName:
        json["role_name"] != null
          ? decodeString(json["role_name"], path, "role_name")
          : json["role_name"],
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
    };
  },

  serialize(value: AccessBinding): any {
    return {
      ...extraProperties(value, [
        "effect",
        "grantId",
        "inherited",
        "permissionId",
        "permissionKey",
        "principalId",
        "principalName",
        "principalType",
        "resourceUuid",
        "roleId",
        "roleName",
        "scopePath",
      ]),
      effect: value.effect,
      grant_id: value.grantId,
      inherited: value.inherited,
      permission_id: value.permissionId,
      permission_key: value.permissionKey,
      principal_id: value.principalId,
      principal_name: value.principalName,
      principal_type: value.principalType,
      resource_uuid: value.resourceUuid,
      role_id: value.roleId,
      role_name: value.roleName,
      scope_path: value.scopePath,
    };
  },
};
