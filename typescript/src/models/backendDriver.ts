// this file is @generated
import { decodeString } from "../decode.js";

export const BackendDriver = {
  CephRgw: "cephRgw",
  S3: "s3",
} as const;
export type BackendDriver = (typeof BackendDriver)[keyof typeof BackendDriver];

/** Converts `BackendDriver` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackendDriverSerializer = {
  parse(json: any, path = "$"): BackendDriver {
    return decodeString(json, path) as BackendDriver;
  },

  serialize(value: BackendDriver | (string & {})): any {
    return value;
  },
};
