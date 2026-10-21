// this file is @generated
import { omitProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type LabelTypeDynamicVariant,
  LabelTypeDynamicVariantSerializer,
} from "./labelTypeDynamicVariant.js";
import {
  type LabelTypeStaticVariant,
  LabelTypeStaticVariantSerializer,
} from "./labelTypeStaticVariant.js";

interface _LabelBase {
  /** Human-readable description for LLM classification */
  description: string;
  /** Unique identifier for this label */
  id: string;
}
export interface LabelStatic extends _LabelBase, LabelTypeStaticVariant {
  type: "static";
}
export interface LabelDynamic extends _LabelBase, LabelTypeDynamicVariant {
  type: "dynamic";
}

/**
 * Full label definition supporting both static and dynamic types.
 * This is the primary type used for document classification labels.
 *
 * Example YAML:
 * ```yaml
 * # Static label
 * - id: facture_eau
 *   type: static
 *   description: "Water utility invoices"
 *
 * # Dynamic label with placeholders
 * - id: travaux
 *   type: dynamic
 *   description: "Construction work documents"
 *   format: "TRAVAUX/{year}/{date}-{work_name}"
 *   placeholders:
 *     - id: year
 *       source: "Extract the year from the document"
 *       format: "YYYY"
 *       rules: ["Must be 4 digits"]
 * ```
 */
export type Label = LabelStatic | LabelDynamic;

/** Converts `Label` values from (`parse`) and to (`serialize`) their JSON form. */
export const LabelSerializer = {
  parse(json: any, path = "$"): Label {
    decodeObject(json, path);
    switch (json["type"]) {
      case "static":
        return {
          ...omitProperties(LabelTypeStaticVariantSerializer.parse(json, path), [
            "description",
            "id",
          ]),

          description: decodeString(json["description"], path, "description"),
          id: decodeString(json["id"], path, "id"),
          type: "static",
        };
      case "dynamic":
        return {
          ...omitProperties(LabelTypeDynamicVariantSerializer.parse(json, path), [
            "description",
            "id",
          ]),

          description: decodeString(json["description"], path, "description"),
          id: decodeString(json["id"], path, "id"),
          type: "dynamic",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: Label): any {
    switch (value.type) {
      case "static":
        return {
          ...omitProperties(LabelTypeStaticVariantSerializer.serialize(value), [
            "description",
            "id",
          ]),

          description: value.description,
          id: value.id,
          type: "static",
        };
      case "dynamic":
        return {
          ...omitProperties(LabelTypeDynamicVariantSerializer.serialize(value), [
            "description",
            "id",
          ]),

          description: value.description,
          id: value.id,
          type: "dynamic",
        };
      default:
        return value;
    }
  },
};
