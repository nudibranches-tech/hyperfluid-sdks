// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface SecretValuePlaintextVariant {
  type: "plaintext";
  value: string;
}

/** Converts `SecretValuePlaintextVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretValuePlaintextVariantSerializer = {
  parse(json: any, path = "$"): SecretValuePlaintextVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "value"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "plaintext")
          : "plaintext",
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: SecretValuePlaintextVariant): any {
    return {
      ...extraProperties(value, ["type", "value"]),
      type: value.type ?? "plaintext",
      value: value.value,
    };
  },
};
