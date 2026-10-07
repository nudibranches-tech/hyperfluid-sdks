// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface User {
  createdAt: Date;
  email: string;
  firstName: string;
  id: string;
  lastName: string;
}

/** Converts `User` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserSerializer = {
  parse(json: any): User {
    return {
      ...extraProperties(json, ["created_at", "email", "first_name", "id", "last_name"]),
      createdAt: parseDateTime(json["created_at"]),
      email: json["email"],
      firstName: json["first_name"],
      id: json["id"],
      lastName: json["last_name"],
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
