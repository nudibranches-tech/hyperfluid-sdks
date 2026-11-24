// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RuleId, RuleIdSerializer } from "./ruleId.js";
/**
 * The stored and served form of a [`ValidationError`] (the run row's
 * `validation_errors`): the same two strings, readable back.
 */
export interface StoredValidationError {
  pointer: string;
  rule: RuleId | (string & {});
}

/** Converts `StoredValidationError` values from (`parse`) and to (`serialize`) their JSON form. */
export const StoredValidationErrorSerializer = {
  parse(json: any, path = "$"): StoredValidationError {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["pointer", "rule"]),
      pointer: decodeString(json["pointer"], path, "pointer"),
      rule: RuleIdSerializer.parse(json["rule"], decodePath(path, "rule")),
    };
  },

  serialize(value: StoredValidationError): any {
    return {
      ...extraProperties(value, ["pointer", "rule"]),
      pointer: value.pointer,
      rule: RuleIdSerializer.serialize(value.rule),
    };
  },
};
