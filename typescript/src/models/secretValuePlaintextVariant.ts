// this file is @generated
import { extraProperties } from "../json.js";

export interface SecretValuePlaintextVariant {
  type: "plaintext";
  value: string;
}

/** Converts `SecretValuePlaintextVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretValuePlaintextVariantSerializer = {
  parse(json: any): SecretValuePlaintextVariant {
    return {
      ...extraProperties(json, ["type", "value"]),
      type: json["type"] ?? "plaintext",
      value: json["value"],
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
