// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateUser {
  email: string;
  firstName: string;
  lastName: string;
  oauthId: string;
  organizationId?: string | null | undefined;
}

/** Converts `CreateUser` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateUserSerializer = {
  parse(json: any): CreateUser {
    return {
      ...extraProperties(json, [
        "email",
        "first_name",
        "last_name",
        "oauth_id",
        "organization_id",
      ]),
      email: json["email"],
      firstName: json["first_name"],
      lastName: json["last_name"],
      oauthId: json["oauth_id"],
      organizationId: json["organization_id"],
    };
  },

  serialize(value: CreateUser): any {
    return {
      ...extraProperties(value, [
        "email",
        "firstName",
        "lastName",
        "oauthId",
        "organizationId",
      ]),
      email: value.email,
      first_name: value.firstName,
      last_name: value.lastName,
      oauth_id: value.oauthId,
      organization_id: value.organizationId,
    };
  },
};
