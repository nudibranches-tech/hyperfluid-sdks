// this file is @generated
import { extraProperties } from "../json.js";
/** A branch the user can pick after settling on a repo. */
export interface ScmBranch {
  name: string;
  protected: boolean;
}

/** Converts `ScmBranch` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmBranchSerializer = {
  parse(json: any): ScmBranch {
    return {
      ...extraProperties(json, ["name", "protected"]),
      name: json["name"],
      protected: json["protected"],
    };
  },

  serialize(value: ScmBranch): any {
    return {
      ...extraProperties(value, ["name", "protected"]),
      name: value.name,
      protected: value.protected,
    };
  },
};
