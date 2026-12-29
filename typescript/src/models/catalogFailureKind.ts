// this file is @generated
import { decodeString } from "../decode.js";
/** What class of failure hit a catalog. */
export const CatalogFailureKind = {
  CertificateTrust: "certificate_trust",
  Timeout: "timeout",
  Other: "other",
} as const;
export type CatalogFailureKind =
  (typeof CatalogFailureKind)[keyof typeof CatalogFailureKind];

/** Converts `CatalogFailureKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogFailureKindSerializer = {
  parse(json: any, path = "$"): CatalogFailureKind {
    return decodeString(json, path) as CatalogFailureKind;
  },

  serialize(value: CatalogFailureKind | (string & {})): any {
    return value;
  },
};
