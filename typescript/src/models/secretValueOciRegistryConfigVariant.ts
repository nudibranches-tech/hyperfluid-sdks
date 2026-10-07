// this file is @generated
import { extraProperties } from "../json.js";
import {
  type OciRegistryConfigValue,
  OciRegistryConfigValueSerializer,
} from "./ociRegistryConfigValue.js";

export interface SecretValueOciRegistryConfigVariant {
  type: "oci_registry_config";
  value: OciRegistryConfigValue;
}

/** Converts `SecretValueOciRegistryConfigVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretValueOciRegistryConfigVariantSerializer = {
  parse(json: any): SecretValueOciRegistryConfigVariant {
    return {
      ...extraProperties(json, ["type", "value"]),
      type: json["type"] ?? "oci_registry_config",
      value: OciRegistryConfigValueSerializer.parse(json["value"]),
    };
  },

  serialize(value: SecretValueOciRegistryConfigVariant): any {
    return {
      ...extraProperties(value, ["type", "value"]),
      type: value.type ?? "oci_registry_config",
      value: OciRegistryConfigValueSerializer.serialize(value.value),
    };
  },
};
