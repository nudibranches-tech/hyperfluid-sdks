// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RegisterInvitationRequest {
  firstName: string;
  lastName: string;
  password: string;
}

/** Converts `RegisterInvitationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterInvitationRequestSerializer = {
  parse(json: any, path = "$"): RegisterInvitationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["first_name", "last_name", "password"]),
      firstName: decodeString(json["first_name"], path, "first_name"),
      lastName: decodeString(json["last_name"], path, "last_name"),
      password: decodeString(json["password"], path, "password"),
    };
  },

  serialize(value: RegisterInvitationRequest): any {
    return {
      ...extraProperties(value, ["firstName", "lastName", "password"]),
      first_name: value.firstName,
      last_name: value.lastName,
      password: value.password,
    };
  },
};
