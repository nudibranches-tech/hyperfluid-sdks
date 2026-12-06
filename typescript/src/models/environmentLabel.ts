// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How an organization labelled an environment. The wire value is the TEXT
 * stored under the CHECK of `harbor_governance.classification`.
 */
export const EnvironmentLabel = {
  Production: "production",
  Staging: "staging",
  Development: "development",
  Regulated: "regulated",
} as const;
export type EnvironmentLabel = (typeof EnvironmentLabel)[keyof typeof EnvironmentLabel];

/** Converts `EnvironmentLabel` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentLabelSerializer = {
  parse(json: any, path = "$"): EnvironmentLabel {
    return decodeString(json, path) as EnvironmentLabel;
  },

  serialize(value: EnvironmentLabel | (string & {})): any {
    return value;
  },
};
