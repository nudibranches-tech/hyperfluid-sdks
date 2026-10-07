// this file is @generated
import { extraProperties } from "../json.js";
import { type SecretValue, SecretValueSerializer } from "./secretValue.js";

export interface SecretValueResponse {
  name: string;
  value: SecretValue;
}

/** Converts `SecretValueResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretValueResponseSerializer = {
  parse(json: any): SecretValueResponse {
    return {
      ...extraProperties(json, ["name", "value"]),
      name: json["name"],
      value: SecretValueSerializer.parse(json["value"]),
    };
  },

  serialize(value: SecretValueResponse): any {
    return {
      ...extraProperties(value, ["name", "value"]),
      name: value.name,
      value: SecretValueSerializer.serialize(value.value),
    };
  },
};
