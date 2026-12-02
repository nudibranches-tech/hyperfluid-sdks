// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface HelmConversionValidationError {
  code?: string | null | undefined;
  document?: number | null | undefined;
  pointer: string;
  /** `HC001` to `HC012`. */
  rule: string;
}

/** Converts `HelmConversionValidationError` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionValidationErrorSerializer = {
  parse(json: any, path = "$"): HelmConversionValidationError {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "document", "pointer", "rule"]),
      code:
        json["code"] != null ? decodeString(json["code"], path, "code") : json["code"],
      document:
        json["document"] != null
          ? decodeInteger(json["document"], path, "document")
          : json["document"],
      pointer: decodeString(json["pointer"], path, "pointer"),
      rule: decodeString(json["rule"], path, "rule"),
    };
  },

  serialize(value: HelmConversionValidationError): any {
    return {
      ...extraProperties(value, ["code", "document", "pointer", "rule"]),
      code: value.code,
      document: value.document,
      pointer: value.pointer,
      rule: value.rule,
    };
  },
};
