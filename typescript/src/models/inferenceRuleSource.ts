// this file is @generated
import { decodeString } from "../decode.js";
/** Where a rule's value comes from. */
export const InferenceRuleSource = {
  BuiltIn: "built_in",
  Platform: "platform",
  Organization: "organization",
} as const;
export type InferenceRuleSource =
  (typeof InferenceRuleSource)[keyof typeof InferenceRuleSource];

/** Converts `InferenceRuleSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const InferenceRuleSourceSerializer = {
  parse(json: any, path = "$"): InferenceRuleSource {
    return decodeString(json, path) as InferenceRuleSource;
  },

  serialize(value: InferenceRuleSource | (string & {})): any {
    return value;
  },
};
