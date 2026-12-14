// this file is @generated
import { decodeString } from "../decode.js";

export const CrawlStateKind = {
  NotRequested: "not_requested",
  Requested: "requested",
  Captured: "captured",
  Failed: "failed",
} as const;
export type CrawlStateKind = (typeof CrawlStateKind)[keyof typeof CrawlStateKind];

/** Converts `CrawlStateKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrawlStateKindSerializer = {
  parse(json: any, path = "$"): CrawlStateKind {
    return decodeString(json, path) as CrawlStateKind;
  },

  serialize(value: CrawlStateKind | (string & {})): any {
    return value;
  },
};
