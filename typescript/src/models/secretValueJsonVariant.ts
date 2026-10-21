// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface SecretValueJsonVariant {
  type: "json";
  value: unknown;
}

/** Converts `SecretValueJsonVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretValueJsonVariantSerializer = {
  parse(json: any, path = "$"): SecretValueJsonVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "value"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "json")
          : "json",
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
