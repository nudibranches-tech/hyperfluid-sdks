// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * Access was changed outside an access request:
 * one record per change, whether or not it stepped around a two-approver rule
 * (`DirectAccessChangeBypassedRuleLog` says that). Grants, revocations, role
 * bindings, group members, role edits, invitation roles, attribute writes and
 * guardrail removals all land here, so a change made without a request leaves
 * the same kind of evidence as one made with it.
 */
export interface DirectAccessChangedLog {
  /** `user:<id>` or `service_account:<id>`; absent for a change of the platform. */
  actor?: string | null | undefined;
  /** For `attribute_set`: the attribute that was written, or `*` for a whole set. */
  attributeKey?: string | null | undefined;
  /**
   * What changed: `grant`, `revoke`, `role_bind`, `role_unbind`, `member_add`,
   * `member_remove`, `org_member_remove`, `role_widen`, `role_narrow`,
   * `org_role_assign`, `invitation_role`, `deny_lifted`, `attribute_set` or
   * `guardrail_removed`.
   */
  change: string;
  /** `allow` or `deny`. */
  effect?: string | null | undefined;
  expiresAt?: Date | null | undefined;
  grantId?: string | null | undefined;
  groupId?: string | null | undefined;
  organizationId: string;
  permissionId?: string | null | undefined;
  reason?: string | null | undefined;
  roleId?: string | null | undefined;
  /** The change passed a two-approver rule nobody could satisfy. */
  ruleUnsatisfiable?: boolean | undefined;
  scopePath?: string | null | undefined;
  targetPrincipalId?: string | null | undefined;
  targetPrincipalType?: string | null | undefined;
}

/** Converts `DirectAccessChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const DirectAccessChangedLogSerializer = {
  parse(json: any, path = "$"): DirectAccessChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "attribute_key",
        "change",
        "effect",
        "expires_at",
        "grant_id",
        "group_id",
        "organization_id",
        "permission_id",
        "reason",
        "role_id",
        "rule_unsatisfiable",
        "scope_path",
        "target_principal_id",
        "target_principal_type",
      ]),
      actor:
        json["actor"] != null
          ? decodeString(json["actor"], path, "actor")
          : json["actor"],
      attributeKey:
        json["attribute_key"] != null
          ? decodeString(json["attribute_key"], path, "attribute_key")
          : json["attribute_key"],
      change: decodeString(json["change"], path, "change"),
      effect:
        json["effect"] != null
          ? decodeString(json["effect"], path, "effect")
          : json["effect"],
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      grantId:
        json["grant_id"] != null
          ? decodeString(json["grant_id"], path, "grant_id")
          : json["grant_id"],
      groupId:
        json["group_id"] != null
          ? decodeString(json["group_id"], path, "group_id")
          : json["group_id"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      permissionId:
        json["permission_id"] != null
          ? decodeString(json["permission_id"], path, "permission_id")
          : json["permission_id"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      roleId:
        json["role_id"] != null
          ? decodeString(json["role_id"], path, "role_id")
          : json["role_id"],
      ruleUnsatisfiable:
        json["rule_unsatisfiable"] != null
          ? decodeBoolean(json["rule_unsatisfiable"], path, "rule_unsatisfiable")
          : undefined,
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
      targetPrincipalId:
        json["target_principal_id"] != null
          ? decodeString(json["target_principal_id"], path, "target_principal_id")
          : json["target_principal_id"],
      targetPrincipalType:
        json["target_principal_type"] != null
          ? decodeString(json["target_principal_type"], path, "target_principal_type")
          : json["target_principal_type"],
    };
  },

  serialize(value: DirectAccessChangedLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "attributeKey",
        "change",
        "effect",
        "expiresAt",
        "grantId",
        "groupId",
        "organizationId",
        "permissionId",
        "reason",
        "roleId",
        "ruleUnsatisfiable",
        "scopePath",
        "targetPrincipalId",
        "targetPrincipalType",
      ]),
      actor: value.actor,
      attribute_key: value.attributeKey,
      change: value.change,
      effect: value.effect,
      expires_at: value.expiresAt,
      grant_id: value.grantId,
      group_id: value.groupId,
      organization_id: value.organizationId,
      permission_id: value.permissionId,
      reason: value.reason,
      role_id: value.roleId,
      rule_unsatisfiable: value.ruleUnsatisfiable,
      scope_path: value.scopePath,
      target_principal_id: value.targetPrincipalId,
      target_principal_type: value.targetPrincipalType,
    };
  },
};
