// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type CreditLedgerLine, CreditLedgerLineSerializer } from "./creditLedgerLine.js";

export interface CreditLedgerResponse {
  lines: CreditLedgerLine[];
  total: number;
}

/** Converts `CreditLedgerResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditLedgerResponseSerializer = {
  parse(json: any, path = "$"): CreditLedgerResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["lines", "total"]),
      lines: decodeList(json["lines"], path, "lines", (item: any, p: string, i: number) =>
        CreditLedgerLineSerializer.parse(item, decodePath(p, i))
      ),
      total: decodeInteger(json["total"], path, "total"),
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
