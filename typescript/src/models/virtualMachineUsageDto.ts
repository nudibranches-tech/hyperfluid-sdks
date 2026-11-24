// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type MetricPointDto, MetricPointDtoSerializer } from "./metricPointDto.js";

export interface VirtualMachineUsageDto {
  /** CPU in use by the guest, in millicores (1000 = one vCPU busy). */
  cpuMillicores: MetricPointDto[];
  /**
   * Memory the host holds for the guest (its QEMU working set), in MiB:
   * the guest memory it has touched, which only grows towards the VM's
   * memory until the VM restarts.
   */
  memoryMib: MetricPointDto[];
  /** The VM's name, as the VM list shows it. */
  name: string;
}

/** Converts `VirtualMachineUsageDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineUsageDtoSerializer = {
  parse(json: any, path = "$"): VirtualMachineUsageDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cpu_millicores", "memory_mib", "name"]),
      cpuMillicores: decodeList(
        json["cpu_millicores"],
        path,
        "cpu_millicores",
        (item: any, p: string, i: number) =>
          MetricPointDtoSerializer.parse(item, decodePath(p, i))
      ),
      memoryMib: decodeList(
        json["memory_mib"],
        path,
        "memory_mib",
        (item: any, p: string, i: number) =>
          MetricPointDtoSerializer.parse(item, decodePath(p, i))
      ),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: VirtualMachineUsageDto): any {
    return {
      ...extraProperties(value, ["cpuMillicores", "memoryMib", "name"]),
      cpu_millicores: value.cpuMillicores.map((item: any) =>
        MetricPointDtoSerializer.serialize(item)
      ),
      memory_mib: value.memoryMib.map((item: any) =>
        MetricPointDtoSerializer.serialize(item)
      ),
      name: value.name,
    };
  },
};
