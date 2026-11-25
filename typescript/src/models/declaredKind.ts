// this file is @generated
import { decodeString } from "../decode.js";

export const DeclaredKind = {
  ServiceLink: "service_link",
  PublicEndpoint: "public_endpoint",
  InternetEgress: "internet_egress",
} as const;
export type DeclaredKind = (typeof DeclaredKind)[keyof typeof DeclaredKind];

/** Converts `DeclaredKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeclaredKindSerializer = {
  parse(json: any, path = "$"): DeclaredKind {
    return decodeString(json, path) as DeclaredKind;
  },

  serialize(value: DeclaredKind | (string & {})): any {
    return value;
  },
};
