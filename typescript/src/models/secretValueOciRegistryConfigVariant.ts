// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): SecretValueOciRegistryConfigVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "value"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "oci_registry_config")
          : "oci_registry_config",
      value: OciRegistryConfigValueSerializer.parse(
        json["value"],
        decodePath(path, "value")
      ),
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
