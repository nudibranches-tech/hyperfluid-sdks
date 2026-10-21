// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateUser {
  email: string;
  firstName: string;
  lastName: string;
  oauthId: string;
  organizationId?: string | null | undefined;
}

/** Converts `CreateUser` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateUserSerializer = {
  parse(json: any, path = "$"): CreateUser {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "email",
        "first_name",
        "last_name",
        "oauth_id",
        "organization_id",
      ]),
      email: decodeString(json["email"], path, "email"),
      firstName: decodeString(json["first_name"], path, "first_name"),
      lastName: decodeString(json["last_name"], path, "last_name"),
      oauthId: decodeString(json["oauth_id"], path, "oauth_id"),
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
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
