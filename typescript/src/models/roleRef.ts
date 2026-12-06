// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The role carrying an access. */
export interface RoleRef {
  id: string;
  name?: string | null | undefined;
}

/** Converts `RoleRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const RoleRefSerializer = {
  parse(json: any, path = "$"): RoleRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name"]),
      id: decodeString(json["id"], path, "id"),
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
    };
  },

  serialize(value: RoleRef): any {
    return {
      ...extraProperties(value, ["id", "name"]),
      id: value.id,
      name: value.name,
    };
  },
};
