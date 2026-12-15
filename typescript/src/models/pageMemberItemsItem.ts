// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface PageMemberItemsItem {
  connections: string[];
  email?: string | null | undefined;
  firstName?: string | null | undefined;
  lastName?: string | null | undefined;
  roles: string[];
  userId: string;
}

/** Converts `PageMemberItemsItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const PageMemberItemsItemSerializer = {
  parse(json: any, path = "$"): PageMemberItemsItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connections",
        "email",
        "first_name",
        "last_name",
        "roles",
        "user_id",
      ]),
      connections: decodeList(
        json["connections"],
        path,
        "connections",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      email:
        json["email"] != null
          ? decodeString(json["email"], path, "email")
          : json["email"],
      firstName:
        json["first_name"] != null
          ? decodeString(json["first_name"], path, "first_name")
          : json["first_name"],
      lastName:
        json["last_name"] != null
          ? decodeString(json["last_name"], path, "last_name")
          : json["last_name"],
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: PageMemberItemsItem): any {
    return {
      ...extraProperties(value, [
        "connections",
        "email",
        "firstName",
        "lastName",
        "roles",
        "userId",
      ]),
      connections: value.connections,
      email: value.email,
      first_name: value.firstName,
      last_name: value.lastName,
      roles: value.roles,
      user_id: value.userId,
    };
  },
};
