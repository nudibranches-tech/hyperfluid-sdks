// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Security rules the platform sets for an organization.
 *
 * Unlike an [`OrgFeature`](crate::domain::feature_flags::models::OrgFeature)
 * (a sellable entitlement under a Helm kill switch, with plan defaults), a
 * security policy is posture: it tightens or relaxes how a product behaves,
 * is set by platform admins only, and resolves as
 * `org override ?? platform default ?? built-in default`.
 */
export const SecurityPolicy = {
  ContainerAppsGitAutoSync: "container_apps_git_auto_sync",
} as const;
export type SecurityPolicy =
  | (typeof SecurityPolicy)[keyof typeof SecurityPolicy]
  | (string & {});

/** Converts `SecurityPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityPolicySerializer = {
  parse(json: any, path = "$"): SecurityPolicy {
    return decodeString(json, path);
  },

  serialize(value: SecurityPolicy): any {
    return value;
  },
};
