// this file is @generated
import { extraProperties } from "../json.js";

export interface ComputeDockCrdPartition {
  cpu: string;
  default: boolean;
  gpu?: number | null | undefined;
  memory: string;
  name: string;
  nodeMax: number;
  nodeMin: number;
  walltimeMax?: string | null | undefined;
}

/** Converts `ComputeDockCrdPartition` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComputeDockCrdPartitionSerializer = {
  parse(json: any): ComputeDockCrdPartition {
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
      cpu: json["cpu"],
      default: json["default"],
      gpu: json["gpu"],
      memory: json["memory"],
      name: json["name"],
      nodeMax: json["node_max"],
      nodeMin: json["node_min"],
      walltimeMax: json["walltime_max"],
    };
  },

  serialize(value: ComputeDockCrdPartition): any {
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
