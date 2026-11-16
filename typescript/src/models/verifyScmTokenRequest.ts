// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The candidate token of the `verify` preflight. Write-only: never logged,
 * never echoed.
 */
export interface VerifyScmTokenRequest {
  token: string;
}

/** Converts `VerifyScmTokenRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const VerifyScmTokenRequestSerializer = {
  parse(json: any, path = "$"): VerifyScmTokenRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["token"]),
      token: decodeString(json["token"], path, "token"),
    };
  },

  serialize(value: VerifyScmTokenRequest): any {
    return {
      ...extraProperties(value, ["token"]),
      token: value.token,
    };
  },
};
