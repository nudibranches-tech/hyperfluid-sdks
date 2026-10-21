// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type FileMountSourceInputInlineVariant,
  FileMountSourceInputInlineVariantSerializer,
} from "./fileMountSourceInputInlineVariant.js";
import {
  type FileMountSourceInputSecretManagerVariant,
  FileMountSourceInputSecretManagerVariantSerializer,
} from "./fileMountSourceInputSecretManagerVariant.js";

export interface FileMountSourceInputInline extends FileMountSourceInputInlineVariant {
  type: "Inline";
}
export interface FileMountSourceInputSecretManager
  extends FileMountSourceInputSecretManagerVariant {
  type: "SecretManager";
}

/**
 * Source for a file mount, as accepted by the public API. Discriminated by
 * `type`. Maps to `FileMountSource` on the CRD side (which is flat with
 * optional per-variant fields, since the CRD schema generator can't yet
 * express tagged enums).
 */
export type FileMountSourceInput =
  | FileMountSourceInputInline
  | FileMountSourceInputSecretManager;

/** Converts `FileMountSourceInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileMountSourceInputSerializer = {
  parse(json: any, path = "$"): FileMountSourceInput {
    decodeObject(json, path);
    switch (json["type"]) {
      case "Inline":
        return {
          ...FileMountSourceInputInlineVariantSerializer.parse(json, path),
          type: "Inline",
        };
      case "SecretManager":
        return {
          ...FileMountSourceInputSecretManagerVariantSerializer.parse(json, path),
          type: "SecretManager",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: FileMountSourceInput): any {
    switch (value.type) {
      case "Inline":
        return {
          ...FileMountSourceInputInlineVariantSerializer.serialize(value),
          type: "Inline",
        };
      case "SecretManager":
        return {
          ...FileMountSourceInputSecretManagerVariantSerializer.serialize(value),
          type: "SecretManager",
        };
      default:
        return value;
    }
  },
};
