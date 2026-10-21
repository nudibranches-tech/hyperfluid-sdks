// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AuthzOrganizationPolicyRevokedLog,
  AuthzOrganizationPolicyRevokedLogSerializer,
} from "./authzOrganizationPolicyRevokedLog.js";
/**
 * A guardrail (`organization_policy`) was removed by cascade-GC when its
 * resource subtree was deleted. Audited because dropping a deny-unless
 * guardrail *widens* access.
 */
export interface AuditLogEventAuthzOrganizationPolicyRevokedVariant {
  data: AuthzOrganizationPolicyRevokedLog;
  type: "authz_organization_policy_revoked";
}

/** Converts `AuditLogEventAuthzOrganizationPolicyRevokedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAuthzOrganizationPolicyRevokedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAuthzOrganizationPolicyRevokedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AuthzOrganizationPolicyRevokedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "authz_organization_policy_revoked")
          : "authz_organization_policy_revoked",
    };
  },

  serialize(value: AuditLogEventAuthzOrganizationPolicyRevokedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AuthzOrganizationPolicyRevokedLogSerializer.serialize(value.data),
      type: value.type ?? "authz_organization_policy_revoked",
    };
  },
};
