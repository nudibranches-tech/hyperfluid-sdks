// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type InstanceUsageDto, InstanceUsageDtoSerializer } from "./instanceUsageDto.js";
import { type MetricPointDto, MetricPointDtoSerializer } from "./metricPointDto.js";

export interface ContainerAppUsageDto {
  appId: string;
  /**
   * The vCPU sold per instance, in millicores: what a CPU percentage is
   * read against. The instance may burst a little above it.
   */
  cpuAllocationMillicores: number;
  /**
   * CPU in use, in millicores, summed over the app's instances. Every
   * container of an instance counts, sidecars included, as on the app's
   * own metrics panels.
   */
  cpuMillicores: MetricPointDto[];
  /** Instances running at the end of the range, with their latest figures. */
  instances: InstanceUsageDto[];
  /**
   * The memory limit of each instance, in MiB. An instance that reaches it
   * is killed and restarted.
   */
  memoryLimitMib: number;
  /**
   * Memory working set, in MiB, summed over the app's instances (every
   * container, sidecars included). Read against `memory_limit_mib`, the
   * app container's own limit, it slightly overstates how close the app
   * is to being killed when it runs a sidecar.
   */
  memoryMib: MetricPointDto[];
  /** Container restarts over the range, replaced instances included. */
  restarts: number;
}

/** Converts `ContainerAppUsageDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppUsageDtoSerializer = {
  parse(json: any, path = "$"): ContainerAppUsageDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "app_id",
        "cpu_allocation_millicores",
        "cpu_millicores",
        "instances",
        "memory_limit_mib",
        "memory_mib",
        "restarts",
      ]),
      appId: decodeString(json["app_id"], path, "app_id"),
      cpuAllocationMillicores: decodeInteger(
        json["cpu_allocation_millicores"],
        path,
        "cpu_allocation_millicores"
      ),
      cpuMillicores: decodeList(
        json["cpu_millicores"],
        path,
        "cpu_millicores",
        (item: any, p: string, i: number) =>
          MetricPointDtoSerializer.parse(item, decodePath(p, i))
      ),
      instances: decodeList(
        json["instances"],
        path,
        "instances",
        (item: any, p: string, i: number) =>
          InstanceUsageDtoSerializer.parse(item, decodePath(p, i))
      ),
      memoryLimitMib: decodeInteger(json["memory_limit_mib"], path, "memory_limit_mib"),
      memoryMib: decodeList(
        json["memory_mib"],
        path,
        "memory_mib",
        (item: any, p: string, i: number) =>
          MetricPointDtoSerializer.parse(item, decodePath(p, i))
      ),
      restarts: decodeInteger(json["restarts"], path, "restarts"),
    };
  },

  serialize(value: ContainerAppUsageDto): any {
    return {
      ...extraProperties(value, [
        "appId",
        "cpuAllocationMillicores",
        "cpuMillicores",
        "instances",
        "memoryLimitMib",
        "memoryMib",
        "restarts",
      ]),
      app_id: value.appId,
      cpu_allocation_millicores: value.cpuAllocationMillicores,
      cpu_millicores: value.cpuMillicores.map((item: any) =>
        MetricPointDtoSerializer.serialize(item)
      ),
      instances: value.instances.map((item: any) =>
        InstanceUsageDtoSerializer.serialize(item)
      ),
      memory_limit_mib: value.memoryLimitMib,
      memory_mib: value.memoryMib.map((item: any) =>
        MetricPointDtoSerializer.serialize(item)
      ),
      restarts: value.restarts,
    };
  },
};
