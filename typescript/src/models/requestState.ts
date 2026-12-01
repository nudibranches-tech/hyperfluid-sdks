// this file is @generated
import { decodeString } from "../decode.js";

export const RequestState = {
  Pending: "pending",
  PartiallyApproved: "partially_approved",
  Escalated: "escalated",
  Approved: "approved",
  Applied: "applied",
  ApplyFailed: "apply_failed",
  Closed: "closed",
} as const;
export type RequestState = (typeof RequestState)[keyof typeof RequestState];

/** Converts `RequestState` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestStateSerializer = {
  parse(json: any, path = "$"): RequestState {
    return decodeString(json, path) as RequestState;
  },

  serialize(value: RequestState | (string & {})): any {
    return value;
  },
};
