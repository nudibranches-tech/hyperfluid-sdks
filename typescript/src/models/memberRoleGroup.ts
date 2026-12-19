// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The group a role binding comes through. */
export interface MemberRoleGroup {
  id: string;
  name: string;
}

/** Converts `MemberRoleGroup` values from (`parse`) and to (`serialize`) their JSON form. */
export const MemberRoleGroupSerializer = {
  parse(json: any, path = "$"): MemberRoleGroup {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name"]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: MemberRoleGroup): any {
    return {
      ...extraProperties(value, ["id", "name"]),
      id: value.id,
      name: value.name,
    };
  },
};
