// this file is @generated
import { decodeString } from "../decode.js";
/** How one screen-state at one width came out. */
export const RenderStatus = {
  Captured: "captured",
  NotCaptured: "not_captured",
  NotApplicable: "not_applicable",
  Failed: "failed",
} as const;
export type RenderStatus = (typeof RenderStatus)[keyof typeof RenderStatus];

/** Converts `RenderStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const RenderStatusSerializer = {
  parse(json: any, path = "$"): RenderStatus {
    return decodeString(json, path) as RenderStatus;
  },

  serialize(value: RenderStatus | (string & {})): any {
    return value;
  },
};
