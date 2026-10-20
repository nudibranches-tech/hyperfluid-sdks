// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type SecretValueJsonVariant,
  SecretValueJsonVariantSerializer,
} from "./secretValueJsonVariant.js";
import {
  type SecretValueOciRegistryConfigVariant,
  SecretValueOciRegistryConfigVariantSerializer,
} from "./secretValueOciRegistryConfigVariant.js";
import {
  type SecretValuePlaintextVariant,
  SecretValuePlaintextVariantSerializer,
} from "./secretValuePlaintextVariant.js";

export interface SecretValuePlaintext extends SecretValuePlaintextVariant {
  type: "plaintext";
}
export interface SecretValueJson extends SecretValueJsonVariant {
  type: "json";
}
export interface SecretValueOciRegistryConfig
  extends SecretValueOciRegistryConfigVariant {
  type: "oci_registry_config";
}

export type SecretValue =
  | SecretValuePlaintext
  | SecretValueJson
  | SecretValueOciRegistryConfig;

/** Converts `SecretValue` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretValueSerializer = {
  parse(json: any, path = "$"): SecretValue {
    decodeObject(json, path);
    switch (json["type"]) {
      case "plaintext":
        return {
          ...SecretValuePlaintextVariantSerializer.parse(json, path),
          type: "plaintext",
        };
      case "json":
        return {
          ...SecretValueJsonVariantSerializer.parse(json, path),
          type: "json",
        };
      case "oci_registry_config":
        return {
          ...SecretValueOciRegistryConfigVariantSerializer.parse(json, path),
          type: "oci_registry_config",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: SecretValue): any {
    switch (value.type) {
      case "plaintext":
        return {
          ...SecretValuePlaintextVariantSerializer.serialize(value),
          type: "plaintext",
        };
      case "json":
        return {
          ...SecretValueJsonVariantSerializer.serialize(value),
          type: "json",
        };
      case "oci_registry_config":
        return {
          ...SecretValueOciRegistryConfigVariantSerializer.serialize(value),
          type: "oci_registry_config",
        };
      default:
        return value;
    }
  },
};
