// this file is @generated
import { decodeString } from "../decode.js";

export const RequestClosure = {
  Rejected: "rejected",
  Cancelled: "cancelled",
  Expired: "expired",
} as const;
export type RequestClosure = (typeof RequestClosure)[keyof typeof RequestClosure];

/** Converts `RequestClosure` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestClosureSerializer = {
  parse(json: any, path = "$"): RequestClosure {
    return decodeString(json, path) as RequestClosure;
  },

  serialize(value: RequestClosure | (string & {})): any {
    return value;
  },
};
