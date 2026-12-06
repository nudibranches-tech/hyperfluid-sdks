// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject } from "../decode.js";
/**
 * The sandbox's live usage against the limits of its size. A field is
 * `null` when it could not be measured (no metrics-server, a failed exec, no
 * limit set); a CPU of 0 is an idle sandbox.
 */
export interface CodeSessionResources {
  cpuLimitMillicores?: number | null | undefined;
  /** CPU used, summed over the pod's containers. */
  cpuMillicores?: number | null | undefined;
  diskTotalBytes?: number | null | undefined;
  /** Used and total size of the workspace volume. */
  diskUsedBytes?: number | null | undefined;
  /** When the sandbox was measured; readings are shared for a few seconds. */
  measuredAt: Date;
  /** Memory used, summed over the pod's containers. */
  memoryBytes?: number | null | undefined;
  memoryLimitBytes?: number | null | undefined;
}

/** Converts `CodeSessionResources` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionResourcesSerializer = {
  parse(json: any, path = "$"): CodeSessionResources {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cpu_limit_millicores",
        "cpu_millicores",
        "disk_total_bytes",
        "disk_used_bytes",
        "measured_at",
        "memory_bytes",
        "memory_limit_bytes",
      ]),
      cpuLimitMillicores:
        json["cpu_limit_millicores"] != null
          ? decodeInteger(json["cpu_limit_millicores"], path, "cpu_limit_millicores")
          : json["cpu_limit_millicores"],
      cpuMillicores:
        json["cpu_millicores"] != null
          ? decodeInteger(json["cpu_millicores"], path, "cpu_millicores")
          : json["cpu_millicores"],
      diskTotalBytes:
        json["disk_total_bytes"] != null
          ? decodeInteger(json["disk_total_bytes"], path, "disk_total_bytes")
          : json["disk_total_bytes"],
      diskUsedBytes:
        json["disk_used_bytes"] != null
          ? decodeInteger(json["disk_used_bytes"], path, "disk_used_bytes")
          : json["disk_used_bytes"],
      measuredAt: decodeDateTime(json["measured_at"], path, "measured_at"),
      memoryBytes:
        json["memory_bytes"] != null
          ? decodeInteger(json["memory_bytes"], path, "memory_bytes")
          : json["memory_bytes"],
      memoryLimitBytes:
        json["memory_limit_bytes"] != null
          ? decodeInteger(json["memory_limit_bytes"], path, "memory_limit_bytes")
          : json["memory_limit_bytes"],
    };
  },

  serialize(value: CodeSessionResources): any {
    return {
      ...extraProperties(value, [
        "cpuLimitMillicores",
        "cpuMillicores",
        "diskTotalBytes",
        "diskUsedBytes",
        "measuredAt",
        "memoryBytes",
        "memoryLimitBytes",
      ]),
      cpu_limit_millicores: value.cpuLimitMillicores,
      cpu_millicores: value.cpuMillicores,
      disk_total_bytes: value.diskTotalBytes,
      disk_used_bytes: value.diskUsedBytes,
      measured_at: value.measuredAt,
      memory_bytes: value.memoryBytes,
      memory_limit_bytes: value.memoryLimitBytes,
    };
  },
};
