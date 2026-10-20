// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): ComputeDockCrdPartition {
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
      cpu: decodeString(json["cpu"], path, "cpu"),
      default: decodeBoolean(json["default"], path, "default"),
      gpu: json["gpu"] != null ? decodeInteger(json["gpu"], path, "gpu") : json["gpu"],
      memory: decodeString(json["memory"], path, "memory"),
      name: decodeString(json["name"], path, "name"),
      nodeMax: decodeInteger(json["node_max"], path, "node_max"),
      nodeMin: decodeInteger(json["node_min"], path, "node_min"),
      walltimeMax:
        json["walltime_max"] != null
          ? decodeString(json["walltime_max"], path, "walltime_max")
          : json["walltime_max"],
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
