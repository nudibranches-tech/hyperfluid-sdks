// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ResourceTier, ResourceTierSerializer } from "./resourceTier.js";
/**
 * One row of the tier catalog: the resources a new container app gets with this tier, and its
 * bonus.
 */
export interface ResourceTierCatalogEntry {
  /**
   * The free burst given away above the sold envelope
   * (`cpu_limit_millis - entitlement_cpu_millis`).
   */
  bonusCpuMillis: number;
  /**
   * The burst ceiling, in millicores: derived from `entitlement_cpu_millis` by the platform's
   * settings, with a minimum.
   */
  cpuLimitMillis: number;
  /**
   * What the scheduler reserves, in millicores: the share of `entitlement_cpu_millis` set by the
   * platform.
   */
  cpuRequestMillis: number;
  /** What the customer buys and is billed for. */
  entitlementCpuMillis: number;
  /** Memory request and limit (equal — RAM does not get a burst ceiling). */
  memory: string;
  tier: ResourceTier | (string & {});
}

/** Converts `ResourceTierCatalogEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceTierCatalogEntrySerializer = {
  parse(json: any, path = "$"): ResourceTierCatalogEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bonus_cpu_millis",
        "cpu_limit_millis",
        "cpu_request_millis",
        "entitlement_cpu_millis",
        "memory",
        "tier",
      ]),
      bonusCpuMillis: decodeInteger(json["bonus_cpu_millis"], path, "bonus_cpu_millis"),
      cpuLimitMillis: decodeInteger(json["cpu_limit_millis"], path, "cpu_limit_millis"),
      cpuRequestMillis: decodeInteger(
        json["cpu_request_millis"],
        path,
        "cpu_request_millis"
      ),
      entitlementCpuMillis: decodeInteger(
        json["entitlement_cpu_millis"],
        path,
        "entitlement_cpu_millis"
      ),
      memory: decodeString(json["memory"], path, "memory"),
      tier: ResourceTierSerializer.parse(json["tier"], decodePath(path, "tier")),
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
