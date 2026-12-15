// this file is @generated
import { decodeString } from "../decode.js";
/** OIDC client kind for a container app's auth integration. */
export const OidcClientKind = {
  Confidential: "Confidential",
  Public: "Public",
} as const;
export type OidcClientKind = (typeof OidcClientKind)[keyof typeof OidcClientKind];

/** Converts `OidcClientKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const OidcClientKindSerializer = {
  parse(json: any, path = "$"): OidcClientKind {
    return decodeString(json, path) as OidcClientKind;
  },

  serialize(value: OidcClientKind | (string & {})): any {
    return value;
  },
};
