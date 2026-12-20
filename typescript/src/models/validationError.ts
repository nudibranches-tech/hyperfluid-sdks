// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * One line-level error of a rejected batch (at most `VALIDATION_ERRORS_MAX`). `line` is 0-based;
 * `None` for a file-level error.
 */
export interface ValidationError {
  code: string;
  line?: number | null | undefined;
  message: string;
}

/** Converts `ValidationError` values from (`parse`) and to (`serialize`) their JSON form. */
export const ValidationErrorSerializer = {
  parse(json: any, path = "$"): ValidationError {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "line", "message"]),
      code: decodeString(json["code"], path, "code"),
      line:
        json["line"] != null ? decodeInteger(json["line"], path, "line") : json["line"],
      message: decodeString(json["message"], path, "message"),
    };
  },

  serialize(value: ValidationError): any {
    return {
      ...extraProperties(value, ["code", "line", "message"]),
      code: value.code,
      line: value.line,
      message: value.message,
    };
  },
};
