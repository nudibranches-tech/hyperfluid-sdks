// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface RevokeSessionsResponse {
  revoked: number;
}

/** Converts `RevokeSessionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RevokeSessionsResponseSerializer = {
  parse(json: any, path = "$"): RevokeSessionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["revoked"]),
      revoked: decodeInteger(json["revoked"], path, "revoked"),
    };
  },

  serialize(value: RevokeSessionsResponse): any {
    return {
      ...extraProperties(value, ["revoked"]),
      revoked: value.revoked,
    };
  },
};
