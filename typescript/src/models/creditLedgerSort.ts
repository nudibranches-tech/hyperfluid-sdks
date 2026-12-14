// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of the credit statement (`sort` on `GET .../credits/ledger`).
 * A closed vocabulary: the repository maps each variant to a fixed `ORDER BY`
 * fragment, so caller input never reaches the SQL.
 *
 * Only the two orders a statement reads sensibly in. Each line carries the
 * balance it left behind (`balance_after_micro_credits`, stored when the line
 * was written), so the value stays right in any order, but a running balance
 * only reads as one in time order.
 */
export const CreditLedgerSort = {
  CreatedAt: "created_at",
  Amount: "amount",
} as const;
export type CreditLedgerSort = (typeof CreditLedgerSort)[keyof typeof CreditLedgerSort];

/** Converts `CreditLedgerSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditLedgerSortSerializer = {
  parse(json: any, path = "$"): CreditLedgerSort {
    return decodeString(json, path) as CreditLedgerSort;
  },

  serialize(value: CreditLedgerSort | (string & {})): any {
    return value;
  },
};
