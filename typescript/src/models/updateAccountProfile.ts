// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface UpdateAccountProfile {
  firstName: string;
  lastName: string;
}

/** Converts `UpdateAccountProfile` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateAccountProfileSerializer = {
  parse(json: any, path = "$"): UpdateAccountProfile {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["first_name", "last_name"]),
      firstName: decodeString(json["first_name"], path, "first_name"),
      lastName: decodeString(json["last_name"], path, "last_name"),
    };
  },

  serialize(value: UpdateAccountProfile): any {
    return {
      ...extraProperties(value, ["firstName", "lastName"]),
      first_name: value.firstName,
      last_name: value.lastName,
    };
  },
};
