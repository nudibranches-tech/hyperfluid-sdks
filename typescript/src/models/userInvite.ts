// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A user created by invitation: they get an email to verify their address
 * and set a password.
 */
export interface UserInvite {
  email: string;
  firstName?: string | null | undefined;
  lastName?: string | null | undefined;
}

/** Converts `UserInvite` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserInviteSerializer = {
  parse(json: any, path = "$"): UserInvite {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["email", "first_name", "last_name"]),
      email: decodeString(json["email"], path, "email"),
      firstName:
        json["first_name"] != null
          ? decodeString(json["first_name"], path, "first_name")
          : json["first_name"],
      lastName:
        json["last_name"] != null
          ? decodeString(json["last_name"], path, "last_name")
          : json["last_name"],
    };
  },

  serialize(value: UserInvite): any {
    return {
      ...extraProperties(value, ["email", "firstName", "lastName"]),
      email: value.email,
      first_name: value.firstName,
      last_name: value.lastName,
    };
  },
};
