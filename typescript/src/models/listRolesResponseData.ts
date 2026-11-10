// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type Role, RoleSerializer } from "./role.js";

export interface ListRolesResponseData {
  roles: Role[];
}

/** Converts `ListRolesResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListRolesResponseDataSerializer = {
  parse(json: any, path = "$"): ListRolesResponseData {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["roles"]),
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        RoleSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListRolesResponseData): any {
    return {
      ...extraProperties(value, ["roles"]),
      roles: value.roles.map((item: any) => RoleSerializer.serialize(item)),
    };
  },
};
