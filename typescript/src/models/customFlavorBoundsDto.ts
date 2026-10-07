// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CustomFlavorBoundsDto {
    return {
      ...extraProperties(json, [
        "cpu_max",
        "cpu_min",
        "disk_max",
        "disk_min",
        "memory_max",
        "memory_min",
      ]),
      cpuMax: json["cpu_max"],
      cpuMin: json["cpu_min"],
      diskMax: json["disk_max"],
      diskMin: json["disk_min"],
      memoryMax: json["memory_max"],
      memoryMin: json["memory_min"],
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
