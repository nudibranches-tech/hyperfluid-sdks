// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface UserPoolClientCredentials {
  clientId: string;
  clientSecret?: string | null | undefined;
  issuer?: string | null | undefined;
}

/** Converts `UserPoolClientCredentials` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolClientCredentialsSerializer = {
  parse(json: any, path = "$"): UserPoolClientCredentials {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["client_id", "client_secret", "issuer"]),
      clientId: decodeString(json["client_id"], path, "client_id"),
      clientSecret:
        json["client_secret"] != null
          ? decodeString(json["client_secret"], path, "client_secret")
          : json["client_secret"],
      issuer:
        json["issuer"] != null
          ? decodeString(json["issuer"], path, "issuer")
          : json["issuer"],
    };
  },

  serialize(value: UserPoolClientCredentials): any {
    return {
      ...extraProperties(value, ["clientId", "clientSecret", "issuer"]),
      client_id: value.clientId,
      client_secret: value.clientSecret,
      issuer: value.issuer,
    };
  },
};
