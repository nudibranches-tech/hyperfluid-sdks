// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface OciRegistryAuth {
  auth: string;
  password: string;
  username: string;
}

/** Converts `OciRegistryAuth` values from (`parse`) and to (`serialize`) their JSON form. */
export const OciRegistryAuthSerializer = {
  parse(json: any, path = "$"): OciRegistryAuth {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["auth", "password", "username"]),
      auth: decodeString(json["auth"], path, "auth"),
      password: decodeString(json["password"], path, "password"),
      username: decodeString(json["username"], path, "username"),
    };
  },

  serialize(value: OciRegistryAuth): any {
    return {
      ...extraProperties(value, ["auth", "password", "username"]),
      auth: value.auth,
      password: value.password,
      username: value.username,
    };
  },
};
