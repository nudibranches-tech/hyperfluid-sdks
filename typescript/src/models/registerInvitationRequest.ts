// this file is @generated
import { extraProperties } from "../json.js";

export interface RegisterInvitationRequest {
  firstName: string;
  lastName: string;
  password: string;
}

/** Converts `RegisterInvitationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterInvitationRequestSerializer = {
  parse(json: any): RegisterInvitationRequest {
    return {
      ...extraProperties(json, ["first_name", "last_name", "password"]),
      firstName: json["first_name"],
      lastName: json["last_name"],
      password: json["password"],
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
