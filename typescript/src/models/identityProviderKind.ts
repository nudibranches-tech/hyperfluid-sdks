// this file is @generated
import { decodeString } from "../decode.js";
/** Which external identity provider a broker federates to. */
export const IdentityProviderKind = {
  Github: "github",
  Google: "google",
  Oidc: "oidc",
  Saml: "saml",
} as const;
export type IdentityProviderKind =
  (typeof IdentityProviderKind)[keyof typeof IdentityProviderKind];

/** Converts `IdentityProviderKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityProviderKindSerializer = {
  parse(json: any, path = "$"): IdentityProviderKind {
    return decodeString(json, path) as IdentityProviderKind;
  },

  serialize(value: IdentityProviderKind | (string & {})): any {
    return value;
  },
};
