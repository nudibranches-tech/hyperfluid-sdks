// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Live resource usage for a workstation pod. Every field is independently
 * nullable: a `null` means "couldn't be measured right now" (metrics-server
 * unavailable, exec failed, no limit set), not zero.
 */
export interface DevWorkstationMetrics {
  /** Sum of container CPU limits, in millicores. `null` when no limit is set. */
  cpuLimitMillicores?: number | null | undefined;
  /**
   * CPU currently used, in millicores. From the metrics API when available,
   * otherwise sampled from the container cgroup. `null` only when both fail.
   */
  cpuMillicores?: number | null | undefined;
  /** Total bytes of the `/workspace` volume. `null` when the `df` exec failed. */
  diskTotalBytes?: number | null | undefined;
  /** Bytes used on the `/workspace` volume. `null` when the `df` exec failed. */
  diskUsedBytes?: number | null | undefined;
  /**
   * Memory currently used, in bytes. From the metrics API when available,
   * otherwise read from the container cgroup. `null` only when both fail.
   */
  memoryBytes?: number | null | undefined;
  /** Sum of container memory limits, in bytes. `null` when no limit is set. */
  memoryLimitBytes?: number | null | undefined;
}

/** Converts `DevWorkstationMetrics` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationMetricsSerializer = {
  parse(json: any): DevWorkstationMetrics {
    return {
      ...extraProperties(json, [
        "cpu_limit_millicores",
        "cpu_millicores",
        "disk_total_bytes",
        "disk_used_bytes",
        "memory_bytes",
        "memory_limit_bytes",
      ]),
      cpuLimitMillicores: json["cpu_limit_millicores"],
      cpuMillicores: json["cpu_millicores"],
      diskTotalBytes: json["disk_total_bytes"],
      diskUsedBytes: json["disk_used_bytes"],
      memoryBytes: json["memory_bytes"],
      memoryLimitBytes: json["memory_limit_bytes"],
    };
  },

  serialize(value: DevWorkstationMetrics): any {
    return {
      ...extraProperties(value, [
        "cpuLimitMillicores",
        "cpuMillicores",
        "diskTotalBytes",
        "diskUsedBytes",
        "memoryBytes",
        "memoryLimitBytes",
      ]),
      cpu_limit_millicores: value.cpuLimitMillicores,
      cpu_millicores: value.cpuMillicores,
      disk_total_bytes: value.diskTotalBytes,
      disk_used_bytes: value.diskUsedBytes,
      memory_bytes: value.memoryBytes,
      memory_limit_bytes: value.memoryLimitBytes,
    };
  },
};
