// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface SecretRefSpecResponse {
  envVarName: string;
  secretName: string;
}

/** Converts `SecretRefSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretRefSpecResponseSerializer = {
  parse(json: any, path = "$"): SecretRefSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["env_var_name", "secret_name"]),
      envVarName: decodeString(json["env_var_name"], path, "env_var_name"),
      secretName: decodeString(json["secret_name"], path, "secret_name"),
    };
  },

  serialize(value: SecretRefSpecResponse): any {
    return {
      ...extraProperties(value, ["envVarName", "secretName"]),
      env_var_name: value.envVarName,
      secret_name: value.secretName,
    };
  },
};
