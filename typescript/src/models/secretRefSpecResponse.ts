// this file is @generated
import { extraProperties } from "../json.js";

export interface SecretRefSpecResponse {
  envVarName: string;
  secretName: string;
}

/** Converts `SecretRefSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretRefSpecResponseSerializer = {
  parse(json: any): SecretRefSpecResponse {
    return {
      ...extraProperties(json, ["env_var_name", "secret_name"]),
      envVarName: json["env_var_name"],
      secretName: json["secret_name"],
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
