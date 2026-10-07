// this file is @generated
import { extraProperties } from "../json.js";

export interface CountSecretsResponse {
  count: number;
}

/** Converts `CountSecretsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CountSecretsResponseSerializer = {
  parse(json: any): CountSecretsResponse {
    return {
      ...extraProperties(json, ["count"]),
      count: json["count"],
    };
  },

  serialize(value: CountSecretsResponse): any {
    return {
      ...extraProperties(value, ["count"]),
      count: value.count,
    };
  },
};
