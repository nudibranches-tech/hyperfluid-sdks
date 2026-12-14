// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface MemberRoles {
  roles: string[];
}

/** Converts `MemberRoles` values from (`parse`) and to (`serialize`) their JSON form. */
export const MemberRolesSerializer = {
  parse(json: any, path = "$"): MemberRoles {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["roles"]),
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: MemberRoles): any {
    return {
      ...extraProperties(value, ["roles"]),
      roles: value.roles,
    };
  },
};
