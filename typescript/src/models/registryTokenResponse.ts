// this file is @generated
import { extraProperties } from "../json.js";
/** Docker token-auth success body (returned by the real impl in #2294). */
export interface RegistryTokenResponse {
  accessToken: string;
  expiresIn: number;
  issuedAt: string;
  token: string;
}

/** Converts `RegistryTokenResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegistryTokenResponseSerializer = {
  parse(json: any): RegistryTokenResponse {
    return {
      ...extraProperties(json, ["access_token", "expires_in", "issued_at", "token"]),
      accessToken: json["access_token"],
      expiresIn: json["expires_in"],
      issuedAt: json["issued_at"],
      token: json["token"],
    };
  },

  serialize(value: RegistryTokenResponse): any {
    return {
      ...extraProperties(value, ["accessToken", "expiresIn", "issuedAt", "token"]),
      access_token: value.accessToken,
      expires_in: value.expiresIn,
      issued_at: value.issuedAt,
      token: value.token,
    };
  },
};
