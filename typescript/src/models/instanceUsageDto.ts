// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject, decodeString } from "../decode.js";

export interface InstanceUsageDto {
  cpuMillicores?: number | null | undefined;
  memoryMib?: number | null | undefined;
  name: string;
  /** Container restarts of this instance over the range. */
  restarts: number;
}

/** Converts `InstanceUsageDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstanceUsageDtoSerializer = {
  parse(json: any, path = "$"): InstanceUsageDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cpu_millicores", "memory_mib", "name", "restarts"]),
      cpuMillicores:
        json["cpu_millicores"] != null
          ? decodeNumber(json["cpu_millicores"], path, "cpu_millicores")
          : json["cpu_millicores"],
      memoryMib:
        json["memory_mib"] != null
          ? decodeNumber(json["memory_mib"], path, "memory_mib")
          : json["memory_mib"],
      name: decodeString(json["name"], path, "name"),
      restarts: decodeInteger(json["restarts"], path, "restarts"),
    };
  },

  serialize(value: InstanceUsageDto): any {
    return {
      ...extraProperties(value, ["cpuMillicores", "memoryMib", "name", "restarts"]),
      cpu_millicores: value.cpuMillicores,
      memory_mib: value.memoryMib,
      name: value.name,
      restarts: value.restarts,
    };
  },
};
