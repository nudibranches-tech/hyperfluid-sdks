// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What class of failure hit a catalog.
 *
 * Carried separately from the message so the console can enrich the ones it
 * has something to say about (a trust failure earns the Data Dock's attached
 * CA bundles) without parsing engine text back out of a string, and so the UI
 * can tell "this connector is misconfigured" from "this connector is slow".
 */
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
