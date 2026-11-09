// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a ceiling is measured over.
 *
 * Three of the four are rolling. A calendar window lets a caller spend its
 * whole day in the last minute of one and again in the first minute of the
 * next, which is exactly the burst a ceiling exists to prevent. `Monthly` is
 * the calendar month anyway, because that is what an invoice is and a monthly
 * ceiling that straddles two invoices explains nothing to the person reading
 * them.
 */
export const SpendWindow = {
  Rolling4h: "rolling4h",
  Daily: "daily",
  Weekly: "weekly",
  Monthly: "monthly",
} as const;
export type SpendWindow = (typeof SpendWindow)[keyof typeof SpendWindow];

/** Converts `SpendWindow` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpendWindowSerializer = {
  parse(json: any, path = "$"): SpendWindow {
    return decodeString(json, path) as SpendWindow;
  },

  serialize(value: SpendWindow | (string & {})): any {
    return value;
  },
};
