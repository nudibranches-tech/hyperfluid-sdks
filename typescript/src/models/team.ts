// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An authz group, as a team. */
export interface Team {
  id: string;
  name: string;
}

/** Converts `Team` values from (`parse`) and to (`serialize`) their JSON form. */
export const TeamSerializer = {
  parse(json: any, path = "$"): Team {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name"]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: Team): any {
    return {
      ...extraProperties(value, ["id", "name"]),
      id: value.id,
      name: value.name,
    };
  },
};
