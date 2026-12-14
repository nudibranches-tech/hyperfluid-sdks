// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The team created with a node: the caller is its first member, others are invited later. */
export interface NewOwnerTeam {
  /** 1 to 120 characters, unique among the organization's teams (409 `team_name_taken`). */
  name: string;
}

/** Converts `NewOwnerTeam` values from (`parse`) and to (`serialize`) their JSON form. */
export const NewOwnerTeamSerializer = {
  parse(json: any, path = "$"): NewOwnerTeam {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name"]),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: NewOwnerTeam): any {
    return {
      ...extraProperties(value, ["name"]),
      name: value.name,
    };
  },
};
