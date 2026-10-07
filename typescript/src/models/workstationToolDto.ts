// this file is @generated
import { extraProperties } from "../json.js";

export interface WorkstationToolDto {
  /** Package manager: `apt`, `pip`, `pipx`, `npm`, `cargo`. */
  manager: string;
  /** Package name as recognised by the package manager. */
  name: string;
}

/** Converts `WorkstationToolDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationToolDtoSerializer = {
  parse(json: any): WorkstationToolDto {
    return {
      ...extraProperties(json, ["manager", "name"]),
      manager: json["manager"],
      name: json["name"],
    };
  },

  serialize(value: WorkstationToolDto): any {
    return {
      ...extraProperties(value, ["manager", "name"]),
      manager: value.manager,
      name: value.name,
    };
  },
};
