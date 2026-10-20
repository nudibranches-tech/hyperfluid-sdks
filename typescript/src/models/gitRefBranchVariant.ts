// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Follow the head of a branch. */
export interface GitRefBranchVariant {
  name: string;
  type: "Branch";
}

/** Converts `GitRefBranchVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const GitRefBranchVariantSerializer = {
  parse(json: any, path = "$"): GitRefBranchVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "type"]),
      name: decodeString(json["name"], path, "name"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "Branch")
          : "Branch",
    };
  },

  serialize(value: GitRefBranchVariant): any {
    return {
      ...extraProperties(value, ["name", "type"]),
      name: value.name,
      type: value.type ?? "Branch",
    };
  },
};
