// this file is @generated
import { extraProperties } from "../json.js";

export interface SecretValueJsonVariant {
  type: "json";
  value: unknown;
}

/** Converts `SecretValueJsonVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretValueJsonVariantSerializer = {
  parse(json: any): SecretValueJsonVariant {
    return {
      ...extraProperties(json, ["type", "value"]),
      type: json["type"] ?? "json",
      value: json["value"],
    };
  },

  serialize(value: SecretValueJsonVariant): any {
    return {
      ...extraProperties(value, ["type", "value"]),
      type: value.type ?? "json",
      value: value.value,
    };
  },
};
