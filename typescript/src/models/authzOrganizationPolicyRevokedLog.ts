// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Audit payload for a guardrail removed by cascade-GC on resource delete.
 * One entry is written per removed guardrail.
 */
export interface AuthzOrganizationPolicyRevokedLog {
  /** The removed guardrail's action pattern (e.g. `secret:*` or `*`). */
  action: string;
  /** Id of the removed guardrail. */
  policyId: string;
  /** The removed guardrail's resource-id pattern (e.g. `team-a/*`). */
  resourcePattern: string;
  /** Canonical path of the deleted resource (e.g. `team-a` or `team-a/sales-db`). */
  triggeringResourcePath: string;
  /** Resource family whose deletion triggered the cascade (e.g. `harbor`). */
  triggeringResourceType: string;
}

/** Converts `AuthzOrganizationPolicyRevokedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuthzOrganizationPolicyRevokedLogSerializer = {
  parse(json: any): AuthzOrganizationPolicyRevokedLog {
    return {
      ...extraProperties(json, [
        "action",
        "policy_id",
        "resource_pattern",
        "triggering_resource_path",
        "triggering_resource_type",
      ]),
      action: json["action"],
      policyId: json["policy_id"],
      resourcePattern: json["resource_pattern"],
      triggeringResourcePath: json["triggering_resource_path"],
      triggeringResourceType: json["triggering_resource_type"],
    };
  },

  serialize(value: AuthzOrganizationPolicyRevokedLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "policyId",
        "resourcePattern",
        "triggeringResourcePath",
        "triggeringResourceType",
      ]),
      action: value.action,
      policy_id: value.policyId,
      resource_pattern: value.resourcePattern,
      triggering_resource_path: value.triggeringResourcePath,
      triggering_resource_type: value.triggeringResourceType,
    };
  },
};
