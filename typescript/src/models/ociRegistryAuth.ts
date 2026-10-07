// this file is @generated
import { extraProperties } from "../json.js";

export interface OciRegistryAuth {
  auth: string;
  password: string;
  username: string;
}

/** Converts `OciRegistryAuth` values from (`parse`) and to (`serialize`) their JSON form. */
export const OciRegistryAuthSerializer = {
  parse(json: any): OciRegistryAuth {
    return {
      ...extraProperties(json, ["auth", "password", "username"]),
      auth: json["auth"],
      password: json["password"],
      username: json["username"],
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
