// this file is @generated
import { extraProperties } from "../json.js";
import { type CreditLedgerLine, CreditLedgerLineSerializer } from "./creditLedgerLine.js";

export interface CreditLedgerResponse {
  lines: CreditLedgerLine[];
  total: number;
}

/** Converts `CreditLedgerResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditLedgerResponseSerializer = {
  parse(json: any): CreditLedgerResponse {
    return {
      ...extraProperties(json, ["lines", "total"]),
      lines: json["lines"].map((item: any) => CreditLedgerLineSerializer.parse(item)),
      total: json["total"],
    };
  },

  serialize(value: CreditLedgerResponse): any {
    return {
      ...extraProperties(value, ["lines", "total"]),
      lines: value.lines.map((item: any) => CreditLedgerLineSerializer.serialize(item)),
      total: value.total,
    };
  },
};
