// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Predefined resource tiers for container apps.
 *
 * A tier sells ONE number — `entitlement_cpu_millis`, what the customer
 * buys and is billed for (ADR-0012 `requests × replicas`... except since
 * #3628 the *billed* request is no longer the *scheduled* request: see
 * below). `request`/`limit`/`bonus` are all DERIVED from it via
 * [`CaasTierConfig`]'s ratios, never a hand-written per-tier pair:
 *
 * ```text
 * vCPU sold  =  what the customer picks       ->  quota, invoice
 *   request  =  reserved_ratio of sold        ->  scheduler, density
 *   limit    =  max(limit_ratio * sold,
 *                    limit_floor_millis)      ->  ceiling, burst given away
 * ```
 *
 * The ratios are PLATFORM configuration ([`CaasTierConfig`]), not code —
 * they were measured on one cluster (chimera / `hyperfluid.cloud`) and must
 * not silently apply to every deployment this image ships to. Every method
 * below that derives request/limit/bonus takes the deployment's
 * `CaasTierConfig` explicitly rather than reading a hardcoded constant.
 *
 * Memory limits are always equal to memory requests — RAM does not get the
 * ceiling's gift (it is incompressible; granting headroom above the
 * reservation would make the pod evictable under pressure).
 */
export const ResourceTier = {
  Nano: "nano",
  Micro: "micro",
  Small: "small",
  Medium: "medium",
  Large: "large",
  Xlarge: "xlarge",
  Value2xlarge: "2xlarge",
  Value4xlarge: "4xlarge",
} as const;
export type ResourceTier = (typeof ResourceTier)[keyof typeof ResourceTier];

/** Converts `ResourceTier` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceTierSerializer = {
  parse(json: any, path = "$"): ResourceTier {
    return decodeString(json, path) as ResourceTier;
  },

  serialize(value: ResourceTier | (string & {})): any {
    return value;
  },
};
