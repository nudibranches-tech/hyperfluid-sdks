// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Live node counts for one partition, mirrored from the CRD status by the
 * operator. Deliberately typed rather than passed through as raw JSON: this is
 * the only per-partition readiness signal the console and `hfctl` have.
 */
export interface ComputeDockPartitionStatus {
  /** Partition name, matching the dock's CRD spec. */
  name: string;
  /**
   * Compute nodes currently `Ready`.
   *
   * The alias is load-bearing: the operator serialises the CRD's
   * `PartitionStatus` into the jsonb column, and that type is camelCase. No
   * `serde(default)` on purpose — a shape this can no longer read must
   * surface as "no counts yet", never as a confident `0`.
   */
  readyNodes: number;
  /** Desired replicas for this partition. */
  totalNodes: number;
}

/** Converts `ComputeDockPartitionStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComputeDockPartitionStatusSerializer = {
  parse(json: any, path = "$"): ComputeDockPartitionStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "ready_nodes", "total_nodes"]),
      name: decodeString(json["name"], path, "name"),
      readyNodes: decodeInteger(json["ready_nodes"], path, "ready_nodes"),
      totalNodes: decodeInteger(json["total_nodes"], path, "total_nodes"),
    };
  },

  serialize(value: ComputeDockPartitionStatus): any {
    return {
      ...extraProperties(value, ["name", "readyNodes", "totalNodes"]),
      name: value.name,
      ready_nodes: value.readyNodes,
      total_nodes: value.totalNodes,
    };
  },
};
