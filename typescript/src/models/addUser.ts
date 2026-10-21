// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AddUser {
  email: string;
}

/** Converts `AddUser` values from (`parse`) and to (`serialize`) their JSON form. */
export const AddUserSerializer = {
  parse(json: any, path = "$"): AddUser {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["email"]),
      email: decodeString(json["email"], path, "email"),
    };
  },

  serialize(value: AddUser): any {
    return {
      ...extraProperties(value, ["email"]),
      email: value.email,
    };
  },
};
