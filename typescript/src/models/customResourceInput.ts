// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * Explicit CPU + memory for a "custom" flavor — the alternative to `resource_tier` for a
 * customer whose workload sits between two catalog tiers. Mutually exclusive with `resource_tier`:
 * a request setting both is refused.
 */
export interface CustomResourceInput {
  /**
   * Sold/billed CPU entitlement, in millicores. From 50 to 8000. The request and the limit are
   * derived from it, as for a tier.
   */
  cpuMillis: number;
  /**
   * Memory, in MiB. From 64 to 8192. Request and limit are both set to this value — memory never
   * gets a burst ceiling, the same rule every tier follows.
   */
  memoryMib: number;
}

/** Converts `CustomResourceInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomResourceInputSerializer = {
  parse(json: any, path = "$"): CustomResourceInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cpu_millis", "memory_mib"]),
      cpuMillis: decodeInteger(json["cpu_millis"], path, "cpu_millis"),
      memoryMib: decodeInteger(json["memory_mib"], path, "memory_mib"),
    };
  },

  serialize(value: CustomResourceInput): any {
    return {
      ...extraProperties(value, ["cpuMillis", "memoryMib"]),
      cpu_millis: value.cpuMillis,
      memory_mib: value.memoryMib,
    };
  },
};
