// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A compute partition: a set of nodes and its Slurm partition. */
export interface PartitionInput {
  /** CPU per compute node (e.g. `"2"`). */
  cpu?: string | undefined;
  /** Whether this is the cluster's default partition. */
  default?: boolean | undefined;
  /** GPUs per compute node. Omit for CPU-only partitions. */
  gpu?: number | null | undefined;
  /** Memory per compute node (e.g. `"4Gi"`). */
  memory?: string | undefined;
  /** Partition name (DNS-1123 label, unique within the dock). */
  name: string;
  /** Maximum compute nodes (also the partition `MaxNodes` cap). */
  nodeMax?: number | undefined;
  /** Minimum running compute nodes (`0` = scale-to-zero). */
  nodeMin?: number | undefined;
  /** Maximum wall-clock time for a job (Slurm `MaxTime`, e.g. `"04:00:00"`). */
  walltimeMax?: string | null | undefined;
}

/** Converts `PartitionInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const PartitionInputSerializer = {
  parse(json: any, path = "$"): PartitionInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cpu",
        "default",
        "gpu",
        "memory",
        "name",
        "node_max",
        "node_min",
        "walltime_max",
      ]),
      cpu: json["cpu"] != null ? decodeString(json["cpu"], path, "cpu") : undefined,
      default:
        json["default"] != null
          ? decodeBoolean(json["default"], path, "default")
          : undefined,
      gpu: json["gpu"] != null ? decodeInteger(json["gpu"], path, "gpu") : json["gpu"],
      memory:
        json["memory"] != null ? decodeString(json["memory"], path, "memory") : undefined,
      name: decodeString(json["name"], path, "name"),
      nodeMax:
        json["node_max"] != null
          ? decodeInteger(json["node_max"], path, "node_max")
          : undefined,
      nodeMin:
        json["node_min"] != null
          ? decodeInteger(json["node_min"], path, "node_min")
          : undefined,
      walltimeMax:
        json["walltime_max"] != null
          ? decodeString(json["walltime_max"], path, "walltime_max")
          : json["walltime_max"],
    };
  },

  serialize(value: PartitionInput): any {
    return {
      ...extraProperties(value, [
        "cpu",
        "default",
        "gpu",
        "memory",
        "name",
        "nodeMax",
        "nodeMin",
        "walltimeMax",
      ]),
      cpu: value.cpu,
      default: value.default,
      gpu: value.gpu,
      memory: value.memory,
      name: value.name,
      node_max: value.nodeMax,
      node_min: value.nodeMin,
      walltime_max: value.walltimeMax,
    };
  },
};
