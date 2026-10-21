// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * Explicit CPU + memory for a "custom" flavor (#4275) — the alternative to
 * `resource_tier` for a customer whose workload sits between two catalog
 * tiers. Mutually exclusive with `resource_tier` on the request body: a
 * request setting both is rejected by [`resolve_resource_requirements`].
 */
export interface CustomResourceInput {
  /**
   * Sold/billed CPU entitlement, in millicores. Bounded by
   * [`CUSTOM_CPU_MILLIS_MIN`]..=[`CUSTOM_CPU_MILLIS_MAX`] — the same span
   * the tier catalog itself covers. Request and limit are derived from
   * this value exactly like a tier's sold number (see
   * [`custom_resource_requirements`]).
   */
  cpuMillis: number;
  /**
   * Memory, in MiB. Bounded by
   * [`CUSTOM_MEMORY_MIB_MIN`]..=[`CUSTOM_MEMORY_MIB_MAX`]. Request and
   * limit are both set to this value — memory never gets a burst ceiling,
   * the same rule every tier follows.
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
