// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How an environment was labelled by the organization (D-C2-13). Production
 * is a label, never a guess: until an organization labels it, an environment
 * is `unlabelled`.
 */
export const EnvironmentClassification = {
  Unlabelled: "unlabelled",
  Production: "production",
  Staging: "staging",
  Development: "development",
  Regulated: "regulated",
} as const;
export type EnvironmentClassification =
  (typeof EnvironmentClassification)[keyof typeof EnvironmentClassification];

/** Converts `EnvironmentClassification` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentClassificationSerializer = {
  parse(json: any, path = "$"): EnvironmentClassification {
    return decodeString(json, path) as EnvironmentClassification;
  },

  serialize(value: EnvironmentClassification | (string & {})): any {
    return value;
  },
};
