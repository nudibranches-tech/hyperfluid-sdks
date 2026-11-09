// this file is @generated
import { decodeString } from "../decode.js";
/** What the requester intends to use the trial for. */
export const IntendedUse = {
  Production: "production",
  Evaluation: "evaluation",
} as const;
export type IntendedUse = (typeof IntendedUse)[keyof typeof IntendedUse];

/** Converts `IntendedUse` values from (`parse`) and to (`serialize`) their JSON form. */
export const IntendedUseSerializer = {
  parse(json: any, path = "$"): IntendedUse {
    return decodeString(json, path) as IntendedUse;
  },

  serialize(value: IntendedUse | (string & {})): any {
    return value;
  },
};
