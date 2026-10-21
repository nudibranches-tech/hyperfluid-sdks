// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type FileMountSourceResponseInlineVariant,
  FileMountSourceResponseInlineVariantSerializer,
} from "./fileMountSourceResponseInlineVariant.js";
import {
  type FileMountSourceResponseSecretManagerVariant,
  FileMountSourceResponseSecretManagerVariantSerializer,
} from "./fileMountSourceResponseSecretManagerVariant.js";

export interface FileMountSourceResponseInline
  extends FileMountSourceResponseInlineVariant {
  type: "Inline";
}
export interface FileMountSourceResponseSecretManager
  extends FileMountSourceResponseSecretManagerVariant {
  type: "SecretManager";
}

/**
 * Source for a file mount entry in the GET response.
 *
 * Mirrors `FileMountSource` in the CRD model but uses a strongly-typed
 * discriminated-union shape so the UI can branch on `type` without string
 * matching on optional fields.
 */
export type FileMountSourceResponse =
  | FileMountSourceResponseInline
  | FileMountSourceResponseSecretManager;

/** Converts `FileMountSourceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileMountSourceResponseSerializer = {
  parse(json: any, path = "$"): FileMountSourceResponse {
    decodeObject(json, path);
    switch (json["type"]) {
      case "Inline":
        return {
          ...FileMountSourceResponseInlineVariantSerializer.parse(json, path),
          type: "Inline",
        };
      case "SecretManager":
        return {
          ...FileMountSourceResponseSecretManagerVariantSerializer.parse(json, path),
          type: "SecretManager",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: FileMountSourceResponse): any {
    switch (value.type) {
      case "Inline":
        return {
          ...FileMountSourceResponseInlineVariantSerializer.serialize(value),
          type: "Inline",
        };
      case "SecretManager":
        return {
          ...FileMountSourceResponseSecretManagerVariantSerializer.serialize(value),
          type: "SecretManager",
        };
      default:
        return value;
    }
  },
};
