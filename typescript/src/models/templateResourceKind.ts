// this file is @generated
import { decodeString } from "../decode.js";
/** What a template's resource is on the platform. */
export const TemplateResourceKind = {
  Postgres: "postgres",
  Bucket: "bucket",
} as const;
export type TemplateResourceKind =
  (typeof TemplateResourceKind)[keyof typeof TemplateResourceKind];

/** Converts `TemplateResourceKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplateResourceKindSerializer = {
  parse(json: any, path = "$"): TemplateResourceKind {
    return decodeString(json, path) as TemplateResourceKind;
  },

  serialize(value: TemplateResourceKind | (string & {})): any {
    return value;
  },
};
