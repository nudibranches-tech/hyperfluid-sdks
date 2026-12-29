// this file is @generated
import { decodeString } from "../decode.js";
/** Which period a budget covers: one 2h slot, or the calendar month. */
export const BudgetWindow = {
  Slot: "slot",
  Month: "month",
} as const;
export type BudgetWindow = (typeof BudgetWindow)[keyof typeof BudgetWindow];

/** Converts `BudgetWindow` values from (`parse`) and to (`serialize`) their JSON form. */
export const BudgetWindowSerializer = {
  parse(json: any, path = "$"): BudgetWindow {
    return decodeString(json, path) as BudgetWindow;
  },

  serialize(value: BudgetWindow | (string & {})): any {
    return value;
  },
};
