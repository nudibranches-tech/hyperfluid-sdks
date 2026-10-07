// this file is @generated
import { extraProperties } from "../json.js";
import { type ResourceTier, ResourceTierSerializer } from "./resourceTier.js";
/**
 * One row of the tier catalog: everything `ResourceTier::to_resource_requirements`
 * would put on a new container app's CRD spec, plus the derived bonus,
 * spelled out for direct display rather than requiring the frontend to
 * parse `"312m"`-style quantity strings.
 */
export interface ResourceTierCatalogEntry {
  /**
   * The free burst given away above the sold envelope
   * (`cpu_limit_millis - entitlement_cpu_millis`).
   */
  bonusCpuMillis: number;
  /**
   * The burst ceiling: `CaasTierConfig::limit_ratio` of
   * `entitlement_cpu_millis`, floored at `CaasTierConfig::limit_floor_millis`.
   */
  cpuLimitMillis: number;
  /**
   * What the scheduler actually reserves: `CaasTierConfig::reserved_ratio`
   * of `entitlement_cpu_millis`.
   */
  cpuRequestMillis: number;
  /** What the customer buys and is billed for (ADR-0012 `× replicas`). */
  entitlementCpuMillis: number;
  /** Memory request and limit (equal — RAM does not get a burst ceiling). */
  memory: string;
  tier: ResourceTier;
}

/** Converts `ResourceTierCatalogEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceTierCatalogEntrySerializer = {
  parse(json: any): ResourceTierCatalogEntry {
    return {
      ...extraProperties(json, [
        "bonus_cpu_millis",
        "cpu_limit_millis",
        "cpu_request_millis",
        "entitlement_cpu_millis",
        "memory",
        "tier",
      ]),
      bonusCpuMillis: json["bonus_cpu_millis"],
      cpuLimitMillis: json["cpu_limit_millis"],
      cpuRequestMillis: json["cpu_request_millis"],
      entitlementCpuMillis: json["entitlement_cpu_millis"],
      memory: json["memory"],
      tier: ResourceTierSerializer.parse(json["tier"]),
    };
  },

  serialize(value: ResourceTierCatalogEntry): any {
    return {
      ...extraProperties(value, [
        "bonusCpuMillis",
        "cpuLimitMillis",
        "cpuRequestMillis",
        "entitlementCpuMillis",
        "memory",
        "tier",
      ]),
      bonus_cpu_millis: value.bonusCpuMillis,
      cpu_limit_millis: value.cpuLimitMillis,
      cpu_request_millis: value.cpuRequestMillis,
      entitlement_cpu_millis: value.entitlementCpuMillis,
      memory: value.memory,
      tier: ResourceTierSerializer.serialize(value.tier),
    };
  },
};
