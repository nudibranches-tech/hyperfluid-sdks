// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SecretManagerType,
  SecretManagerTypeSerializer,
} from "./secretManagerType.js";
/** Reference to a secret stored in an external secret manager. */
export interface SecretManagerRef {
  /** Name identifying the secret in the control plane */
  name: string;
  type: SecretManagerType;
}

/** Converts `SecretManagerRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretManagerRefSerializer = {
  parse(json: any, path = "$"): SecretManagerRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "type"]),
      name: decodeString(json["name"], path, "name"),
      type: SecretManagerTypeSerializer.parse(json["type"], decodePath(path, "type")),
    };
  },

  serialize(value: SecretManagerRef): any {
    return {
      ...extraProperties(value, ["name", "type"]),
      name: value.name,
      type: SecretManagerTypeSerializer.serialize(value.type),
    };
  },
};
