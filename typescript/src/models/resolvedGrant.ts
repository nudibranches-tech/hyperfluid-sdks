// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * One fully-resolved effective permission for a principal: a permission the
 * principal can exercise — directly, expanded from a role bundle, or inherited
 * through a group — together with the scope it applies at and its effect. This
 * is the exact projection the OPA enforcement reads, filtered to one subject,
 * so the "resolved access" preview can never drift from what is enforced.
 */
export interface ResolvedGrant {
  /**
   * `true` when the grant carries a principal-attribute condition, so the
   * effective access is conditional rather than unconditional.
   */
  conditional: boolean;
  /** `"allow"` | `"deny"`. */
  effect: string;
  /** `resource:action` permission key. */
  permissionKey: string;
  /**
   * Scope key within the family (a harbor slug, a folder path, or a `*`
   * wildcard); `None` with `resource_type` = organization-wide.
   */
  resourceId?: string | null | undefined;
  /** Resource family the scope targets; `None` = organization-wide. */
  resourceType?: string | null | undefined;
}

/** Converts `ResolvedGrant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResolvedGrantSerializer = {
  parse(json: any, path = "$"): ResolvedGrant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "conditional",
        "effect",
        "permission_key",
        "resource_id",
        "resource_type",
      ]),
      conditional: decodeBoolean(json["conditional"], path, "conditional"),
      effect: decodeString(json["effect"], path, "effect"),
      permissionKey: decodeString(json["permission_key"], path, "permission_key"),
      resourceId:
        json["resource_id"] != null
          ? decodeString(json["resource_id"], path, "resource_id")
          : json["resource_id"],
      resourceType:
        json["resource_type"] != null
          ? decodeString(json["resource_type"], path, "resource_type")
          : json["resource_type"],
    };
  },

  serialize(value: ResolvedGrant): any {
    return {
      ...extraProperties(value, [
        "conditional",
        "effect",
        "permissionKey",
        "resourceId",
        "resourceType",
      ]),
      conditional: value.conditional,
      effect: value.effect,
      permission_key: value.permissionKey,
      resource_id: value.resourceId,
      resource_type: value.resourceType,
    };
  },
};
