// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A token the DTCG import mapped: the DTCG path and the Style field it landed in. */
export interface MappedToken {
  path: string;
  token: string;
}

/** Converts `MappedToken` values from (`parse`) and to (`serialize`) their JSON form. */
export const MappedTokenSerializer = {
  parse(json: any, path = "$"): MappedToken {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["path", "token"]),
      path: decodeString(json["path"], path, "path"),
      token: decodeString(json["token"], path, "token"),
    };
  },

  serialize(value: MappedToken): any {
    return {
      ...extraProperties(value, ["path", "token"]),
      path: value.path,
      token: value.token,
    };
  },
};
