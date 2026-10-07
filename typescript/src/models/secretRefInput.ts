// this file is @generated
import { extraProperties } from "../json.js";

export interface SecretRefInput {
  envVarName: string;
  secretName: string;
}

/** Converts `SecretRefInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretRefInputSerializer = {
  parse(json: any): SecretRefInput {
    return {
      ...extraProperties(json, ["env_var_name", "secret_name"]),
      envVarName: json["env_var_name"],
      secretName: json["secret_name"],
    };
  },

  serialize(value: SecretRefInput): any {
    return {
      ...extraProperties(value, ["envVarName", "secretName"]),
      env_var_name: value.envVarName,
      secret_name: value.secretName,
    };
  },
};
