// this file is @generated
import { decodeString } from "../decode.js";
/** The kinds of trouble a layout measurement can reveal. */
export const TableHealthFindingKind = {
  SmallFiles: "small_files",
  DeleteDebt: "delete_debt",
  HistoryBloat: "history_bloat",
} as const;
export type TableHealthFindingKind =
  (typeof TableHealthFindingKind)[keyof typeof TableHealthFindingKind];

/** Converts `TableHealthFindingKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const TableHealthFindingKindSerializer = {
  parse(json: any, path = "$"): TableHealthFindingKind {
    return decodeString(json, path) as TableHealthFindingKind;
  },

  serialize(value: TableHealthFindingKind | (string & {})): any {
    return value;
  },
};
