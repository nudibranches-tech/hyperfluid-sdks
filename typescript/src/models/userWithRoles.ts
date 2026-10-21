// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type Role, RoleSerializer } from "./role.js";
import { type User, UserSerializer } from "./user.js";

export interface UserWithRoles extends User {
  roles: Role[];
}

/** Converts `UserWithRoles` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserWithRolesSerializer = {
  parse(json: any, path = "$"): UserWithRoles {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "roles",
        "created_at",
        "email",
        "first_name",
        "id",
        "last_name",
      ]),
      ...pickProperties(UserSerializer.parse(json, path), [
        "createdAt",
        "email",
        "firstName",
        "id",
        "lastName",
      ]),
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        RoleSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: UserWithRoles): any {
    return {
      ...extraProperties(value, [
        "roles",
        "createdAt",
        "email",
        "firstName",
        "id",
        "lastName",
      ]),
      ...pickProperties(UserSerializer.serialize(value), [
        "created_at",
        "email",
        "first_name",
        "id",
        "last_name",
      ]),
      roles: value.roles.map((item: any) => RoleSerializer.serialize(item)),
    };
  },
};
