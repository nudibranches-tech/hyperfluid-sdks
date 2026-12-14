// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * `PUT …/environments/{environment}/secrets/{resource_id}`: the value of a `secret` resource. It
 * is written to the Secret Manager and never returned by any route nor logged.
 */
export interface SetSecretValueRequest {
  value: string;
}

/** Converts `SetSecretValueRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetSecretValueRequestSerializer = {
  parse(json: any, path = "$"): SetSecretValueRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["value"]),
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: SetSecretValueRequest): any {
    return {
      ...extraProperties(value, ["value"]),
      value: value.value,
    };
  },
};
