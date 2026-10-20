// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface CountSecretsResponse {
  count: number;
}

/** Converts `CountSecretsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CountSecretsResponseSerializer = {
  parse(json: any, path = "$"): CountSecretsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["count"]),
      count: decodeInteger(json["count"], path, "count"),
    };
  },

  serialize(value: CountSecretsResponse): any {
    return {
      ...extraProperties(value, ["count"]),
      count: value.count,
    };
  },
};
