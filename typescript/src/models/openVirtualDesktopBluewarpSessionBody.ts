// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type BluewarpClientKind,
  BluewarpClientKindSerializer,
} from "./bluewarpClientKind.js";
import {
  type BluewarpKeyAlgorithm,
  BluewarpKeyAlgorithmSerializer,
} from "./bluewarpKeyAlgorithm.js";
/**
 * The body of `POST …/bluewarp-sessions`. The two names are read as text so
 * a value outside the enums answers its pinned code (`DESKTOP_CLIENT_UNSUPPORTED`,
 * `DESKTOP_KEY_INVALID`) at its place in the check order.
 */
export interface OpenVirtualDesktopBluewarpSessionBody {
  client: BluewarpClientKind;
  keyAlgorithm: BluewarpKeyAlgorithm;
  /** base64url (no padding) of SHA-256 of the raw public key: 43 characters. */
  keyThumbprint: string;
}

/** Converts `OpenVirtualDesktopBluewarpSessionBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenVirtualDesktopBluewarpSessionBodySerializer = {
  parse(json: any, path = "$"): OpenVirtualDesktopBluewarpSessionBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["client", "key_algorithm", "key_thumbprint"]),
      client: BluewarpClientKindSerializer.parse(
        json["client"],
        decodePath(path, "client")
      ),
      keyAlgorithm: BluewarpKeyAlgorithmSerializer.parse(
        json["key_algorithm"],
        decodePath(path, "key_algorithm")
      ),
      keyThumbprint: decodeString(json["key_thumbprint"], path, "key_thumbprint"),
    };
  },

  serialize(value: OpenVirtualDesktopBluewarpSessionBody): any {
    return {
      ...extraProperties(value, ["client", "keyAlgorithm", "keyThumbprint"]),
      client: BluewarpClientKindSerializer.serialize(value.client),
      key_algorithm: BluewarpKeyAlgorithmSerializer.serialize(value.keyAlgorithm),
      key_thumbprint: value.keyThumbprint,
    };
  },
};
