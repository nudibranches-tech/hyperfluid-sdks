// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The envelope a `custom` flavor must fit in, as quantity strings. */
export interface CustomFlavorBoundsDto {
  cpuMax: string;
  cpuMin: string;
  diskMax: string;
  diskMin: string;
  memoryMax: string;
  memoryMin: string;
}

/** Converts `CustomFlavorBoundsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomFlavorBoundsDtoSerializer = {
  parse(json: any, path = "$"): CustomFlavorBoundsDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cpu_max",
        "cpu_min",
        "disk_max",
        "disk_min",
        "memory_max",
        "memory_min",
      ]),
      cpuMax: decodeString(json["cpu_max"], path, "cpu_max"),
      cpuMin: decodeString(json["cpu_min"], path, "cpu_min"),
      diskMax: decodeString(json["disk_max"], path, "disk_max"),
      diskMin: decodeString(json["disk_min"], path, "disk_min"),
      memoryMax: decodeString(json["memory_max"], path, "memory_max"),
      memoryMin: decodeString(json["memory_min"], path, "memory_min"),
    };
  },

  serialize(value: CustomFlavorBoundsDto): any {
    return {
      ...extraProperties(value, [
        "cpuMax",
        "cpuMin",
        "diskMax",
        "diskMin",
        "memoryMax",
        "memoryMin",
      ]),
      cpu_max: value.cpuMax,
      cpu_min: value.cpuMin,
      disk_max: value.diskMax,
      disk_min: value.diskMin,
      memory_max: value.memoryMax,
      memory_min: value.memoryMin,
    };
  },
};
