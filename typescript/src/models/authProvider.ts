// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Identity provider of a container app's sign-in. */
export interface AuthProvider {
  /** A `UserPool` of the app's harbor, by name. */
  userPool: string;
}

/** Converts `AuthProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuthProviderSerializer = {
  parse(json: any, path = "$"): AuthProvider {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["userPool"]),
      userPool: decodeString(json["userPool"], path, "userPool"),
    };
  },

  serialize(value: AuthProvider): any {
    return {
      ...extraProperties(value, ["userPool"]),
      userPool: value.userPool,
    };
  },
};
