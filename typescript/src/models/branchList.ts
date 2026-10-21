// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface BranchList {
  /** All local branches, current included. */
  branches: string[];
  /** The currently checked-out branch. */
  current: string;
}

/** Converts `BranchList` values from (`parse`) and to (`serialize`) their JSON form. */
export const BranchListSerializer = {
  parse(json: any, path = "$"): BranchList {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["branches", "current"]),
      branches: decodeList(
        json["branches"],
        path,
        "branches",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      current: decodeString(json["current"], path, "current"),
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
