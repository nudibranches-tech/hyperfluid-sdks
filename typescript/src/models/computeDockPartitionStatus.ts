// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Live node counts for one partition. */
export interface ComputeDockPartitionStatus {
  /** Partition name, as in the compute dock's spec. */
  name: string;
  /** Compute nodes currently `Ready`. */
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
