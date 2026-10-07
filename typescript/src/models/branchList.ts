// this file is @generated
import { extraProperties } from "../json.js";

export interface BranchList {
  /** All local branches, current included. */
  branches: string[];
  /** The currently checked-out branch. */
  current: string;
}

/** Converts `BranchList` values from (`parse`) and to (`serialize`) their JSON form. */
export const BranchListSerializer = {
  parse(json: any): BranchList {
    return {
      ...extraProperties(json, ["branches", "current"]),
      branches: json["branches"],
      current: json["current"],
    };
  },

  serialize(value: BranchList): any {
    return {
      ...extraProperties(value, ["branches", "current"]),
      branches: value.branches,
      current: value.current,
    };
  },
};
