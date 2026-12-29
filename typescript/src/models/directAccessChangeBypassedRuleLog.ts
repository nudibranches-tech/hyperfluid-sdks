// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Access was granted directly, without a request, where the organization's
 * rule for it requires two approvers. The change stands; this is the record
 * that the rule was stepped around.
 */
export interface DirectAccessChangeBypassedRuleLog {
  /** `users.id` of the person who made the change; absent for a service account. */
  actorUserId?: string | null | undefined;
  grantId?: string | null | undefined;
  organizationId: string;
  permissionId?: string | null | undefined;
  requiredApprovals: number;
  roleId?: string | null | undefined;
  ruleKey: string;
  /**
   * The change passed because no request for it could ever be decided: the
   * organization had too few eligible approvers besides the actor. Absent when the organization lets such
   * changes through and reports them (`allow_and_report`).
   */
  ruleUnsatisfiable?: boolean | undefined;
  scopePath?: string | null | undefined;
  targetPrincipalId: string;
  targetPrincipalType: string;
}

/** Converts `DirectAccessChangeBypassedRuleLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const DirectAccessChangeBypassedRuleLogSerializer = {
  parse(json: any, path = "$"): DirectAccessChangeBypassedRuleLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor_user_id",
        "grant_id",
        "organization_id",
        "permission_id",
        "required_approvals",
        "role_id",
        "rule_key",
        "rule_unsatisfiable",
        "scope_path",
        "target_principal_id",
        "target_principal_type",
      ]),
      actorUserId:
        json["actor_user_id"] != null
          ? decodeString(json["actor_user_id"], path, "actor_user_id")
          : json["actor_user_id"],
      grantId:
        json["grant_id"] != null
          ? decodeString(json["grant_id"], path, "grant_id")
          : json["grant_id"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      permissionId:
        json["permission_id"] != null
          ? decodeString(json["permission_id"], path, "permission_id")
          : json["permission_id"],
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
      roleId:
        json["role_id"] != null
          ? decodeString(json["role_id"], path, "role_id")
          : json["role_id"],
      ruleKey: decodeString(json["rule_key"], path, "rule_key"),
      ruleUnsatisfiable:
        json["rule_unsatisfiable"] != null
          ? decodeBoolean(json["rule_unsatisfiable"], path, "rule_unsatisfiable")
          : undefined,
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
      targetPrincipalId: decodeString(
        json["target_principal_id"],
        path,
        "target_principal_id"
      ),
      targetPrincipalType: decodeString(
        json["target_principal_type"],
        path,
        "target_principal_type"
      ),
    };
  },

  serialize(value: DirectAccessChangeBypassedRuleLog): any {
    return {
      ...extraProperties(value, [
        "actorUserId",
        "grantId",
        "organizationId",
        "permissionId",
        "requiredApprovals",
        "roleId",
        "ruleKey",
        "ruleUnsatisfiable",
        "scopePath",
        "targetPrincipalId",
        "targetPrincipalType",
      ]),
      actor_user_id: value.actorUserId,
      grant_id: value.grantId,
      organization_id: value.organizationId,
      permission_id: value.permissionId,
      required_approvals: value.requiredApprovals,
      role_id: value.roleId,
      rule_key: value.ruleKey,
      rule_unsatisfiable: value.ruleUnsatisfiable,
      scope_path: value.scopePath,
      target_principal_id: value.targetPrincipalId,
      target_principal_type: value.targetPrincipalType,
    };
  },
};
