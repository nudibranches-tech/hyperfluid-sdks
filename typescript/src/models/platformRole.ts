// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a platform component does for the environment (ADR-0080). Clients
 * decode it tolerantly: a later release may add a value.
 */
export const PlatformRole = {
  Monitoring: "monitoring",
  HealthCheck: "health_check",
  DatabaseOperator: "database_operator",
  KubernetesApi: "kubernetes_api",
  HyperfluidCore: "hyperfluid_core",
  Dns: "dns",
  Other: "other",
} as const;
export type PlatformRole = (typeof PlatformRole)[keyof typeof PlatformRole];

/** Converts `PlatformRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlatformRoleSerializer = {
  parse(json: any, path = "$"): PlatformRole {
    return decodeString(json, path) as PlatformRole;
  },

  serialize(value: PlatformRole | (string & {})): any {
    return value;
  },
};
