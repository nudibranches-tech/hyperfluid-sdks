// this file is @generated
import { extraProperties } from "../json.js";

export interface AddUser {
  email: string;
}

/** Converts `AddUser` values from (`parse`) and to (`serialize`) their JSON form. */
export const AddUserSerializer = {
  parse(json: any): AddUser {
    return {
      ...extraProperties(json, ["email"]),
      email: json["email"],
    };
  },

  serialize(value: AddUser): any {
    return {
      ...extraProperties(value, ["email"]),
      email: value.email,
    };
  },
};
