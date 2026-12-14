// this file is @generated
import { decodeString } from "../decode.js";
/** Where a Change stands (ADR-0060 D13.2). The UI words are Draft, In review, Applied, Closed. */
export const ChangeStatus = {
  Draft: "draft",
  Open: "open",
  Merged: "merged",
  Closed: "closed",
} as const;
export type ChangeStatus = (typeof ChangeStatus)[keyof typeof ChangeStatus];

/** Converts `ChangeStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangeStatusSerializer = {
  parse(json: any, path = "$"): ChangeStatus {
    return decodeString(json, path) as ChangeStatus;
  },

  serialize(value: ChangeStatus | (string & {})): any {
    return value;
  },
};
