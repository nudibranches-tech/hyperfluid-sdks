// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface User {
  createdAt: Date;
  email: string;
  firstName: string;
  id: string;
  lastName: string;
}

/** Converts `User` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserSerializer = {
  parse(json: any, path = "$"): User {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["created_at", "email", "first_name", "id", "last_name"]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      email: decodeString(json["email"], path, "email"),
      firstName: decodeString(json["first_name"], path, "first_name"),
      id: decodeString(json["id"], path, "id"),
      lastName: decodeString(json["last_name"], path, "last_name"),
    };
  },

  serialize(value: User): any {
    return {
      ...extraProperties(value, ["createdAt", "email", "firstName", "id", "lastName"]),
      created_at: value.createdAt,
      email: value.email,
      first_name: value.firstName,
      id: value.id,
      last_name: value.lastName,
    };
  },
};
