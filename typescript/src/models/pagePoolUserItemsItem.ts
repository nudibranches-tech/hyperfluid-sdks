// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface PagePoolUserItemsItem {
  /** Names of the connections the user signs in with, besides a password. */
  connections: string[];
  /** Milliseconds since the epoch. */
  createdAt?: number | null | undefined;
  email?: string | null | undefined;
  emailVerified: boolean;
  enabled: boolean;
  firstName?: string | null | undefined;
  id: string;
  lastName?: string | null | undefined;
}

/** Converts `PagePoolUserItemsItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const PagePoolUserItemsItemSerializer = {
  parse(json: any, path = "$"): PagePoolUserItemsItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connections",
        "created_at",
        "email",
        "email_verified",
        "enabled",
        "first_name",
        "id",
        "last_name",
      ]),
      connections: decodeList(
        json["connections"],
        path,
        "connections",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      createdAt:
        json["created_at"] != null
          ? decodeInteger(json["created_at"], path, "created_at")
          : json["created_at"],
      email:
        json["email"] != null
          ? decodeString(json["email"], path, "email")
          : json["email"],
      emailVerified: decodeBoolean(json["email_verified"], path, "email_verified"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      firstName:
        json["first_name"] != null
          ? decodeString(json["first_name"], path, "first_name")
          : json["first_name"],
      id: decodeString(json["id"], path, "id"),
      lastName:
        json["last_name"] != null
          ? decodeString(json["last_name"], path, "last_name")
          : json["last_name"],
    };
  },

  serialize(value: PagePoolUserItemsItem): any {
    return {
      ...extraProperties(value, [
        "connections",
        "createdAt",
        "email",
        "emailVerified",
        "enabled",
        "firstName",
        "id",
        "lastName",
      ]),
      connections: value.connections,
      created_at: value.createdAt,
      email: value.email,
      email_verified: value.emailVerified,
      enabled: value.enabled,
      first_name: value.firstName,
      id: value.id,
      last_name: value.lastName,
    };
  },
};
