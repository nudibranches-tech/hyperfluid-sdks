// this file is @generated
import { decodeString } from "../decode.js";

export const ScmCredentialSource = {
  Secret: "secret",
  Minted: "minted",
} as const;
export type ScmCredentialSource =
  (typeof ScmCredentialSource)[keyof typeof ScmCredentialSource];

/** Converts `ScmCredentialSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmCredentialSourceSerializer = {
  parse(json: any, path = "$"): ScmCredentialSource {
    return decodeString(json, path) as ScmCredentialSource;
  },

  serialize(value: ScmCredentialSource | (string & {})): any {
    return value;
  },
};
