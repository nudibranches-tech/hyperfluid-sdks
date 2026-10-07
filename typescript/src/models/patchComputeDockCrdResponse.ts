// this file is @generated
import { extraProperties } from "../json.js";

export interface PatchComputeDockCrdResponse {
  /**
   * Partition names this patch dropped from `spec.slurm.partitions` that
   * are STILL RUNNING nodes (and still billing): a `partitions` full
   * replace only stops the operator from referencing a name going
   * forward, it does not delete the NodeSet. The operator prunes the
   * orphaned NodeSet on its own reconcile schedule; a name here stops
   * appearing once that teardown lands (a subsequent `GET` also drops it
   * from the live `partitions` status). Always empty when this patch left
   * `partitions` untouched.
   */
  orphanedPartitions: string[];
}

/** Converts `PatchComputeDockCrdResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchComputeDockCrdResponseSerializer = {
  parse(json: any): PatchComputeDockCrdResponse {
    return {
      ...extraProperties(json, ["orphaned_partitions"]),
      orphanedPartitions: json["orphaned_partitions"],
    };
  },

  serialize(value: PatchComputeDockCrdResponse): any {
    return {
      ...extraProperties(value, ["orphanedPartitions"]),
      orphaned_partitions: value.orphanedPartitions,
    };
  },
};
