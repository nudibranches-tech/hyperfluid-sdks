// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type PipelineFieldReference,
  PipelineFieldReferenceSerializer,
} from "./pipelineFieldReference.js";
/**
 * A single labeled field shown on a connector detail page.
 * Sensitive fields are masked in the UI; copyable fields show a copy button.
 */
export interface PipelineDetailField {
  copyable: boolean;
  label: string;
  reference?: PipelineFieldReference | null | undefined;
  sensitive: boolean;
  value: string;
}

/** Converts `PipelineDetailField` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineDetailFieldSerializer = {
  parse(json: any, path = "$"): PipelineDetailField {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["copyable", "label", "reference", "sensitive", "value"]),
      copyable: decodeBoolean(json["copyable"], path, "copyable"),
      label: decodeString(json["label"], path, "label"),
      reference:
        json["reference"] != null
          ? PipelineFieldReferenceSerializer.parse(
              json["reference"],
              decodePath(path, "reference")
            )
          : json["reference"],
      sensitive: decodeBoolean(json["sensitive"], path, "sensitive"),
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: PipelineDetailField): any {
    return {
      ...extraProperties(value, ["copyable", "label", "reference", "sensitive", "value"]),
      copyable: value.copyable,
      label: value.label,
      reference:
        value.reference != null
          ? PipelineFieldReferenceSerializer.serialize(value.reference)
          : value.reference,
      sensitive: value.sensitive,
      value: value.value,
    };
  },
};
