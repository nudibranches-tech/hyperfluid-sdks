// this file is @generated
import { extraProperties } from "../json.js";

export interface DuplicateDashboardRequest {
  /** Name for the copy; defaults to "Copy of <name>". */
  name?: string | null | undefined;
}

/** Converts `DuplicateDashboardRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DuplicateDashboardRequestSerializer = {
  parse(json: any): DuplicateDashboardRequest {
    return {
      ...extraProperties(json, ["name"]),
      name: json["name"],
    };
  },

  serialize(value: DuplicateDashboardRequest): any {
    return {
      ...extraProperties(value, ["name"]),
      name: value.name,
    };
  },
};
